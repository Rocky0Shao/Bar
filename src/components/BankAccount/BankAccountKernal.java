package components.BankAccount;

import components.standard.Standard;

/**
 * this is a bank accound model class BankAccountKernal
 */
public interface BankAccountKernal extends Standard<BankAccount> {

    /**
     * this add money to the bank account
     *
     * @param depositAmount
     *            the depositAmount in dollar.cents
     * @requires depositAmount >0
     * @ensures this = #this + depositAmount
     */
    void deposit(double depositAmount);

    /**
     * this takes money from the account
     *
     * @updates this
     * @requires this > 0 and widthdrawAmount > 0 and this > withdrawAmount
     * @param widthdrawAmount
     *            the widthdrawAmount to widhtraw
     * @ensures this = #this - widthrawAmount
     */

    void withdraw(double widthdrawAmount);

    /**
     * this return how much money left in the bank
     *
     * @return how much money in bank
     */
    double balance();
}