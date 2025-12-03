// File: StandardMember.java
public class StandardMember extends Member {

    public StandardMember(int memberId, String name, String phoneNumber) {
        super(memberId, name, phoneNumber);
        calculateFees();
    }

    @Override
    public void calculateFees() {
        // Standard fixed rate
        this.fees = 50.00;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Standard";
    }
}