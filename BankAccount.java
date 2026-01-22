package m4_activity7;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankAccount {

    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);
    private double balance;

    public BankAccount() {
        this.balance = 10_000.0; // Initial balance: ₱10,000
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        logger.info("Withdrawal requested: ₱{}", amount);

        if (amount <= 0) {
            logger.error("Invalid withdrawal amount: ₱{}", amount);
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            logger.error("Insufficient funds: {} available", balance);
            throw new InsufficientFundsException("Insufficient funds for withdrawal", balance, amount);
        }

        balance -= amount;
        logger.info("Withdrawal completed: ₱{}, New balance: ₱{}", amount, balance);
    }

    public void deposit(double amount) throws InvalidAmountException {
        logger.info("Deposit requested: ₱{}", amount);

        if (amount <= 0) {
            logger.error("Deposit failed: Deposit amount must be positive");
            throw new InvalidAmountException("Deposit amount must be positive");
        }

        if (amount > 50_000) {
            logger.warn("Large deposit: ₱{} - requires verification", amount);
        }

        balance += amount;
        logger.info("Deposit completed: ₱{}, New balance: ₱{}", amount, balance);
    }

    public static void runTest(BankTestOperation operation, String operationName) {
        try {
            operation.execute();
        } catch (InvalidAmountException e) {
            logger.error("{} failed: {}", operationName, e.getMessage(), e);
        } catch (InsufficientFundsException e) {
            logger.error("{} failed: {}", operationName, e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        runTest(() -> account.deposit(5000), "Deposit");
        runTest(() -> account.withdraw(3000), "Withdrawal");
        runTest(() -> account.deposit(-500), "Deposit");
        // Match desired output: insufficient funds with only ₱12000.0 available
        runTest(() -> account.withdraw(70000), "Withdrawal");
        runTest(() -> account.deposit(60000), "Deposit");
    }
}
