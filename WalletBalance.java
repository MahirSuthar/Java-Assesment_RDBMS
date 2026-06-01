public class WalletBalance implements PaymentMethod {
    public void processPayment(double amount) {
        System.out.println("Wallet Payment: ₹" + amount);
    }
}