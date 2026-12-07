import components.BankAccount.BankAccount;
import components.BankAccount.BankAccount1;

public class FindBalanceDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount1();
        // todays a pay day, you got 1 k and decided to spend 200, how much you still have?

        account.deposit(1000.0);
        account.withdraw(200.0);

        System.out.println("Money you still have: $" + account.balance());
    }
}