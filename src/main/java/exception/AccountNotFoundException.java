package exception;

/**
 * Thrown when code asks for an account that doesn't exist.
 */
public class AccountNotFoundException extends BankingException {

    public AccountNotFoundException(String message) {
        // Required by Java — forwards the message up the chain.
        super(message);
    }
}
