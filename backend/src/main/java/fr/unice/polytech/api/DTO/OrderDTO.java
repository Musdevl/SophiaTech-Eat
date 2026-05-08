package fr.unice.polytech.api.DTO;

import fr.unice.polytech.entities.dish.OrderedDish;

import java.util.List;

public class OrderDTO {


    public String customerName;
    public int restaurantId;
    public List<OrderedDish> orderedDishes;
    public int scheduleId;
    public String location;
    public String paymentType;
    public String paymentInfo;

    public OrderDTO() {}

}
