import java.util.Scanner;

/**
 * Demo program for CarpetCost and RoomSize classes.
 * @author Samreet Kaur
 * @version 1.2
 * @since 5/2/2026
 */
public class CarpetCostDemo {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        String name;
        double length, width, cost;

        // ===== ROOM 1 =====
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();

        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();

        RoomSize temp = new RoomSize(name, length, width);
        CarpetCost masterRoom = new CarpetCost(temp, cost);

        System.out.println(masterRoom);

        // clear buffer
        keyboard.nextLine();

        // ===== ROOM 2 =====
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();

        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();

        CarpetCost livingRoom =
                new CarpetCost(new RoomSize(name, length, width), cost);

        System.out.println(livingRoom);

        keyboard.close();
    }
}