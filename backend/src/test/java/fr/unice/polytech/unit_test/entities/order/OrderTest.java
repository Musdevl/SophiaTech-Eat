package fr.unice.polytech.unit_test.entities.order;

import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentStatus;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// Minimal placeholder classes and enums for testing purposes
public class OrderTest {

    private Customer mockCustomer;
    private List<OrderedDish> mockCart;
    private Schedule mockDeliveryTime;
    private Location mockLocation;
    private Restaurant mockRestaurant;

    @BeforeEach
    void setUp() {
        mockCustomer = mock(Customer.class);
        mockCart = Collections.singletonList(mock(OrderedDish.class));
        mockDeliveryTime = mock(Schedule.class);
        mockLocation = mock(Location.class);
        mockRestaurant = mock(Restaurant.class);


        when(mockRestaurant.getId()).thenReturn(0);
        when(mockDeliveryTime.getId()).thenReturn(0);
    }

    @Test
    void testOrderInitializationAndGetters() {
        Order order = new Order(mockCustomer.getCustomerName(), mockRestaurant.getId(), mockCart, mockDeliveryTime.getId(), mockLocation, PaymentType.CARD);

        assertEquals(mockCustomer.getCustomerName(), order.getCustomerName());
        assertEquals(mockCart, order.getCart());
        assertEquals(mockDeliveryTime.getId(), order.getSchedule());
        assertEquals(mockLocation, order.getLocation());
        assertEquals(PaymentStatus.PENDING, order.getPaymentStatus());
    }

    @Test
    void testInitialPaymentStatusIsPending() {
        Order order = new Order(mockCustomer.getCustomerName(), mockRestaurant.getId(),mockCart, mockDeliveryTime.getId(), mockLocation, PaymentType.CARD);

        assertEquals(PaymentStatus.PENDING, order.getPaymentStatus());
    }
}
