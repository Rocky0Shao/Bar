
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.BankAccount.BankAccount;
import components.BankAccount.BankAccount1;

public class BankAccountSecondaryTest {

    @Test
    public void testCanWithdraw() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        boolean actual = a.canWidthdraw(50.0);
        assertEquals(actual, true);
    }

    @Test
    public void testCanWithdrawNegative() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        boolean actual = a.canWidthdraw(-1.0);
        assertEquals(actual, false);
    }

    @Test
    public void testCanWithdrawZero() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        boolean actual = a.canWidthdraw(990.0);
        assertEquals(actual, false);
    }

    @Test
    public void testCanOverWithdraw() {
        BankAccount a = new BankAccount1();
        a.deposit(100.0);
        boolean actual = a.canWidthdraw(101.0);
        assertEquals(actual, false);
    }

    @Test
    public void testTransferMoney() {
        BankAccount a = new BankAccount1();
        BankAccount b = new BankAccount1();
        a.deposit(100.0);
        b.deposit(100.0);
        a.transferMoney(b, 50.0);
        boolean aEq = Math.abs(50.0 - a.balance()) < 0.001;
        assertEquals(aEq, true);
        boolean bEq = Math.abs(150.0 - b.balance()) < 0.001;
        assertEquals(bEq, true);
    }

    @Test
    public void testEqualsAlias() {
        BankAccount a = new BankAccount1();
        a.deposit(50.0);
        boolean equal = a.equals(a);
        assertEquals(equal, true);
    }

    @Test
    public void testEqualsSameBalance() {
        BankAccount a = new BankAccount1();
        BankAccount b = new BankAccount1();
        a.deposit(50.0);
        b.deposit(50.0);
        boolean equal = a.equals(b);
        assertEquals(equal, true);
    }

    @Test
    public void testEqualsDifferentBalances() {
        BankAccount a = new BankAccount1();
        BankAccount b = new BankAccount1();
        a.deposit(50.0);
        b.deposit(150.0);
        boolean aEq = a.equals(b);
        assertEquals(aEq, false);

        boolean bEq = b.equals(a);
        assertEquals(bEq, false);
    }

    @Test
    public void testEqualsNull() {
        BankAccount a = new BankAccount1();
        boolean equal = a.equals(null);
        assertEquals(equal, false);
    }

    @Test
    public void testEqualsWrongType() {
        BankAccount a = new BankAccount1();
        boolean equal = a.equals("hello");
        assertEquals(equal, false);
    }

    @Test
    public void testToString() {
        BankAccount a = new BankAccount1();
        a.deposit(50.0);
        String actualString = a.toString();
        boolean actual = actualString.equals("Balance: 50.0");
        assertEquals(actual, true);
    }

    @Test
    public void testHashCodeSameBalance() {
        BankAccount a = new BankAccount1();
        BankAccount b = new BankAccount1();
        a.deposit(50.0);
        b.deposit(50.0);

        int aHash = a.hashCode();

        assertEquals(b.hashCode(), aHash);
    }

    @Test
    public void testHashCodeDiffBalance() {
        BankAccount a = new BankAccount1();
        BankAccount b = new BankAccount1();
        a.deposit(50.0);
        b.deposit(50.0);

        int aHash = a.hashCode();
        int bHash = b.hashCode();

        assertEquals(aHash == bHash, true);
    }

}