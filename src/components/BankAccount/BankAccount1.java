package components.BankAccount;

/**
 * this is an actual implementation
 *
 * @convention accountBalance >=0
 * @correspondence this = $this.accountBalance
 */
public class BankAccount1 extends BankAccountSecondary {

    //how much money have/left
    private double accountBalance;

    //create new rep
    public void createNewRep() {
        this.accountBalance = 0.0;
    }

    /**
     * create empty account new accont balance = 0
     */
    public BankAccount1() {
        this.createNewRep();
    }

    @Override
    public void deposit(double depositAmount) {
        this.accountBalance += depositAmount;
    }

    @Override
    public void withdraw(double withdrawAmount) {
        this.accountBalance -= withdrawAmount;
    }

    @Override
    public double balance() {
        return this.accountBalance;
    }

    @Override
    public BankAccount newInstance() {
        return new BankAccount1();
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public void transferFrom(BankAccount source) {
        double sourceBalance = source.balance();
        this.createNewRep();
        this.deposit(sourceBalance);

        BankAccount1 newSource = (BankAccount1) source;
        newSource.createNewRep();
    }

}
