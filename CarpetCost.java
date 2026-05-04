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
     * Constructs CarpetCost using a safe copy of RoomSize.
     * @param area RoomSize object
     * @param cost cost per square foot
     */
    public CarpetCost(RoomSize area, double cost) {
        size = new RoomSize(area); // safe copy
        costPerSqFt = cost;
    }

    /**
     * Calculates total carpet cost.
     * @return total cost
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Returns formatted carpet cost details.
     * @return string representation of cost info
     */
    public String toString() {
        return size +
                String.format(
                        "The cost per sq ft is: $%.2f\nThe total cost is: $%,.2f\n",
                        costPerSqFt, getCost());
    }
}