package fr.unice.polytech.facades;

import exception.order.*;
import fr.unice.polytech.api.Env;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.api.Serializer.OrderSerializer;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.services.CustomerService;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.services.*;
import fr.unice.polytech.utils.logger.Logger;

import java.util.List;

public class OrderFacade {

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final OrderTimeoutService orderTimeoutService;

    public OrderFacade(){
        this.orderService = new OrderService();
        this.paymentService = new PaymentService();
        this.orderTimeoutService = new OrderTimeoutService();
    }

    /*
    On suppose que si le router appel cette méthode, c'est que l'utilisateur est passé par checkUserAccount
    et qu'il a rempli tout le formulaire.
     */


    public Order placeOrder(String customerName, int restaurantId, int scheduleId, Location location, List<OrderedDish> cart, String paymentInfo, PaymentType paymentType) throws OrderFacadeException {

        try{
            Logger.log("Trying to place order ...");
            Logger.moreInfo("Order params :\n\t- customerName = " + customerName + "\n\t- restaurantId = " + restaurantId + "\n\t- scheduleId = " + scheduleId + "\n\t- location = " + location + "\n\t- cart = " + cart + "\n\t- paymentInfo = " + paymentInfo + "\n\t- paymentType = " + paymentType);

            orderTimeoutService.isCustomerOrdering(customerName);

            Order newOrder = orderService.initOrder(customerName,restaurantId,cart, scheduleId,  location,paymentType);
            orderTimeoutService.lockSchedule(newOrder);

            HttpUtils.getJson(Env.get("CUSTOMER_SERVICE_URL") + "customers/check-customer-account/" + customerName);

            boolean paymentHasSucceed = paymentService.processPayment(newOrder, paymentInfo, customerName);

            if(paymentHasSucceed) {
                Logger.moreInfo("Payment successful");
                orderService.finalizeOrder(newOrder);
                orderTimeoutService.endTimer(newOrder);
            } else {
                Logger.moreInfo("Payment failed");
                orderTimeoutService.freeSchedule(newOrder);
                throw new PaymentFailedException();
            }

            Logger.log("Successfully placed order with id : " + newOrder.getId());
            return newOrder;
        } catch (Exception e){
            throw new OrderFacadeException(e.getMessage());
        }
    }

    public Order getOrder(int orderId) {
        Logger.log("Get order with id " + orderId);
        return orderService.getOrder(orderId);
    }

    public List<Integer> getOnGoingOrdersIds(){
        Logger.log("Get onGoingOrdersIds");
        return orderTimeoutService.getOnGoingOrdersIds();
    }

}
