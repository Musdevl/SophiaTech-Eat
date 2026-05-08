package fr.unice.polytech.entities.order;

import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.restaurant.Schedule;

import java.util.Date;
import java.util.List;

public class Order {

    private final String customerId;
    private final List<OrderedDish> cart;
    private final int scheduleId;
    private final Location location;
    private PaymentStatus paymentStatus;
    private final PaymentType paymentType;
    private Date creationDate;
    private final int id;
    private final int restaurantId;

    private static int counter = 0;

    public Order(String customerName, int restaurantId, List<OrderedDish> cart, int scheduleId, Location location, PaymentType paymentType){
        this.id = counter++;
        this.customerId = customerName;
        this.cart = cart;
        this.scheduleId = scheduleId;
        this.location = location;
        this.creationDate = new Date();
        this.restaurantId = restaurantId;
        this.paymentStatus = PaymentStatus.PENDING;
        this.creationDate = new Date();
        this.paymentType = paymentType;
    }

    public String getCustomerName() {
        return customerId;
    }

    public Date getCreationDate() {return this.creationDate;}

    public int getId(){ return this.id; }

    public List<OrderedDish> getCart() {
        return cart;
    }

    public int getSchedule() {
        return scheduleId;
    }

    public Location getLocation() {
        return location;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public int getRestaurantId() { return this.restaurantId; }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public PaymentType getPaymentType() {
        return this.paymentType;
    }
}
