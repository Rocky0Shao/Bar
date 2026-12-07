import components.BankAccount.BankAccount;
import components.BankAccount.BankAccount1;

public class TransferMoneyDemo {
    public static void main(String[] args) {
        //you have 1k deposit to checking
        BankAccount checking = new BankAccount1();
        checking.deposit(1000.0);

        //you decided to open a crypto wallet account
        BankAccount cryptoWallet = new BankAccount1();
        checking.transferMoney(cryptoWallet, 300.0);

        System.out.println("Checking: $" + checking.balance());
        System.out.println("Bitcoin Wallet: $" + cryptoWallet.balance());
    }
}