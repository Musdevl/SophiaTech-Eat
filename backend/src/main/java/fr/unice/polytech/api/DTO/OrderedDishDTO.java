package fr.unice.polytech.api.DTO;

import java.util.List;

public class OrderedDishDTO {

    public int dishId;
    public int restaurantId;
    public int quantity;
    public List<OrderedToppingDTO> selectedToppings;

    public OrderedDishDTO() {}

    public OrderedDishDTO(int dishId, int restaurantId, int quantity, List<OrderedToppingDTO> selectedToppings) {
        this.dishId = dishId;
        this.restaurantId = restaurantId;
        this.quantity = quantity;
        this.selectedToppings = selectedToppings;
    }
}