package account;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAppTest {

    @Test
    public void testDepositInBankApp() {
        BankApp bankApp = new BankApp();
        bankApp.deposit(10000);
        assertEquals(10000, bankApp.checkBalance());
    }

    @Test
    public void testWithdrawInBankApp() {
        BankApp bankApp = new BankApp();
        bankApp.deposit(10000);
        bankApp.withdraw(4000);
        assertEquals(6000, bankApp.checkBalance());
    }

    @Test
    public void testCannotWithdrawMoreThanBalance() {
        BankApp bankApp = new BankApp();
        bankApp.deposit(5000);
        bankApp.withdraw(7000);
        assertEquals(5000, bankApp.checkBalance());
    }

    @Test
    public void testCannotDepositNegativeAmount() {
        BankApp bankApp = new BankApp();
        bankApp.deposit(-3000);
        assertEquals(0, bankApp.checkBalance());
    }
}
