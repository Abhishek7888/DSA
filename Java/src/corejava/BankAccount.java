package src.corejava;

public class BankAccount {
    static final double INTEREST_RATE = 0.10;
    int accountNumber;
    String name;
    int balance;

    BankAccount(int accountNumber, String name, int balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    void accounDetails() {
        System.out.println("Account Details " + this.accountNumber + " " + this.name + " " + this.balance);
    }

    void deposit(int amount) {

        if (amount <= 0) {
            System.out.println("Enter valid amount");
            return;
        }

        this.balance += amount;

        System.out.println("Deposited: " + amount);
    }

    double simpleInterest(double principal) {

        double timeInYears = 12.0 / 12;

        return principal * INTEREST_RATE * timeInYears;
    }
    static void main() {
        BankAccount bankAccount = new BankAccount(1, "Bob", 1000);
        bankAccount.accounDetails();
        bankAccount.deposit(100);
        System.out.println(bankAccount.simpleInterest(1000));
    }
}
