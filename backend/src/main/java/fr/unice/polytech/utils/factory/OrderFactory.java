package fr.unice.polytech.utils.factory;

import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.utils.logger.Logger;

import java.util.List;

public class OrderFactory {
    public Order create(String customerName, int restaurantId, List<OrderedDish> cart, int deliveryTime, Location location, PaymentType paymentType) {
        Logger.moreInfo("Creating Order object");
        return new Order(customerName, restaurantId, cart, deliveryTime, location, paymentType);
    }
}
