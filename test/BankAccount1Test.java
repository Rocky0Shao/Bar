import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.BankAccount.BankAccount;
import components.BankAccount.BankAccount1;

public class BankAccount1Test {

    @Test
    public void testConstructor() {
        BankAccount a = new BankAccount1();
        boolean equal = Math.abs(0.0 - a.balance()) < 0.01;
        assertEquals(equal, true);
    }

    @Test
    public void testDeposit() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        boolean equal = Math.abs(100.0 - a.balance()) < 0.01;
        assertEquals(equal, true);
    }

    @Test
    public void testWithdraw() {
        BankAccount a = new BankAccount1();
        a.deposit(200.0);
        a.withdraw(100.0);
        boolean equal = Math.abs(100.0 - a.balance()) < 0.01;
        assertEquals(equal, true);
    }

    @Test
    public void testDepositWithdrawMultiple() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        a.deposit(50.0);
        a.withdraw(30.0);
        a.withdraw(30.0);
        boolean equal = Math.abs(90.0 - a.balance()) < 0.01;
        assertEquals(equal, true);
    }

    @Test
    public void testBalance() {
        BankAccount a = new BankAccount1();
        a.deposit(50.0);
        double aBalance = a.balance();
        boolean equal = Math.abs(50.0 - aBalance) < 0.01;
        assertEquals(equal, true);

    }

    @Test
    public void testClear() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        a.clear();
        boolean equal = Math.abs(0.0 - a.balance()) < 0.01;
        assertEquals(equal, true);
    }

    @Test
    public void testNewInstance() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        BankAccount b = a.newInstance();
        assertEquals(a.getClass(), b.getClass());
        boolean equal = Math.abs(0 - b.balance()) < 0.01;
        assertEquals(equal, true);
    }

    @Test
    public void testTransferFrom() {
        BankAccount a = new BankAccount1();
        BankAccount b = new BankAccount1();
        a.deposit(100.0);
        b.deposit(20.0);
        b.transferFrom(a);
        boolean bEqual = Math.abs(100.0 - b.balance()) < 0.01;
        assertEquals(bEqual, true);
        boolean aEq = Math.abs(0.0 - a.balance()) < 0.01;
        assertEquals(aEq, true);
    }
}