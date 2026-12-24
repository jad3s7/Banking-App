package exception;

/**
 * Thrown when an account doesn't have enough money for a withdrawal.
 */
public class InsufficientFundsException extends BankingException {

    public InsufficientFundsException(String message) {
        // Required by Java — forwards the message up the chain.
        super(message);
    }
}
