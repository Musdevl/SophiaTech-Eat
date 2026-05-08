package fr.unice.polytech.cucumber_test.steps.customer;

import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.facades.RestaurantFacade;

import java.util.*;


public final class RestaurantMock {

    public RestaurantMock() {}

    public List<Restaurant> populate() {
        List<Restaurant> created = new ArrayList<>();
        RestaurantFacade facade = new RestaurantFacade();

        // ---------- 1) Luigi's (Italian, RESTAURANT) - disponible à 19:00 ----------
        Restaurant luigis = facade.createRestaurant("Luigi's", "Dorian","1 rue Italie", "RESTAURANT", "ITALIAN", "empty_picture");
        created.add(luigis);
        // Dishes: some vegetarian, some in price range 10-25
        facade.addDish("Spaghetti Carbonara", 12.0, luigis.getId(), new HashMap<>(),
                Arrays.asList("VEGAN"), "MAINCOURSE", "PASTA", "empty_picture");
        facade.addDish("Margherita Pizza", 15.0, luigis.getId(), new HashMap<>(),
                Arrays.asList("VEGETARIAN"), "MAINCOURSE", "PIZZA","empty_picture");
        facade.addDish("Tiramisu", 7.0, luigis.getId(), new HashMap<>(),
                Arrays.asList("VEGETARIAN"), "DESERT", "TIRAMISU","empty_picture");
        // Schedule: open daily 18:00 - 21:00 (available at 19:00)
        addDailySchedule(facade, luigis.getId(), 18, 0, 21, 0, 10);



        // ---------- 2) GreenBites (FASTFOOD) - NOT available at 19:00 (only lunchtime) ----------
        Restaurant green = facade.createRestaurant("GreenBites", "Dorian","5 rue Veggie", "RESTAURANT", "ITALIAN","empty_picture");
        created.add(green);
        facade.addDish("Vegan Burger", 18.0, green.getId(), new HashMap<>(),
                Arrays.asList("VEGAN", "VEGETARIAN"), "MAINCOURSE","BURGER","empty_picture");
        facade.addDish("Salad Bowl", 12.0, green.getId(), new HashMap<>(),
                Arrays.asList("VEGAN"), "MAINCOURSE", "SALAD","empty_picture");
        // Schedule: daily 11:00 - 14:00 (not available at 19:00)
        addDailySchedule(facade, green.getId(), 11, 0, 14, 0, 5);



        // ---------- 3) SushiTruck (FOODTRUCK) - available at 19:00 ----------
        Restaurant sushi = facade.createRestaurant("SushiTruck", "Dorian","10 rue Japon", "FOODTRUCK", "ITALIAN","empty_picture");
        created.add(sushi);
        facade.addDish("Sushi Roll", 20.0, sushi.getId(), new HashMap<>(),
                Arrays.asList("VEGAN"), "MAINCOURSE", "PASTA","empty_picture");
        facade.addDish("Veggie Sushi", 15.0, sushi.getId(), new HashMap<>(),
                Arrays.asList("VEGETARIAN"), "MAINCOURSE","SUSHI","empty_picture");
        // Schedule: daily 17:00 - 22:00 (available at 19:00)
        addDailySchedule(facade, sushi.getId(), 17, 0, 22, 0, 8);



        // ---------- 4) CheapEats (RESTAURANT) - cheap menu, not in 10-25 for some dishes ----------
        Restaurant cheap = facade.createRestaurant("CheapEats", "Dorian","2 rue Economie", "RESTAURANT", "ITALIAN","empty_picture");
        created.add(cheap);
        facade.addDish("Small Sandwich", 8.0, cheap.getId(), new HashMap<>(),
                Arrays.asList("VEGETARIAN"), "MAINCOURSE", "SANDWICH","empty_picture");
        facade.addDish("Fries", 4.0, cheap.getId(), new HashMap<>(),
                Arrays.asList("VEGETARIAN"), "STARTER","FRIES","empty_picture");
        // Schedule: daily 10:00 - 23:00 (available at 19:00)
        addDailySchedule(facade, cheap.getId(), 10, 0, 23, 0, 20);



        // ---------- 5) VeggieCafe (RESTAURANT) - vegetarian + prices in 15-30 ----------
        Restaurant veggie = facade.createRestaurant("VeggieCafe", "Dorian","7 rue Vert", "RESTAURANT", "ITALIAN","empty_picture");
        created.add(veggie);
        facade.addDish("Vegan Bowl", 20.0, veggie.getId(), new HashMap<>(),
                Arrays.asList("VEGAN", "VEGETARIAN"), "MAINCOURSE", "BOWL","empty_picture");
        facade.addDish("Green Curry", 16.0, veggie.getId(), new HashMap<>(),
                Arrays.asList("VEGETARIAN"), "MAINCOURSE", "BOWL","empty_picture");
        // Schedule: daily 18:30 - 21:30 (available at 19:00)
        addDailySchedule(facade, veggie.getId(), 18, 30, 21, 30, 10);

        return created;
    }

    private static void addDailySchedule(RestaurantFacade facade, int restaurantId,
                                         int startHour, int startMinute,
                                         int endHour, int endMinute,
                                         int capacity) {
        for (DayOfWeek d : DayOfWeek.values()) {
            // DayOfWeek.getValue() renvoie 1 (Monday) .. 7 (Sunday)
            facade.addSchedule(restaurantId, startHour, startMinute, endHour, endMinute, d, capacity);
        }
    }
}
