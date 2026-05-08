package fr.unice.polytech.entities.filter;

import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.EstablishmentType;

import java.util.ArrayList;
import java.util.List;

public class EstablishmentTypeFilter implements Filter{

    private final List<EstablishmentType> establishmentTypes;

    public EstablishmentTypeFilter() {
        this.establishmentTypes = new ArrayList<>();
    }

    public void setEstablishmentTypes(List<String> establishmentTypes) {
        this.reset();
        for(String s : establishmentTypes){
            this.establishmentTypes.add(EstablishmentType.valueOf(s));
        }
    }

    @Override
    public List<Restaurant> filter(List<Restaurant> restaurants) {

        if (this.establishmentTypes.isEmpty()) return restaurants;

        List<Restaurant> filteredRestaurants = new ArrayList<>();

        for (Restaurant restaurant : restaurants) {
            for (EstablishmentType e :  this.establishmentTypes) {
                if (e == restaurant.getEstablishmentType()) {
                    filteredRestaurants.add(restaurant);
                }
            }

        }

        return filteredRestaurants;
    }

    @Override
    public void reset() {
        this.establishmentTypes.clear();
    }
}
