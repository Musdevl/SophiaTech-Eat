package fr.unice.polytech.utils.factory;

import fr.unice.polytech.entities.dish.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DishFactory {

    public Dish create(String name, double price, int restaurantId, HashMap<String, Integer> toppings, List<String> diet, String dishType, String subDishType, String picture) {
        if (price < 0) throw new IllegalArgumentException("Price must be positive");

        return new Dish(
                name,
                price,
                restaurantId,
                createToppings(toppings),
                createDietInformation(diet),
                createDishType(dishType),
                createSubDishType(subDishType),
                picture
        );
    }

    public List<Topping> createToppings(HashMap<String, Integer> toppings){
        List<Topping> toppingList = new ArrayList<>();
        for(String name : toppings.keySet()){
            toppingList.add(new Topping(name, toppings.get(name)));
        }
        return toppingList;
    }

    public List<DietInformation> createDietInformation(List<String> diet) {
        List<DietInformation> dietList = new ArrayList<>();
        for (String s : diet) {
            try {
                dietList.add(DietInformation.valueOf(s.toUpperCase()));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid diet information: " + s);
            }
        }
        return dietList;
    }

    public DishSubType createSubDishType(String subDishType) {
        try {
            return DishSubType.valueOf(subDishType.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid cooking type: " + subDishType);
        }
    }

    public DishType createDishType(String dishType) {
        try {
            return DishType.valueOf(dishType.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid cooking type: " + dishType);
        }
    }
}
