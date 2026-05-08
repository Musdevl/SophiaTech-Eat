package fr.unice.polytech.entities.dish;

import java.util.List;

public class OrderedDish {

    private int dishId;
    private int restaurantId;
    private int quantity;
    private List<OrderedTopping> selectedToppings;

    public OrderedDish() {}

    public OrderedDish(int dishId, int restaurantId, int quantity, List<OrderedTopping> selectedToppings) {
        this.dishId = dishId;
        this.quantity = quantity;
        this.restaurantId = restaurantId;
        this.selectedToppings = selectedToppings;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public int getDishId(){
        return this.dishId;
    }

    public int getRestaurantId(){
        return this.restaurantId;
    }

    public List<OrderedTopping> getSelectedToppings() {
        return this.selectedToppings;
    }
}
