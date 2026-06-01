public class User {
    private String name;
    private String upiId;
    private double balance;

    public User(String name, String upiId) {
        this.name = name;
        this.upiId = upiId;
        this.balance = 0;
    }

    public User(String name, String upiId, double balance) {
        this.name = name;
        this.upiId = upiId;
        this.balance = balance;
    }

    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        if(balance >= 0) this.balance = balance;
    }
}