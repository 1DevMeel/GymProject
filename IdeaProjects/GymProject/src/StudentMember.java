// File: StudentMember.java
public class StudentMember extends Member {
    private String instituteName;

    public StudentMember(int memberId, String name, String phoneNumber, String instituteName) {
        super(memberId, name, phoneNumber);
        this.instituteName = instituteName;
        calculateFees();
    }

    @Override
    public void calculateFees() {
        // Students get a 40% discount automatically
        this.fees = 50.00 * 0.60;
    }

    @Override
    public String toString() {
        return super.toString() + " | Type: Student (" + instituteName + ")";
    }
}