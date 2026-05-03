/**
 * Represents a rectangular room with a name, length, and width.
 * Provides methods to calculate area and safely copy objects.
 * @author Samreet Kaur
 * @version 1.6
 * @since 5/2/2026
 */
public class RoomSize {

    private String name;
    private double length;
    private double width;

    /**
     * Constructor to initialize a room.
     */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor (required for safe aggregation).
     */
    public RoomSize(RoomSize object2) {
        this.name = object2.name;
        this.length = object2.length;
        this.width = object2.width;
    }

    /**
     * Calculates area of the room.
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Returns formatted string of room info.
     */
    public String toString() {
        return "Room Name: " + name + "\n" +
               "Length: " + length + "\n" +
               "Width: " + width + "\n" +
               "Area: " + String.format("%.2f", getArea()) + "\n";
    }
}