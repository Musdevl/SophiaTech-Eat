package exception.order;

public class CustomerAlreadyInOrder extends RuntimeException {
    public CustomerAlreadyInOrder() {
        super("Customer Already Ordering");
    }
}
