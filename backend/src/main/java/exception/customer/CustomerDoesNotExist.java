package exception.customer;

public class CustomerDoesNotExist extends RuntimeException {
    public CustomerDoesNotExist() {
        super("Customer Does Not Exist");
    }
}
