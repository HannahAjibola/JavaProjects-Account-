package account;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class AccountTest {

    @Test
        public void testThatAccountBalance_5k(){
        Account account = new Account();
        assertEquals(0, account.getBalance());
        account.deposit(5000);
        assertEquals(5000, account.getBalance());
    }
    @Test
    public void testThatAccountCannotWithdrawNegative(){
        Account account = new Account();
        account.deposit(5000);
        account.withdraw(-2000);
        assertEquals(5000,account.getBalance());
    }
    @Test
    public void testThatAccountWithdraw(){
        Account account = new Account();
        account.deposit(5000);
                account.withdraw(2500);
                assertEquals(2500,account.getBalance());
    }
    @Test
    public void testThatYouCannotWithdrawMoreThanBalance(){
        Account account = new Account();
        account.deposit(5000);
        account.withdraw(10000);
        assertEquals(5000,account.getBalance());
    }
    @Test
    public void testThatYouCannotDepositNagativeAmount() {
        Account account = new Account();
        account.deposit(-5000);
        assertEquals(0, account.getBalance());
    }
}
