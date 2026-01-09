package m4_activity5;

//Custom Exception for Invalid Account Number Length
class InvalidAccountNumberException extends Exception {
 public InvalidAccountNumberException(String message) {
     super(message);
 }
}

//Custom Exception for Invalid Account Number Format
class InvalidAccountFormatException extends RuntimeException {
 public InvalidAccountFormatException(String message) {
     super(message);
 }
}

public class AccountValidator {

	// Method to validate account number
    public static void validateAccountNumber(String accountNumber) throws InvalidAccountNumberException {
        if (accountNumber == null) {
            throw new NullPointerException("Account number cannot be null");
        }

        // Check if account number contains only digits
        for (char ch : accountNumber.toCharArray()) {
            if (!Character.isDigit(ch)) {
                throw new InvalidAccountFormatException("Account number must contain only digits");
            }
        }

        // Check length
        if (accountNumber.length() != 10) {
            throw new InvalidAccountNumberException("Account number must be exactly 10 digits");
        }

        System.out.println("Valid account number: " + accountNumber);
    }

 // Method to test validation without repeating try-catch blocks
    public static void testValidation(int testNumber, String description, String accountNumber) {
        System.out.println("Test " + testNumber + ": " + description);
        try {
            validateAccountNumber(accountNumber);
        } catch (InvalidAccountNumberException e) {
            System.out.println("Warning: " + e.getMessage());
        } catch (InvalidAccountFormatException e) {
            System.out.println("Warning: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Warning: " + e.getMessage());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Account Number Validation Test ===");

        // Test cases labeled 1 to 5
        testValidation(1, "Valid account (1234567890)", "1234567890");
        testValidation(2, "Too short (123)", "123");
        testValidation(3, "Contains letters (12345A890)", "12345A890");
        testValidation(4, "Contains space (1234 567890)", "1234 567890");
        testValidation(5, "Null value", null);
    }

}
