package fr.unice.polytech.unit_test.services;

import exception.order.CustomerAlreadyInOrder;
import exception.order.ScheduleCapacityExceeded;
import fr.unice.polytech.api.Env;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.api.Serializer.OrderSerializer;
import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.entities.dish.*;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentStatus;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.services.*;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OrderServiceTest {

    private OrderService orderService;
    private Customer mockCustomer;
    private Schedule invalid_schedule;
    private Schedule valid_schedule;
    private Location mockLocation;
    private List<OrderedDish> mockCart;

    private Dish pizza;
    private Restaurant restaurant;
    private Dish salad;


    @BeforeEach
    void setUp() {
        orderService = new OrderService();
        mockCustomer = mock(Customer.class);

        mockLocation = mock(Location.class);
        mockCart = new ArrayList<>();
        RestaurantService restaurantService1 = new RestaurantService();
        DishService dishService = new DishService();
        ScheduleService scheduleService = new ScheduleService();

        restaurantService1.clearRepository();

        restaurant = restaurantService1.createRestaurant("Chez Mario", "Dorian","1 rue Antipolis", "RESTAURANT", "ITALIAN", "empty_picture");

        scheduleService.addSchedule(restaurant.getId(), 10,0,10,30, DayOfWeek.MONDAY,0);
        invalid_schedule = scheduleService.getSchedule(scheduleService.getSchedules(restaurant.getId()).getFirst(), restaurant.getId());

        scheduleService.addSchedule(restaurant.getId(), 10,30,11,0,DayOfWeek.MONDAY,2);
        valid_schedule = scheduleService.getSchedule(scheduleService.getSchedules(restaurant.getId()).get(1), restaurant.getId());

        pizza = dishService.createDish("Pizza", 10.0, restaurant.getId(), new HashMap<>(), new ArrayList<>(),"MAINCOURSE", "PIZZA","empty_picture");
        salad = dishService.createDish("Salad", 12.0, restaurant.getId(), new HashMap<>(), new ArrayList<>(), "MAINCOURSE", "SALAD","empty_picture");

        restaurant.addDish(pizza.getId());
        restaurant.addDish(salad.getId());

        RestaurantService restaurantService = new RestaurantService();

        restaurantService.addRestaurant(restaurant);

    }

    @Test
    void testGetOrderPrice_SingleItem() {

        OrderedDish orderedPizza = new OrderedDish(pizza.getId(), restaurant.getId(), 2, new ArrayList<>());

        Order mockOrder = mock(Order.class);
        when(mockOrder.getCart()).thenReturn(List.of(orderedPizza));

        double price = orderService.getOrderPrice(mockOrder);
        assertEquals(20.0, price);

    }

    @Test
    void testGetOrderPrice_SingleItem_WithTopping() {

        List<OrderedTopping> toppings = List.of(new OrderedTopping("Olives", 2), new OrderedTopping("Tomatoes", 4));
        OrderedDish orderedPizza = new OrderedDish(pizza.getId(), restaurant.getId(), 2, toppings);


        Order mockOrder = mock(Order.class);
        when(mockOrder.getCart()).thenReturn(List.of(orderedPizza));

        double price = orderService.getOrderPrice(mockOrder);
        assertEquals(32.0, price);

    }


    @Test
    void testGetOrderPrice_MultipleItems() {

        OrderedDish orderedPizza = new OrderedDish(pizza.getId(), restaurant.getId(), 2, new ArrayList<>());
        OrderedDish orderedSalad = new OrderedDish(salad.getId(), restaurant.getId(), 1, new ArrayList<>());

        Order mockOrder = mock(Order.class);
        when(mockOrder.getCart()).thenReturn(List.of(orderedPizza, orderedSalad));

        double price = orderService.getOrderPrice(mockOrder);
        assertEquals(32.0, price);

    }


    @Test
    void testGetOrderPrice_MultipleItems_WithTopping() {

        List<OrderedTopping> toppingsPizza = List.of(new OrderedTopping("Olives", 2), new OrderedTopping("Tomatoes", 4));
        List<OrderedTopping> toppingsSalad = List.of(new OrderedTopping("Olives", 5));

        OrderedDish orderedPizza = new OrderedDish(pizza.getId(), restaurant.getId(), 2, toppingsPizza);
        OrderedDish orderedSalad = new OrderedDish(salad.getId(), restaurant.getId(), 1, toppingsSalad);

        Order mockOrder = mock(Order.class);
        when(mockOrder.getCart()).thenReturn(List.of(orderedPizza, orderedSalad));

        double price = orderService.getOrderPrice(mockOrder);
        assertEquals(49.0, price);

    }
    @Test
    void testGetOrderPrice_EmptyCart() {
        Order mockOrder = mock(Order.class);
        when(mockOrder.getCart()).thenReturn(Collections.emptyList());

        double price = orderService.getOrderPrice(mockOrder);

        assertEquals(0.0, price);
    }


    @Test
    void testFinalizeOrder() {
        Order order = this.orderService.createOrder("jean", 0,List.of(new OrderedDish(pizza.getId(), restaurant.getId(), 2, new ArrayList<>())), 0, Location.E109, PaymentType.CARD);
        try (MockedStatic<HttpUtils> mockedHttpUtils = mockStatic(HttpUtils.class)) {
            // On ne "set" pas le mockedHttpUtils car la méthode appeler doit renvoyer null.
            this.orderService.finalizeOrder(order);
            assertEquals(PaymentStatus.DONE, order.getPaymentStatus());
        }

    }


    @Test
    void testAuthorizeOrder_Valid() {
        OrderTimeoutService orderTimeoutService = new OrderTimeoutService();
        String request_result = """
        {"restaurantId": 1,"startTime":"12:00:00",
         "endTime":"14:30:00","dayOfWeek": 1,"capacity": 50}
        """;

        try (MockedStatic<HttpUtils> mockedHttpUtils = mockStatic(HttpUtils.class)) {
            mockedHttpUtils.when(() -> HttpUtils.getJson(
                    Env.get("RESTAURANT_SERVICE_URL")
                            + "restaurants/" + restaurant.getId()
                            + "/schedules/" + valid_schedule.getId()
            )).thenReturn(request_result);

            assertDoesNotThrow(() -> orderService.authorizeOrder(valid_schedule.getId(), restaurant.getId()));
            assertDoesNotThrow(() -> orderTimeoutService.isCustomerOrdering("Dorian"));
        }
    }


    @Test
    void testAuthorizeOrder_InvalidSchedule() {
        OrderTimeoutService orderTimeoutService = new OrderTimeoutService();
        String request_result = """
        {"restaurantId": 1,"startTime":"12:00:00",
         "endTime":"14:30:00","dayOfWeek": 1,"capacity": 0}
        """;

        try (MockedStatic<HttpUtils> mockedHttpUtils = mockStatic(HttpUtils.class)) {
            mockedHttpUtils.when(() -> HttpUtils.getJson(
                    Env.get("RESTAURANT_SERVICE_URL")
                            + "restaurants/" + restaurant.getId()
                            + "/schedules/" + invalid_schedule.getId()
            )).thenReturn(request_result);

            assertDoesNotThrow(() -> orderTimeoutService.isCustomerOrdering("Dorian"));
            assertThrows(ScheduleCapacityExceeded.class,
                    () -> orderService.authorizeOrder(invalid_schedule.getId(), restaurant.getId())
            );
        }
    }


    @Test
    void testAuthorizeOrder_InvalidCustomer(){
        OrderTimeoutService orderTimeoutService = new OrderTimeoutService();
        Order order = new Order("Dorian", 0, new ArrayList<>(), 0, Location.E109, PaymentType.CARD);

        String request_result = """
    {"restaurantId": 1,"startTime":"12:00:00",
         "endTime":"14:30:00","dayOfWeek": 1,"capacity": 50}
    """;

        try (MockedStatic<HttpUtils> mockedHttpUtils = mockStatic(HttpUtils.class)) {

            mockedHttpUtils.when(() -> HttpUtils.getJson(anyString()))
                    .thenReturn(request_result);

            mockedHttpUtils.when(() -> HttpUtils.putJson(anyString(), anyString()))
                    .thenAnswer(invocation -> null);

            orderTimeoutService.lockSchedule(order);

            assertDoesNotThrow(() -> orderService.authorizeOrder(valid_schedule.getId(), restaurant.getId()));
            assertThrows(CustomerAlreadyInOrder.class, () -> orderTimeoutService.isCustomerOrdering("Dorian"));
        }
    }


    @Test
    void testCreateOrder() {

        Order createdOrder = orderService.createOrder(
                mockCustomer.getCustomerName(),
                restaurant.getId(),
                mockCart,
                invalid_schedule.getId(),
                mockLocation,
                PaymentType.CARD
        );

        assertNotNull(createdOrder);
    }
}
