// File: Member.java
public abstract class Member {
    // Encapsulation: Private variables
    private int memberId;
    private String name;
    private String phoneNumber;
    protected double fees; // protected so child classes can access it

    // Constructor
    public Member(int memberId, String name, String phoneNumber) {
        this.memberId = memberId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // Abstract method: Forces every child class to define its own fee rules
    public abstract void calculateFees();

    // --- NEW FEATURE: Manual Discount Method ---
    public void applyAdditionalDiscount(double percentage) {
        double discountAmount = this.fees * (percentage / 100);
        this.fees = this.fees - discountAmount;
    }

    // Getters
    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getFees() { return fees; }

    @Override
    public String toString() {
        return "ID: " + memberId + " | Name: " + name + " | Phone: " + phoneNumber + " | Fees: $" + fees;
    }
}