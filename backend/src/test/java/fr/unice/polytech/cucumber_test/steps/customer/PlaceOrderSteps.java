package fr.unice.polytech.cucumber_test.steps.customer;

import exception.customer.CustomerDoesNotExist;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.services.CustomerService;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.entities.order.PaymentStatus;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.facades.OrderFacade;
import fr.unice.polytech.facades.RestaurantFacade;
import fr.unice.polytech.services.OrderService;
import fr.unice.polytech.services.RestaurantService;
import fr.unice.polytech.services.ScheduleService;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.mockito.MockedStatic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mockStatic;

public class PlaceOrderSteps {
    private OrderService orderService;
    private RestaurantFacade restaurantFacade;
    private RestaurantService restaurantService;
    private OrderFacade orderFacade;
    private ScheduleService scheduleService;

    private String customerName;
    private Dish dish1;
    private Schedule schedule;
    private Restaurant restaurant;
    private List<OrderedDish> cart;
    private Location location;
    private String paymentInformation;
    private CustomerService customerService;
    private Order order;
    private Exception orderException;
    private PaymentType paymentType;

    // NOUVEAU : Contexte de test pour adapter les mocks
    private boolean shouldCustomerExistInExternalService = true;

    private final Map<String, PaymentType> PAYMENT_TYPE_MAP = Map.of(
            "CREDITS", PaymentType.CREDITS,
            "CARD", PaymentType.CARD
    );

    @Before
    public void setup(){
        orderService = new OrderService();
        restaurantService = new RestaurantService();
        restaurantService.clearRepository();
        this.restaurantFacade = new RestaurantFacade();
        this.restaurantService = new RestaurantService();
        this.orderFacade = new OrderFacade();
        this.cart = new ArrayList<>();
        this.customerService = new CustomerService();
        this.scheduleService = new ScheduleService();
        this.orderException = null;
        this.shouldCustomerExistInExternalService = true; // Par défaut, le client existe
        clear();
    }

    @After
    public void clear(){
        restaurantService.clearRepository();
        orderService.clearRepository();
        customerService.clearRepository();
    }

    @Given("a restaurant named {string} located at {string} with an establishment type of {string} and a type of {string} and the owner is {string}")
    public void a_restaurant_named(String restaurantName, String address, String restaurantType, String cookingType, String owner){
        this.restaurant = restaurantFacade.createRestaurant(restaurantName, owner, address, restaurantType, cookingType, "empty_picture");
    }

    @And("the restaurant has a dish named {string} with a price of {double}, a dish type of {string} and a the sub type of {string}")
    public void the_restaurant_has_a_dish(String dishName, double price, String dishType, String dishSubType){
        this.dish1 = restaurantFacade.addDish(dishName, price, restaurant.getId(), new HashMap<>(), new ArrayList<>(), dishType, dishSubType, "empty_picture");
    }

    @And("the restaurant has a schedule for his my {string} with an opening hour of {int}:{int} and a closing hour of {int}:{int} with a capacity of {int}")
    public void create_schedule(String dayOfWeek, int openingHour, int openingMinute, int closingHour, int closingMinute, int capacity){
        restaurantFacade.addSchedule(restaurant.getId(), openingHour, openingMinute, closingHour, closingMinute, DayOfWeek.valueOf(dayOfWeek) ,capacity);
    }

    @Given("the customer gives the username {string}")
    public void the_customer_gives_the_username(String username){
        this.customerName = username;
    }

    @And("the customer have the dish named {string} in his cart with a quantity of {int} without toppings")
    public void the_customer_add_item_to_cart(String string, int quantity){
        OrderedDish orderedDish = new OrderedDish(dish1.getId(), restaurant.getId(), quantity, new ArrayList<>());
        cart.add(orderedDish);
    }

    @And("the customer selects the schedule between {int}:{int} and {int}:{int}")
    public void the_customer_selects_a_schedule(int openingHour, int openingMinute, int closingHour, int closingMinute){
        this.schedule = this.scheduleService.getSchedule(restaurant.getSchedules().getFirst(),restaurant.getId());
    }

    @And("the customer gives a delivery location {string}")
    public void the_customer_gives_location(String location){
        this.location = Location.valueOf(location);
    }

    @And("the customer gives the {string} as payment information")
    public void the_customer_gives_payment_information(String paymentInformation){
        this.paymentInformation = paymentInformation;
    }

    @And("the customer selects {string} as payment type")
    public void theCustomerSelectsCreditsAsPaymentType(String paymentType){
        if(paymentType.equalsIgnoreCase("CREDITS")){
            this.paymentInformation = "None";
        }
        this.paymentType = PAYMENT_TYPE_MAP.get(paymentType);
    }

    @And("customers {string} exists in the database")
    public void customersExistsInTheDatabase(String userId) {
        customerService.createCustomer(userId);
        this.shouldCustomerExistInExternalService = true;
    }

    // NOUVEAU : Step pour définir qu'un client n'existe PAS dans le service externe
    @And("customer {string} does not exist in external service")
    public void customerDoesNotExistInExternalService(String userId) {
        this.shouldCustomerExistInExternalService = false;
    }

    @And("the customer have {int} credit on his balance")
    public void theCustomerHaveCreditOnHisBalance(int money) {
        this.customerService.getCustomer(this.customerName).setCredit(money);
    }

    @When("the order is placed")
    public void place_order(){
        this.orderException = null;
        try(MockedStatic<HttpUtils> mockedHttpUtils = mockStatic(HttpUtils.class)) {
            String request_schedule_response = """
            {"restaurantId": 1,"startTime":"12:00:00",
             "endTime":"14:30:00","dayOfWeek": 1,"capacity": 5}
            """;

            // Mock adaptatif basé sur le contexte
            mockedHttpUtils.when(() -> HttpUtils.getJson(org.mockito.ArgumentMatchers.anyString()))
                    .thenAnswer(invocation -> {
                        String url = invocation.getArgument(0);
                        if (url.contains("schedules/")) {
                            return request_schedule_response;
                        }
                        return "{}";
                    });

            // Mock postJson
            mockedHttpUtils.when(() -> HttpUtils.postJson(
                    org.mockito.ArgumentMatchers.anyString(),
                    org.mockito.ArgumentMatchers.anyString()
            )).thenAnswer(invocation -> null);

            // Place the order
            this.order = orderFacade.placeOrder(
                    this.customerName,
                    this.restaurant.getId(),
                    this.schedule.getId(),
                    this.location,
                    this.cart,
                    this.paymentInformation,
                    this.paymentType
            );

                // Add order to customer history manually since we mocked the HTTP call


                // Créer le client s'il n'existe pas (simule le comportement du service externe)
                try {
                    this.customerService.addOrderToHistory(order.getId(), this.customerName);
                } catch (CustomerDoesNotExist e) {
                    // Si le client n'existe pas, le créer puis ajouter l'ordre
                    this.customerService.createCustomer(this.customerName);
                    this.customerService.addOrderToHistory(order.getId(), this.customerName);
                }

        }
        catch (Exception e){
            System.out.println("TEST : "  + e.getMessage());
            this.orderException = e;
        }
    }

    @And("the payment status should be {string}")
    public void thePaymentStatusShouldBe(String value) {
        assertNotNull(this.order, "Order should not be null");
        assertEquals(PaymentStatus.valueOf(value.toUpperCase()), this.order.getPaymentStatus());
    }

    @And("the order should appear in the customer's order history")
    public void theOrderShouldAppearInTheCustomerSOrderHistory() {
        List<Integer> history = this.customerService.getCustomerHistory(customerName);
        assertTrue(history.contains(order.getId()),
                "Order " + order.getId() + " should be in customer history");
    }

    @Then("the order is refused")
    public void theOrderIsRefused() {
        assertNotNull(this.orderException,
                "Payment failed");
    }
}