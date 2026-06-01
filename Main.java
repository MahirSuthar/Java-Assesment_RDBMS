public class Main {
    public static void main(String[] args) {
        PaymentMethod p1 = new BankTransfer();
        PaymentMethod p2 = new WalletBalance();

        p1.processPayment(500);
        p2.processPayment(250);
    }
}