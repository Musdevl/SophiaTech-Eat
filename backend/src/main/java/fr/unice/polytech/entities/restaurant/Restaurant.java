package fr.unice.polytech.entities.restaurant;

import exception.restaurant.ScheduleDoesNotExist;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Restaurant {

    private final int id;
    private final String name;
    private final String address;
    private final List<Integer> dishes;
    private final List<Integer> schedules;
    private final EstablishmentType establishmentType;
    private final CookingType cookingType;
    private final String owner;
    private final String picture;

    private static int counter = 0;

    public Restaurant(String name, String owner, String address, EstablishmentType establishmentType, CookingType cookingType, String picture) {
        this.id = counter++;
        this.name = name;
        this.owner = owner;
        this.address = address;
        this.establishmentType = establishmentType;
        this.cookingType = cookingType;
        this.dishes = new ArrayList<>();
        this.schedules = new ArrayList<>();
        this.picture = picture;
    }

    public int getId(){
        return this.id;
    }

    public String getOwner() { return this.owner; }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public EstablishmentType getEstablishmentType() {
        return establishmentType;
    }

    public CookingType getCookingType() {
        return this.cookingType;
    }

    public List<Integer> getDishes() {
        return (dishes);
    }

    public void addDish(int dishId){
        dishes.add(dishId);
    }

    public void removeDish(int dishId) {
        boolean removed = dishes.removeIf(dish -> dish == dishId);
        if (!removed) {
            throw new NoSuchElementException("Aucun plat avec l'identifiant " + dishId + " n'a été trouvé.");
        }
    }

    public String getPicture() {
        return picture;
    }

    public void addSchedule(int scheduleId){
        this.schedules.add(scheduleId);
    }

    public void removeSchedule(int scheduleId){
        boolean removed = schedules.removeIf(id -> id == scheduleId);
        if (!removed) {
            throw new ScheduleDoesNotExist();
        }
    }

    public List<Integer> getSchedules(){
        return this.schedules;
    }
}