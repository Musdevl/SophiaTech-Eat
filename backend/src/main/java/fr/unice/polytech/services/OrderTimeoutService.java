package fr.unice.polytech.services;

import exception.order.CustomerAlreadyInOrder;
import fr.unice.polytech.api.DTO.ScheduleDTO;
import fr.unice.polytech.api.Env;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.api.Serializer.ScheduleSerializer;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentStatus;
import fr.unice.polytech.utils.logger.Logger;

import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import static fr.unice.polytech.api.HttpUtils.getJson;

public class OrderTimeoutService {

    private final int CORE_POOL_SIZE = 10;
    private int TIME_OUT_DELAY = 15;
    private final ScheduledExecutorService scheduler;
    private final Map<Order, ScheduledFuture<?>> onGoingOrders = new HashMap<>();

    public OrderTimeoutService(){
        scheduler = Executors.newScheduledThreadPool(CORE_POOL_SIZE);
    }

    public void setTimeoutDelay(int delay){
        this.TIME_OUT_DELAY = delay;
    }

    /***
     * Start a timer of X minutes and remove the order if the timer goes out
     * @param order is the order on which we want to apply the timeout
     */
    public void lockSchedule(Order order) {
        Logger.moreInfo("Locking schedule for order " + order.getId());
        callScheduleDecrementation(order);

        ScheduledFuture<?> future = scheduler.schedule(() -> {
            if (!onGoingOrders.containsKey(order)) {
                // The order doesn't exist anymore
                return;
            }

            endTimer(order);

            if(order.getPaymentStatus() == PaymentStatus.PENDING) {
                callScheduleIncrementation(order);
            }

        }, TIME_OUT_DELAY, TimeUnit.MINUTES);

        onGoingOrders.put(order, future);
    }

    /***
     * End the timer and increase the capacity of the order's schedule by one
      * @param order is the order that we want to remove the timeout
     */
    public void endTimer(Order order) {
        onGoingOrders.remove(order);
    }


    public void freeSchedule(Order order) throws Exception {
        this.endTimer(order);
        callScheduleIncrementation(order);
    }

    /***
     * Check whether the customer in question already has an order in progress.
     * @param customerName is the name of customer on whom we are checking the availability to place an order
     * @return whether true if the customer has an order in progress or false if it's not the case
     */

    public void isCustomerOrdering(String customerName){
        for(Order o : onGoingOrders.keySet()){
            if(Objects.equals(o.getCustomerName(), customerName)){
                Logger.moreInfo("Customer Order Exists");
                throw new CustomerAlreadyInOrder();
            }
        }
        Logger.moreInfo("The customer is not currently ordering");
    }

    public List<Integer> getOnGoingOrdersIds(){
        Set<Integer> dishIds = new HashSet<>();
        for(Order order : this.onGoingOrders.keySet()){
            Logger.moreInfo("On going order with id : " + order.getId());
            for(OrderedDish orderedDish : order.getCart()){
                dishIds.add(orderedDish.getDishId());
            }
        }
        return new ArrayList<>(dishIds);
    }

    private void callScheduleDecrementation(Order order) {
        try {
            HttpUtils.getJson(Env.get("RESTAURANT_SERVICE_URL") + "restaurants/" + order.getRestaurantId() + "/schedules/" + order.getSchedule()+"/capacity/decrement");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void callScheduleIncrementation(Order order) {
        try{
            HttpUtils.getJson(Env.get("RESTAURANT_SERVICE_URL") + "restaurants/" + order.getRestaurantId() + "/schedules/" + order.getSchedule()+"/capacity/increment");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private String retrieveScheduleJson(Order order) throws Exception {
        return HttpUtils.getJson(Env.get("RESTAURANT_SERVICE_URL") + "restaurants/" + order.getRestaurantId() + "/schedules/" + order.getSchedule() + "/capacity");
    }



}
