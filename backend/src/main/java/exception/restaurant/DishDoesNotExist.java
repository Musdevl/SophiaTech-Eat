package exception.restaurant;

public class DishDoesNotExist extends RuntimeException {
    public DishDoesNotExist() {
        super("Dish Does Not Exist");
    }
}
