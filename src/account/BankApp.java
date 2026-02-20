package account;

public class BankApp {
        private Account account;

        public BankApp() {
            account = new Account();
        }

        public void deposit(int amount) {
            account.deposit(amount);
        }

        public void withdraw(int amount) {
            account.withdraw(amount);
        }

        public int checkBalance() {
            return account.getBalance();
        }
    }


