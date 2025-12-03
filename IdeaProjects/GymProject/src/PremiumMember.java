// File: PremiumMember.java
public class PremiumMember extends Member {
    private boolean hasPersonalTrainer;
    private boolean hasSaunaAccess;

    public PremiumMember(int memberId, String name, String phoneNumber, boolean hasPersonalTrainer, boolean hasSaunaAccess) {
        super(memberId, name, phoneNumber);
        this.hasPersonalTrainer = hasPersonalTrainer;
        this.hasSaunaAccess = hasSaunaAccess;
        calculateFees();
    }

    @Override
    public void calculateFees() {
        double baseFee = 50.00;
        if (hasPersonalTrainer) {
            baseFee += 100.00; // Charge extra for trainer
        }
        if (hasSaunaAccess) {
            baseFee += 30.00; // Charge extra for sauna
        }
        this.fees = baseFee;
    }

    @Override
    public String toString() {
        String extras = (hasPersonalTrainer ? " [Trainer]" : "") + (hasSaunaAccess ? " [Sauna]" : "");
        return super.toString() + " | Type: Premium" + extras;
    }
}