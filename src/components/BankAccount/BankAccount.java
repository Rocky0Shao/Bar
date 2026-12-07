package components.BankAccount;

public interface BankAccount extends BankAccountKernal {

    /**
     * tells withouter widthdraw valid
     *
     * @param widthdrawAmount
     *            the amount client want to take out
     * @return if widhdrwaAmount is positive, and the balance affords the
     *         widthdrwa
     */
    boolean canWidthdraw(double widthdrawAmount);

    /**
     * this method move money from one account to the other
     *
     * @param reciverAccount
     *            the bank account to get money
     * @param transferAmount
     *            the amount to transfer
     * @updates this, recieverAccount
     * @requires transferAmount > 0, this > transferAmount
     * @ensures this = #this - transferAmount, reciverAccount = #reciverAccont +
     *          transferAmount
     */
    void transferMoney(BankAccount reciverAccount, double transferAmount);

}
