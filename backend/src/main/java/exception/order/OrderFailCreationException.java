package exception.order;

public class OrderFailCreationException extends RuntimeException {
    public OrderFailCreationException(String message) {
        super(message);
    }
}
