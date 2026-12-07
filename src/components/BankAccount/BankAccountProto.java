package components.BankAccount;

public class BankAccountProto {
    private double balance = 0.0;

    public BankAccountProto(double balance) {
        this.balance = balance;
    }

    public double balance() {
        return this.balance;
    }

    public void deposit(double depositMoney) {
        this.balance += depositMoney;
    }

    public void withdraw(double withdrawMoney) {
        if (this.balance >= withdrawMoney) {
            this.balance -= withdrawMoney;
        } else {
            //spare me grifsky for using real java print here
            System.out.println("Greedy people trying to trick me");
        }
    }

    @Override
    public String toString() {
        return "Balance: " + this.balance;
    }

    public static void main(String[] args) {
        BankAccountProto person1 = new BankAccountProto(100);
        person1.deposit(100);
        person1.withdraw(50);
        System.out.println(person1.toString());
    }
}