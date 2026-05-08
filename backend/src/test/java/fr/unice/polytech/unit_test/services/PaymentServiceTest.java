package fr.unice.polytech.unit_test.services;

import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.services.CustomerService;
import fr.unice.polytech.services.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// TODO modifier avec l'implementation de mocks
class PaymentServiceTest {

    PaymentService paymentService = new PaymentService();

    @Test
    void initializePayment() {
        assertTrue(paymentService.initializePayment(19.99, "Visa-1212"));
    }

    @Test
    void initializePaymentWithCredit() {
        Customer jean = new Customer("Jean");
        jean.setCredit(20.0);
        assertTrue(paymentService.initializePaymentWithCredit(19.0,jean));

        jean.setCredit(20.0);
        assertTrue(paymentService.initializePaymentWithCredit(20.0,jean));

        jean.setCredit(20.0);
        assertFalse(paymentService.initializePaymentWithCredit(21.0,jean));

    }

    @Test
    void processPayment() {
        Order order = mock(Order.class);
        when(order.getPaymentType()).thenReturn(PaymentType.CARD);
        assertTrue(paymentService.processPayment(order, "visa", "Dorian"));
    }
}