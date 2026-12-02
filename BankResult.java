
public class BankResult {

    String customerName;
    String customerAddress;
    long phoneNumber;
    double balance;
    public BankResult(String customerName, String customerAddress,
                           long phoneNumber, double balance) {

        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.phoneNumber = phoneNumber;
        this.balance = balance;

        System.out.println("Account Created Successfully!");
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            balance = balance + amount;
            System.out.println("Deposit success, available balance: " + balance);
        }
    }
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount > balance) {
            System.out.println("Insufficient funds");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful, remaining balance: " + balance);
        }
    }
    public void showBalance() {
        System.out.println("Your balance is " + balance);
    }
}
