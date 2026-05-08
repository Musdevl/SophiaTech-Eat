package fr.unice.polytech.entities.dish;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Dish {
    private static int counter = 0;
    private int id;
    private String name;
    private double price;
    private List<Topping> toppings;
    private int restaurantId;
    private DishType dishType;
    private DishSubType dishSubType;
    private List<DietInformation> diet;         // Information comme végétarien, vegan ...
    private String picture;


    public Dish(String name, double price, int restaurantId, List<Topping> toppings, List<DietInformation> diet, DishType dishType, DishSubType dishSubType, String picture){
        this.id = counter++;
        this.name = name;
        setPrice(price);
        this.toppings = toppings;
        this.restaurantId = restaurantId;
        this.diet = diet;
        this.dishType = dishType;
        this.dishSubType = dishSubType;
        this.picture = picture;
    }

    public Dish(String name, double price, int restaurantId, DishType dishType,  DishSubType dishSubType, String picture){
        this.id = counter++;
        this.name = name;
        setPrice(price);
        this.toppings = new ArrayList<>();
        this.restaurantId = restaurantId;
        this.diet = new ArrayList<>();
        this.dishType = dishType;
        this.dishSubType = dishSubType;
        this.picture = picture;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public double getPrice() { return price; }

    public List<Topping> getToppings() { return toppings; }

    public int getRestaurantId() { return restaurantId; }

    public List<DietInformation> getDiet() { return diet; }

    public void setName(String name){ this.name = name; }

    public void setPrice(double price){
        if(price < 0) throw new IllegalArgumentException("Price must be greater than 0");
        this.price = price;
    }

    public void setToppings(List<Topping> toppings){ this.toppings = toppings; }

    public void setRestaurant(int restaurantId){ this.restaurantId = restaurantId; }

    public void setDiet(List<DietInformation> diet){ this.diet = diet; }

    public DishSubType getDishSubType() { return dishSubType; }

    public void setDishSubType(DishSubType dishSubType) { this.dishSubType = dishSubType; }

    public void setDishType(DishType dishType) { this.dishType = dishType; }

    public DishType getDishType() {
        return dishType;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public void update(String name, double price, List<Topping> toppings, List<DietInformation> diet, DishType dishType, DishSubType dishSubType) {
        if (!Objects.equals(this.name, name)) setName(name);
        if (this.price != price) setPrice(price);
        if (!Objects.equals(this.toppings, toppings)) setToppings(toppings);
        if (!Objects.equals(this.diet, diet)) setDiet(diet);
        if (!Objects.equals(this.dishType, dishType)) setDishType(dishType);
        if (!Objects.equals(this.dishSubType, dishSubType)) setDishSubType(dishSubType);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // même référence mémoire
        if (o == null || getClass() != o.getClass()) return false; // type différent

        Dish dish = (Dish) o;
        return Objects.equals(name, dish.name);
    }

}
