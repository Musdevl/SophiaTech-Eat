package exception.order;

public class InvalidDayOfWeekException extends RuntimeException {
    public InvalidDayOfWeekException(String message) {
        super(message);
    }
}
