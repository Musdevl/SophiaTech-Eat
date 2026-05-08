package exception.order;

public class OrderDoesNotExist extends RuntimeException {
    public OrderDoesNotExist() {
        super("Order Does Not Exist");
    }
}
