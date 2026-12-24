package exception;

/**
 * Base class for all banking errors.
 * Other exceptions (AccountNotFound, InsufficientFunds) extend this one,
 * so you can catch ANY banking error with one catch block.
 */
public class BankingException extends RuntimeException {

    public BankingException(String message) {
        // Required by Java — forwards the message to RuntimeException.
        super(message);
    }
}
