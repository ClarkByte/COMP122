public class InvalidPasswordException extends RuntimeException {
    
    /**
     * Constructor to make an InvalidPasswordException.
     * @param message - message to include within the exception.
     */
    public InvalidPasswordException(String message) {
        super(message);
    }
}
