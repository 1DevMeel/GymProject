// File: Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GymManagement gym = new GymManagement();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the Gym Membership Management System");

        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Remove Member");
            System.out.println("4. Apply Manual Discount");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    gym.addMember();
                    break;
                case 2:
                    gym.displayAllMembers();
                    break;
                case 3:
                    gym.removeMember();
                    break;
                case 4:
                    gym.applyDiscountToMember();
                    break;
                case 5:
                    System.out.println("Exiting System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}