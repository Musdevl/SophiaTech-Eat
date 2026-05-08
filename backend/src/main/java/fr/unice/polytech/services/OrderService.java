package fr.unice.polytech.services;

import exception.order.CustomerAlreadyInOrder;
import exception.order.OrderDoesNotExist;
import exception.order.OrderFailCreationException;
import exception.order.ScheduleCapacityExceeded;
import fr.unice.polytech.api.DTO.ScheduleDTO;
import fr.unice.polytech.api.Env;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.api.Serializer.OrderSerializer;
import fr.unice.polytech.api.Serializer.ScheduleSerializer;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentStatus;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.repositories.OrderRepository;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.Topping;
import fr.unice.polytech.utils.factory.OrderFactory;
import fr.unice.polytech.utils.logger.Logger;

import java.util.List;
import java.util.Optional;

public class OrderService {

    private final DishService dishService;
    private final OrderFactory orderFactory;
    private static OrderRepository orderRepository;

    public OrderService(){
        dishService = new DishService();
        orderFactory = new OrderFactory();
        orderRepository = new OrderRepository();
    }

    public Order getOrder(int orderId){
        Optional<Order> o = orderRepository.getById(orderId);
        if (o.isPresent()) {
            return o.get();
        }
        throw new OrderDoesNotExist();
    }

    public double getOrderPrice(Order order){
        double total = 0;
        for(OrderedDish orderedDish : order.getCart()){
            int dishId = orderedDish.getDishId();

            Dish dish = dishService.getDish(dishId);
            double dishPrice = dish.getPrice();

            for(Topping topping : orderedDish.getSelectedToppings()){
                dishPrice += topping.getPrice();
            }

            total += dishPrice * orderedDish.getQuantity();

        }
        return total;
    }

    public Order createOrder(String customerName, int restaurantId, List<OrderedDish> cart, int scheduleId, Location location, PaymentType paymentType){
        return orderFactory.create(customerName, restaurantId, cart, scheduleId, location, paymentType);
    }

    public void setOrderPaymentStatus(Order order, PaymentStatus status){
        order.setPaymentStatus(status);
    }

    public void addOrder(Order order){
        orderRepository.add(order);
    }

    public void finalizeOrder(Order order) {
        try{
            this.setOrderPaymentStatus(order, PaymentStatus.DONE);
            this.addOrder(order);
            HttpUtils.postJson(Env.get("CUSTOMER_SERVICE_URL") + "customers/"+order.getCustomerName()+"/order-history" , OrderSerializer.orderIdToJson(order.getId()));
        } catch(Exception e){
            throw new OrderFailCreationException("Order creation failed");
        }
    }

    public void authorizeOrder(int scheduleId, int restaurantId) throws Exception {
        String scheduleJson = HttpUtils.getJson(Env.get("RESTAURANT_SERVICE_URL") + "restaurants/" + restaurantId + "/schedules/" + scheduleId);
        ScheduleDTO schedule = ScheduleSerializer.jsonToScheduleDTO(scheduleJson);
        if(schedule.capacity <= 0) {
            throw new ScheduleCapacityExceeded();
        }
        Logger.moreInfo("The schedule capacity is valid: " + schedule.capacity);
    }

    public void clearRepository(){
        orderRepository.clear();
    }

    public Order initOrder(String customerName, int restaurantId, List<OrderedDish> cart, int scheduleId, Location location, PaymentType paymentType) throws Exception {
        this.authorizeOrder(scheduleId, restaurantId);
        this.checkCart(cart);
        return this.createOrder(customerName, restaurantId, cart, scheduleId, location, paymentType);
    }

    public void checkCart(List<OrderedDish> cart){
        for(int i = 0; i < cart.size() - 1; i++){
            if(cart.get(i).getRestaurantId() != cart.get(i + 1).getRestaurantId()){
                throw new OrderFailCreationException("The cart have dishes from different restaurants");
            }
        }
    }

}
