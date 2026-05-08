package exception.order;

public class PaymentFailedException extends RuntimeException {
    public PaymentFailedException() {
        super("Payment Failed");
    }
}
