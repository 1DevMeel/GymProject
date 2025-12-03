// File: GymManagement.java
import java.util.Scanner;

public class GymManagement {
    // We use a standard Array instead of ArrayList
    private Member[] memberList;
    private int count; // Tracks how many members are added
    private final int MAX_MEMBERS = 100; // Maximum capacity
    private Scanner scanner;

    public GymManagement() {
        this.memberList = new Member[MAX_MEMBERS];
        this.count = 0;
        this.scanner = new Scanner(System.in);
    }

    // Method 1: Add Member
    public void addMember() {
        if (count >= MAX_MEMBERS) {
            System.out.println("Error: Gym capacity reached!");
            return;
        }

        System.out.println("\n--- ADD NEW MEMBER ---");
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.println("Select Membership Type:");
        System.out.println("1. Standard ($50)");
        System.out.println("2. Student (40% Discount built-in)");
        System.out.println("3. Premium (Add-ons available)");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        Member newMember = null;

        switch (choice) {
            case 1:
                newMember = new StandardMember(id, name, phone);
                break;
            case 2:
                System.out.print("Enter Institute Name: ");
                String institute = scanner.nextLine();
                newMember = new StudentMember(id, name, phone, institute);
                break;
            case 3:
                System.out.print("Need Personal Trainer? (true/false): ");
                boolean trainer = scanner.nextBoolean();
                System.out.print("Need Sauna Access? (true/false): ");
                boolean sauna = scanner.nextBoolean();
                newMember = new PremiumMember(id, name, phone, trainer, sauna);
                break;
            default:
                System.out.println("Invalid type selected.");
                return;
        }

        // Add to Array and increment count
        memberList[count] = newMember;
        count++;
        System.out.println("Success! Member added.");
    }

    // Method 2: Display All
    public void displayAllMembers() {
        System.out.println("\n--- ALL MEMBERS ---");
        if (count == 0) {
            System.out.println("No members found.");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println(memberList[i].toString());
            }
        }
    }

    // Method 3: Remove Member
    public void removeMember() {
        if (count == 0) {
            System.out.println("List is empty.");
            return;
        }
        System.out.print("\nEnter ID to Remove: ");
        int id = scanner.nextInt();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (memberList[i].getMemberId() == id) {
                System.out.println("Removed: " + memberList[i].getName());

                // Shift elements to fill the gap
                for (int j = i; j < count - 1; j++) {
                    memberList[j] = memberList[j + 1];
                }
                memberList[count - 1] = null; // Clear last slot
                count--;
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Member ID not found.");
    }

    // Method 4: Apply Manual Discount
    public void applyDiscountToMember() {
        System.out.println("\n--- APPLY DISCOUNT ---");
        System.out.print("Enter Member ID: ");
        int id = scanner.nextInt();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (memberList[i].getMemberId() == id) {
                System.out.println("Current Fees: $" + memberList[i].getFees());
                System.out.print("Enter Discount Percentage (e.g. 10 for 10%): ");
                double percent = scanner.nextDouble();

                memberList[i].applyAdditionalDiscount(percent);

                System.out.println("Discount Applied! New Fees: $" + memberList[i].getFees());
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Member not found.");
    }
}