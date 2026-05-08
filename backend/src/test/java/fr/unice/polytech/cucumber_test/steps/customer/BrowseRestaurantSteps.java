package fr.unice.polytech.cucumber_test.steps.customer;

import fr.unice.polytech.entities.filter.*;
import fr.unice.polytech.entities.restaurant.CookingType;
import fr.unice.polytech.repositories.CustomerRepository;
import fr.unice.polytech.entities.dish.DietInformation;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.restaurant.EstablishmentType;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.facades.RestaurantFacade;
import fr.unice.polytech.repositories.OrderRepository;
import fr.unice.polytech.repositories.RestaurantRepository;
import fr.unice.polytech.services.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BrowseRestaurantSteps {

    private RestaurantService restaurantService;
    private OrderService orderService;
    private CustomerService customerService;

    private List<Restaurant> filteredRestaurants = new ArrayList<>();
    private final ScheduleService scheduleService = new ScheduleService();
    private RestaurantFacade restaurantFacade;
    private final DishService dishService = new DishService();
    List<Filter> filters = new ArrayList<>();

    @Before
    public void setup() {
        customerService = new CustomerService();
        restaurantService = new RestaurantService();
        orderService = new OrderService();

        this.restaurantFacade = new RestaurantFacade();
        RestaurantMock restaurantMock = new RestaurantMock();
        clear();
        restaurantMock.populate();
    }

    @After
    public void clear(){
        restaurantService.clearRepository();
        orderService.clearRepository();
        customerService.clearRepository();
    }

    @Given("a empty filter selection")
    public void aEmptyFilterSelection() {
        this.filters = new ArrayList<>();
        this.filteredRestaurants = new ArrayList<>();
    }

    @Given("the customer wants to order for {int}:{int}")
    public void theCustomerWantsToOrderFor(int hour, int min) {
        AvailabilityFilter availabilityFilter = new AvailabilityFilter();
        availabilityFilter.setTime(hour, min);
        this.filters.add(availabilityFilter);
        //this.filtersJSon = "{ \"AvailabilityFilter\": { \"minhour\": "+hour+", \"maxhour\": " + min + " } }";
        }


    @Given("the customer wants {string} options")
    public void theCustomerWantsOptions(String dietInfo) {
        SpecificDishFilter specificDishFilter = new SpecificDishFilter();
        specificDishFilter.setDietInfo(DietInformation.valueOf(dietInfo.toUpperCase()));
        this.filters.add(specificDishFilter);
        //this.filtersJSon = "{ \"SpecificDishFilter\": { \"name\": \"VEGETARIAN\" } }";
    }

    @Given("the customer sets the price range between {int} € and {int} €")
    public void theCustomerSetsThePriceRangeBetween€And€(int min, int max) {
        PriceRangeFilter priceRangeFilter = new PriceRangeFilter();
        priceRangeFilter.setMin(min);
        priceRangeFilter.setMax(max);
        this.filters.add(priceRangeFilter);
        //this.filtersJSon = "{ \"PriceFilter\": { \"minprice\": "+min+", \"maxprice\": "+max+" } }";
    }


    @Given("the customer selects {string} cuisine")
    public void theCustomerSelectsCuisine(String cookingType) {
        CookingTypeFilter cookingTypeFilter = new CookingTypeFilter();
        List<String> cookingTypes = new ArrayList<>();

        cookingTypes.add(cookingType);
        cookingTypeFilter.setCookingTypes(cookingTypes);
        this.filters.add(cookingTypeFilter);
        //this.filtersJSon = "{ \"CookingTypeFilter\": [\""+cookingType+"\"] }";
    }

    @Given("the customer selects the establishment types {string} and {string}")
    public void theCustomerSelectsTheEstablishmentTypesAnd(String type1, String type2) {
        EstablishmentTypeFilter establishmentTypeFilter = new EstablishmentTypeFilter();
        List<String> establishmentTypes = new ArrayList<>();
        establishmentTypes.add(type1);
        establishmentTypes.add(type2);
        establishmentTypeFilter.setEstablishmentTypes(establishmentTypes);
        this.filters.add(establishmentTypeFilter);
        //this.filtersJSon = "{ \"EstablishmentTypeFilter\": [\""+type1+"\", \""+type2+"\"] }";
    }

    @When("the customer apply the filter")
    public void theCustomerApplyTheFilter() {
        this.filteredRestaurants = this.restaurantFacade.getRestaurants(this.filters);
    }


    @Then("only restaurants able to prepare meals at {int}:{int} are shown")
    public void onlyRestaurantsAbleToPrepareMealsAtAreShown(int hour, int min) {

        boolean contains = false;

        for (Restaurant restaurant : this.filteredRestaurants) {
            for(int scheduleId : restaurant.getSchedules()){
                if(this.scheduleService.isTimeInSchedule(scheduleId, restaurant.getId(), LocalTime.of(hour, min))){
                    contains = true;
                    break;
                }
            }

            assertTrue(contains);
            contains = false;
        }
    }

    @Then("the customer get restaurants offering {string} dishes")
    public void theCustomerGetRestaurantsOfferingDishes(String dietInfo) {
        boolean contains = false;

        for (Restaurant restaurant : this.filteredRestaurants) {
            for(Integer dishId : restaurant.getDishes()){
                Dish dish = dishService.getDish(dishId);
                if (dish.getDiet().contains(DietInformation.valueOf(dietInfo.toUpperCase()))) {
                    contains = true;
                    break;
                }
            }

            assertTrue(contains);
            contains = false;
        }
    }

    @Then("the customer get restaurants that contains dish with prices within {int} € to {int} €")
    public void theCustomerGetRestaurantsThatContainsDishWithPricesWithin€To€(int min, int max) {
        boolean contains = false;

        for (Restaurant restaurant : this.filteredRestaurants) {
            for(int dishId : restaurant.getDishes()){
                Dish dish = dishService.getDish(dishId);
                if (dish.getPrice() >= min && dish.getPrice() <= max) {
                    contains = true;
                    break;
                }
            }

            assertTrue(contains);
            contains = false;
        }
    }

    @Then("the customer get restaurants with {string} cuisine")
    public void theCustomerGetRestaurantsWithCuisine(String cuisineType) {
        for (Restaurant restaurant : this.filteredRestaurants) {
            assertEquals(restaurant.getCookingType(), CookingType.valueOf(cuisineType.toUpperCase()));
        }
    }

    @Then("the customer get restaurant with type {string} and {string}")
    public void theCustomerGetRestaurantWithTypeAnd(String eType1, String eType2) {

        for (Restaurant restaurant : this.filteredRestaurants) {
            EstablishmentType type = restaurant.getEstablishmentType();

            assertTrue(
                    type == EstablishmentType.valueOf(eType1.toUpperCase()) ||
                            type == EstablishmentType.valueOf(eType2.toUpperCase())
            );
        }
    }

}
