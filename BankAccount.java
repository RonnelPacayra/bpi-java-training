package m4_activity6;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankAccount {

    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);
    private double balance;

    public BankAccount() {
        this.balance = 10_000.0; // Initial balance: ₱10,000
    }

    // --- Withdraw: throws both exceptions ---
    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        logger.info("Withdrawal requested: ₱{}", amount);

        if (amount <= 0) {
            logger.error("Invalid withdrawal amount: ₱{}", amount);
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            logger.error("Insufficient funds: current balance: ₱{}, requested: ₱{}", balance, amount);
            throw new InsufficientFundsException("Insufficient funds for withdrawal", balance, amount);
        }

        // Process
        balance -= amount;
        logger.info("Withdrawal completed: ₱{}, New balance: ₱{}", amount, balance);
    }

    // --- Deposit: throws InvalidAmountException only ---
    public void deposit(double amount) throws InvalidAmountException {
        logger.info("Deposit requested: ₱{}", amount);

        if (amount <= 0) {
            logger.error("Deposit failed: Deposit amount must be positive");
            throw new InvalidAmountException("Deposit amount must be positive");
        }

        if (amount > 50_000) {
            // continue processing but warn
            logger.warn("Large deposit: ₱{} - requires verification", amount);
        }

        // Process
        balance += amount;
        logger.info("Deposit completed: ₱{}, New balance: ₱{}", amount, balance);
    }

    public double getBalance() {
        return balance;
    }

    // --- Helper to run a test and log failures as required ---
    public static void runTest(BankTestOperation operation, String operationName) {
        try {
            operation.execute();
        } catch (InvalidAmountException e) {
            logger.error("{} failed: {}", operationName, e.getMessage(), e);
        } catch (InsufficientFundsException e) {
            logger.error("{} failed: {}", operationName, e.getMessage(), e);
        }
    }

    // --- Main: 5 tests using lambdas ---
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Test 1: deposit(5000)
        runTest(() -> account.deposit(5000), "Deposit");

        // Test 2: withdraw(3000)
        runTest(() -> account.withdraw(3000), "Withdrawal");

        // Test 3: deposit(-500) -> invalid
        runTest(() -> account.deposit(-500), "Deposit");

        // Test 4: withdraw(20000) -> insufficient funds
        runTest(() -> account.withdraw(20000), "Withdrawal");

        // Test 5: deposit(60000) -> large deposit (WARN), still processed
        runTest(() -> account.deposit(60000), "Deposit");
    }
}
