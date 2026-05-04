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
     * Constructs a RoomSize object with given values.
     * @param inName name of the room
     * @param inLen length of the room
     * @param inWidth width of the room
     */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor for RoomSize.
     * @param object2 RoomSize object to copy
     */
    public RoomSize(RoomSize object2) {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }

    /**
     * Calculates the area of the room.
     * @return area of the room
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Returns formatted room details.
     * @return string representation of room
     */
    public String toString() {
        return String.format(
                "Room Name: %s\nLength: %.1f\nWidth: %.1f\nArea: %.2f\n",
                name, length, width, getArea());
    }
}