package exception.customer;

public class CustomerAlreadyExists extends RuntimeException {
    public CustomerAlreadyExists() {
        super("Customer Already Exists");
    }
}
