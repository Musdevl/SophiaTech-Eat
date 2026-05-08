package fr.unice.polytech.cucumber_test.steps.restaurant;

import exception.restaurant.InvalidScheduleCapacity;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.facades.RestaurantFacade;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.services.RestaurantService;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ManageScheduleSteps {

    Restaurant restaurant;
    Schedule schedule;
    RestaurantFacade restaurantFacade;

    Exception lastException;

    @Given("a restaurant named {string} with address {string}, establishment type of {string} and a cooking type of {string} and the owner is {string} for managing schedule")
    public void createRestaurantBackground(String restaurantName, String address, String establishmentType, String cookingType, String owner) {

        this.restaurantFacade = new RestaurantFacade();
        RestaurantService rs = new RestaurantService();
        rs.clearRepository();
        this.restaurant = this.restaurantFacade.createRestaurant(restaurantName, owner, address, establishmentType, cookingType, "empty_picture");
        System.out.println("Created restaurant " + this.restaurant.getName() + " with id: " + this.restaurant.getId());

        this.lastException = null;
    }


    @When("I create my {string} schedule with an opening hour of {int}:{int} and a closing hour of {int}:{int} with a capacity of {int}")
    public void iCreateMyScheduleWithAnOpeningHourOfAndAClosingHourOfWithACapacityOf(String day, int startHour, int startMin, int endHour, int endMin, int capacity) {
        try {
            this.restaurantFacade.addSchedule(this.restaurant.getId(), startHour, startMin, endHour, endMin, DayOfWeek.valueOf(day), capacity);
            this.schedule = this.restaurantFacade.getSchedules(this.restaurant.getId()).getFirst();
        }
        catch (Exception e) {
            this.lastException = e;
        }
    }


    @Then("the schedule have now {int} time slots")
    public void theScheduleOfHaveNowTimeSlots(int nbSlot) {
        assertEquals(nbSlot, this.restaurantFacade.getSchedules(this.restaurant.getId()).toArray().length);
    }

    @Then("my restaurant schedule is empty")
    public void myRestaurantScheduleIsEmpty() {
        assertEquals(0, this.restaurantFacade.getSchedules(this.restaurant.getId()).toArray().length);
    }

    @And("an exception is raised")
    public void anExceptionIsRaised() {
        assertNotNull(lastException);
    }

    @When("I edit the capacity of the first time slot to {int}")
    public void iEditTheCapacityOfTheSlotGoingFromToAt(int newCapacity) {
        if(newCapacity < 0){
            assertThrows(InvalidScheduleCapacity.class, () -> this.restaurantFacade.editScheduleCapacity(this.restaurant.getId(), this.schedule.getId(), newCapacity));
        }
        else {
            this.restaurantFacade.editScheduleCapacity(this.restaurant.getId(), this.schedule.getId(), newCapacity);
        }
    }

    @Then("the capacity of my first time slot is {int}")
    public void theCapacityOfMyFirstTimeSlotIs(int newC) {
        assertEquals(newC, this.schedule.getCapacity());
    }

    @When("I remove the first schedule")
    public void iRemoveTheFirstSchedule() {
        this.restaurantFacade.removeSchedule( this.schedule.getId(), this.restaurant.getId());
    }
}
