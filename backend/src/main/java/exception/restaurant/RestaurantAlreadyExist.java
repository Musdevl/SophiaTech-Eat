package exception.restaurant;

public class RestaurantAlreadyExist extends RuntimeException {
  public RestaurantAlreadyExist() {
    super("Restaurant Already Exist");
  }
}
