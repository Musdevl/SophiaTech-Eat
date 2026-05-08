package fr.unice.polytech.api.DTO;

import java.util.HashMap;
import java.util.List;

public class DishDTO {

    public String name;
    public double price;
    public HashMap<String, Integer> toppings;
    public List<String> diet;
    public String dishType;
    public String dishSubType;
    public String picture;

    public DishDTO() {}

    public DishDTO(String name, double price, HashMap<String, Integer> toppings, List<String> diet, String dishType, String dishSubType, String picture) {
        this.name = name;
        this.price = price;
        this.toppings = toppings;
        this.diet = diet;
        this.dishType = dishType;
        this.dishSubType = dishSubType;
        this.picture = picture;
    }
}
