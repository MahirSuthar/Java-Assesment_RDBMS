public class BankTransfer implements PaymentMethod {
    public void processPayment(double amount) {
        System.out.println("Bank Transfer Payment: ₹" + amount);
    }
}