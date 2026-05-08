package fr.unice.polytech.services;

import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.utils.logger.Logger;

public class PaymentService {

    private final OrderService orderService = new OrderService();

    private final CustomerService customerService = new CustomerService();

    public boolean initializePayment(double price, String paymentInformation) {
        return true;
    }

    public boolean initializePaymentWithCredit(double price, Customer customer){
        if(customer.getCredit() >= price) {
            customer.setCredit(customer.getCredit() - price);
            return true;
        }
        return false;
    }

    public boolean processPayment(Order order, String paymentInformation, String customerName) {
        Logger.moreInfo("Processing Payment ");
        double price = orderService.getOrderPrice(order);
        return switch (order.getPaymentType()) {
            case CARD -> initializePayment(price, paymentInformation);
            case CREDITS -> initializePaymentWithCredit(price, customerService.getCustomer(customerName));
        };
    }
}
