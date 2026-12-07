package components.BankAccount;

public abstract class BankAccountSecondary implements BankAccount {
    @Override
    public boolean canWidthdraw(double withdrawAmount) {
        boolean canWithdraw = true;
        if (withdrawAmount <= 0) {
            canWithdraw = false;
        }

        if (this.balance() < withdrawAmount) {
            canWithdraw = false;
        }
        return canWithdraw;
    }

    @Override
    public void transferMoney(BankAccount recieverAccount,
            double transferAmount) {
        this.withdraw(transferAmount);
        recieverAccount.deposit(transferAmount);
    }

    @Override
    public boolean equals(Object obj) {
        boolean equals = false;
        if (obj == this) {
            equals = true;
        }
        if (obj != null && obj.getClass() == this.getClass()) {
            BankAccount objBankAccount = (BankAccount) obj;
            //realized double need fancy delta comparison, use this to bruteforce
            //nobody cares about 1 cent anyways
            if (Math.abs(objBankAccount.balance() - this.balance()) < 0.01) {
                equals = true;
            }
        }
        return equals;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(this.balance());
    }

    @Override
    public final String toString() {
        return "Balance: " + this.balance();
    }
}
