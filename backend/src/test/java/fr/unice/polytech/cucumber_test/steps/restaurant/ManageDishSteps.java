package fr.unice.polytech.cucumber_test.steps.restaurant;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.facades.RestaurantFacade;
import fr.unice.polytech.services.RestaurantService;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.*;

public class ManageDishSteps {

    private Dish dish;

    private Exception lastException;
    private Restaurant restaurant;

    private final RestaurantFacade restaurantFacade = new RestaurantFacade();


    @Given("a restaurant named {string} with address {string}, establishment type of {string}, and a cooking type of {string} and the owner is {string}")
    public void iAmLoggedInAsTheOwnerOfTheRestaurant(String restaurantName, String address, String establishmentType, String cookingType, String owner) {
        RestaurantService rs = new RestaurantService();
        rs.clearRepository();
        this.restaurant = this.restaurantFacade.createRestaurant(restaurantName, owner, address, establishmentType, cookingType, "empty_picture");
        this.lastException = null;
        dish = null;
    }

    // --- Add Dish ---

    @When("I add a dish named {string} with a price of {double} € and a type of {string} and a sub type of {string}")
    public void iAddADishNamedPricedCategorised(String dishName, double price, String dishType, String dishSubType) {
        this.lastException = null;
        this.dish = this.restaurantFacade.addDish(dishName, price, this.restaurant.getId(), new HashMap<>(), new ArrayList<>(), dishType, dishSubType, "empty_picture");
    }

    @Then("the dish is added to the menu")
    public void theDishIsAddedToTheMenuOfTheRestaurant() {
        assertEquals(1, this.restaurant.getDishes().size());
    }


    @When("I try to add a dish named {string} with a negative price of {int} €")
    public void iTryToAddADishNamedWithANegativePrice(String dishName, double price) {
        try {
            this.dish = this.restaurantFacade.addDish(dishName, price, this.restaurant.getId(), new HashMap<>(), new ArrayList<>(), "MAINCOURSE", "SALAD","empty_picture");
        } catch (IllegalArgumentException e) {
            this.lastException = e;
        }
    }

    @And("the dish is not added to the menu")
    public void theDishIsNotAddedToTheMenu() {
        assertEquals(0, this.restaurant.getDishes().size());
    }

    // --- Edit Dish ---


    @And("my menu contains a dish named {string} priced at {double} €")
    public void myMenuContainsADish(String dishName, double price) {
        this.dish = this.restaurantFacade.addDish(dishName, price, this.restaurant.getId(), new HashMap<>(), new ArrayList<>(), "MAINCOURSE","SALAD","empty_picture");
        this.lastException = null;
    }

    @When("I update the name to {string}")
    public void updateTheNameTo(String newName) {
        try {
            this.restaurantFacade.editDish(this.restaurant.getId(), dish.getId(), newName, dish.getPrice(), new HashMap<>(), new ArrayList<>(), "MAINCOURSE", "SALAD");
        } catch (Exception e) {
            this.lastException = e;
        }
    }

    @And("I change the price to {int} €")
    public void changeThePriceTo(int newPrice) {
        try {
            this.restaurantFacade.editDish(this.restaurant.getId(), dish.getId(), dish.getName(), newPrice, new HashMap<>(), new ArrayList<>(), "MAINCOURSE","SALAD");
        } catch (Exception e) {
            this.lastException = e;
        }
    }

    @Then("the dish name is {string} and price is {double} €")
    public void theDishIsUpdatedInTheMenu(String name, double price) {
        assertEquals(name, this.dish.getName(), "Le plat devrait exister");
        assertEquals(price, this.dish.getPrice(), "The dish price should be " + price);
    }


    @When("I change the price to a negative price of {double} €")
    public void iTryToChangeItsPriceTo€(double price){
        try {
            this.restaurantFacade.editDish(this.restaurant.getId(), dish.getId(), dish.getName(), price, new HashMap<>(), new ArrayList<>(),  "MAINCOURSE","SALAD");
        } catch (Exception e) {
            this.lastException = e;
        }
    }

    @Then("the system shows an error message")
    public void theSystemShowsAnErrorMessage() {
        assertNotNull(this.lastException, "Expected an error but none was thrown");
    }

    // --- Remove Dish ---

    @When("I remove the dish")
    public void iRemoveTheDish() {
        this.restaurantFacade.removeDish(restaurant.getId(), dish.getId());
    }

    @Then("the dish is no longer present in the menu")
    public void theDishIsNoLongerPresentInTheMenu() {
        assertFalse(this.restaurant.getDishes().contains(dish.getId()));
    }

}
