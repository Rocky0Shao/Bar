public class BankAccountSecondary implements BankAccount {
    @Override
    public boolean canWidthdraw(double withdrawAmount) {
        boolean canWithdraw = true;
        if (withdrawAmount < 0) {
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
        if (obj.getClass() == this.getClass()) {
            BankAccount objBankAccount = (BankAccount) obj;
            if (objBankAccount.balance() == this.balance()) {
                equals = true;
            }
        }
        return equals;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(this.balance());
    }
}
