package models;

public class Payment {
    private String paymentId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment() {}

    public Payment(String paymentId, double amount, String paymentMethod) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "Pending";
    }

    public boolean processPayment() {
        if (amount > 0) {
            this.paymentStatus = "Paid";
            System.out.println("Payment " + paymentId + " of $" + amount + " via " + paymentMethod + " processed.");
            return true;
        }
        this.paymentStatus = "Failed";
        System.out.println("Payment failed: invalid amount.");
        return false;
    }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    @Override
    public String toString() {
        return "Payment[ID=" + paymentId + ", Amount=$" + amount + ", Method=" + paymentMethod + ", Status=" + paymentStatus + "]";
    }
}
