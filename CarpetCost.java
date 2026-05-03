/**
 * Represents carpet cost calculation using a RoomSize object (aggregation).
 * @author Samreet Kaur
 * @version 1.0
 * @since 5/2/2026
 */
public class CarpetCost {

    private RoomSize size;
    private double costPerSqFt;

    /**
     * Constructor using RoomSize (safe copy required).
     */
    public CarpetCost(RoomSize area, double cost) {
        size = new RoomSize(area); // COPY constructor for safety
        costPerSqFt = cost;
    }

    /**
     * Calculates total carpet cost.
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Returns formatted output string.
     */
    public String toString() {
        return size.toString() +
               "The cost per sq ft is: $" + String.format("%.2f", costPerSqFt) + "\n" +
               "The total cost is: $" + String.format("%,.2f", getCost()) + "\n";
    }
}