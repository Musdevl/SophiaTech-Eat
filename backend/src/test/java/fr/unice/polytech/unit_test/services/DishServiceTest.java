package fr.unice.polytech.unit_test.services;

import exception.restaurant.DishDoesNotExist;
import fr.unice.polytech.api.Env;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.api.Serializer.DishSerializer;
import fr.unice.polytech.api.Serializer.OrderSerializer;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.entities.order.PaymentType;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.facades.OrderFacade;
import fr.unice.polytech.repositories.DishRepository;
import fr.unice.polytech.services.DishService;
import fr.unice.polytech.services.RestaurantService;
import fr.unice.polytech.services.ScheduleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.time.LocalTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DishServiceTest {

    private DishService dishService;
    private Restaurant restaurant;
    private Dish dish;

    @BeforeEach
    void setUp() {
        RestaurantService restaurantService = new RestaurantService();
        ScheduleService scheduleService = new ScheduleService();
        dishService = new DishService();


        restaurantService.clearRepository();
        restaurant = restaurantService.createRestaurant("RestoTest", "Dorian","Nice", "RESTAURANT", "ITALIAN", "empty_picture");
        scheduleService.addSchedule(restaurant.getId(), 10,0,10,30, DayOfWeek.FRIDAY,5);

        dish = dishService.createDish("Pizza", 12.5, restaurant.getId(), new HashMap<>(), new ArrayList<>(), "MAINCOURSE", "PIZZA", "empty_picture");

    }

    @Test
    void createDishTest() {
        HashMap<String, Integer> toppings = new HashMap<>();
        toppings.put("Cheese", 1);
        List<String> diet = List.of("Vegetarian");

        Dish created = dishService.createDish("Salad", 8.0, restaurant.getId(), toppings, diet, "STARTER", "SALAD","empty_picture");

        assertNotNull(created);
        assertTrue(dishService.getDishes(restaurant.getId()).contains(created));
    }

    @Test
    void getDishTest() {
        Dish found = dishService.getDish(dish.getId());
        assertEquals(dish, found);
    }

    @Test
    void getDishesTest() {
        List<Dish> dishes = dishService.getDishes(restaurant.getId());
        assertEquals(1, dishes.size());
        assertEquals(dish, dishes.getFirst());
    }

    @Test
    void removeDishTest() {

        dishService.removeDish(dish.getId());
        assertThrows(DishDoesNotExist.class, () -> dishService.getDish(dish.getId()));
    }

    @Test
    void editDishTest() {
        HashMap<String, Integer> toppings = new HashMap<>();
        toppings.put("Olives", 2);
        List<String> diet = List.of("Vegan");

        dishService.editDish(restaurant.getId(), dish.getId(), "Updated Pizza", 15.0, toppings, diet, "MAINCOURSE", "PIZZA");

        Dish updated = dishService.getDish(dish.getId());
        assertEquals("Updated Pizza", updated.getName());
        assertEquals(15.0, updated.getPrice());
    }

    @Test
    void editDishInOngoingOrderTest() {
        try (MockedStatic<HttpUtils> mockedHttpUtils = mockStatic(HttpUtils.class)) {
            int scheduleId = restaurant.getSchedules().getFirst();
            String customerName = "Dorian Villard";

            // On configure les mocks pour simuler le cas où le plat n'est pas dans une commande
            setupHttpMocks(mockedHttpUtils, false);

            // Édition du plat AVANT commande
            editDishSuccessfully();

            placeOrderWithDish(scheduleId, customerName);

            // On Reconfigure les mocks pour simuler où le plat est dans une commande
            setupHttpMocks(mockedHttpUtils, true);

            // Édition du plat PENDANT commande
            assertEditDishFailsWhenInOngoingOrder();
        }
    }

// ==================== Méthodes auxiliaires ====================

    private void setupHttpMocks(MockedStatic<HttpUtils> mockedHttpUtils, boolean dishIsInOngoingOrder) {
        String scheduleResponse = createScheduleResponse();

        mockedHttpUtils.when(() -> HttpUtils.getJson(anyString()))
                .thenAnswer(invocation -> {
                    String url = invocation.getArgument(0);
                    return handleGetJsonRequest(url, scheduleResponse, dishIsInOngoingOrder);
                });

        mockedHttpUtils.when(() -> HttpUtils.putJson(anyString(), anyString()))
                .thenAnswer(inv -> null);

        mockedHttpUtils.when(() -> HttpUtils.postJson(anyString(), anyString()))
                .thenAnswer(inv -> null);
    }

    private String handleGetJsonRequest(String url, String scheduleResponse, boolean dishIsInOngoingOrder) {
        if (url.contains("/schedules/")) {
            return scheduleResponse;
        }

        if (url.contains("on-going-orders/dishes")) {
            List<Integer> ongoingDishes = dishIsInOngoingOrder
                    ? List.of(dish.getId())
                    : new ArrayList<>();
            return DishSerializer.dishIdsToJson(ongoingDishes);
        }

        if (url.contains("check-customer-account")) {
            return null;
        }

        return null;
    }

    private String createScheduleResponse() {
        return """
{"restaurantId": 1,"startTime":"12:00:00",
         "endTime":"14:30:00","dayOfWeek": 1,"capacity": 50}
    """;
    }

    private void editDishSuccessfully() {
        dishService.editDish(
                restaurant.getId(),
                dish.getId(),
                "Rôti façon Villard",
                19.99,
                new HashMap<>(),
                new ArrayList<>(),
                "NONE",
                "NONE"
        );

        Dish updated = dishService.getDish(dish.getId());
        assertEquals("Rôti façon Villard", updated.getName());
        assertEquals(19.99, updated.getPrice());
    }

    private void placeOrderWithDish(int scheduleId, String customerName) {
        OrderedDish orderedDish = new OrderedDish(
                dish.getId(),
                restaurant.getId(),
                2,
                new ArrayList<>()
        );

        OrderFacade orderFacade = new OrderFacade();
        orderFacade.placeOrder(
                customerName,
                restaurant.getId(),
                scheduleId,
                Location.E109,
                List.of(orderedDish),
                "Visa-1212",
                PaymentType.CARD
        );
    }

    private void assertEditDishFailsWhenInOngoingOrder() {
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                dishService.editDish(
                        restaurant.getId(),
                        dish.getId(),
                        "Rôti façon Villard",
                        99.0, // l'inflation.....
                        new HashMap<>(),
                        new ArrayList<>(),
                        "NONE",
                        "NONE"
                )
        );

        assertTrue(exception.getMessage().contains("RestaurantService - Dish is in an ongoing order"));
    }
}
