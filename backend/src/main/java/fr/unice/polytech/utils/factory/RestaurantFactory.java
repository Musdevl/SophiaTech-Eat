package fr.unice.polytech.utils.factory;

import fr.unice.polytech.entities.restaurant.CookingType;
import fr.unice.polytech.entities.restaurant.EstablishmentType;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.utils.logger.Logger;

public class RestaurantFactory {

    public Restaurant create(String restaurantName, String restaurateur, String address, String establishmentType, String cookingType, String picture){
        Logger.log("Creating restaurant " + restaurantName);
        Logger.moreInfo("Params :\n\t- restaurantName = " + restaurantName + "\n\t- restaurateur = " + restaurateur + "\n\t- address = " + address + "\n\t- establishmentType = " + establishmentType + "\n\t- cookingType = " + cookingType + "\n\t- picture = " + picture);        return new Restaurant(restaurantName, restaurateur, address, createEstablishmentType(establishmentType), createCookingType(cookingType), picture);
    }

    private EstablishmentType createEstablishmentType(String establishmentType){
        try {
            return EstablishmentType.valueOf(establishmentType);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("RestaurantService - Establishment type information not in available diet list : " + establishmentType);
        }
    }

    private CookingType createCookingType(String cookingType){
        try {
            return CookingType.valueOf(cookingType);
        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException("RestaurantService - Cooking type not in available diet list : " + cookingType);
        }
    }
}
