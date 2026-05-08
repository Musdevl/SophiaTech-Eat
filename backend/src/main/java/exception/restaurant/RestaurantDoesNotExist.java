package exception.restaurant;

public class RestaurantDoesNotExist extends RuntimeException {
    public RestaurantDoesNotExist() {
        super("Restaurant Does Not Exist");
    }
}
