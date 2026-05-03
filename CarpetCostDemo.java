import java.util.Scanner;

/**
 * Demo program for CarpetCost and RoomSize classes.
 * @author Samreet Kaur
 * @version 1.0
 * @since 5/2/2026
 */
public class CarpetCostDemo {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        // ===== MASTER ROOM =====
        System.out.print("Enter Room Name: ");
        String name1 = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double length1 = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width1 = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost1 = keyboard.nextDouble();

        RoomSize temp = new RoomSize(name1, length1, width1);
        CarpetCost masterRoom = new CarpetCost(temp, cost1);

        System.out.println(masterRoom);

        // clear buffer (IMPORTANT for nextLine issue)
        keyboard.nextLine();

        // ===== LIVING ROOM =====
        System.out.print("Enter Room Name: ");
        String name2 = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double length2 = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width2 = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost2 = keyboard.nextDouble();

        CarpetCost livingRoom = new CarpetCost(
                new RoomSize(name2, length2, width2),
                cost2
        );

        System.out.println(livingRoom);

        keyboard.close();
    }
}