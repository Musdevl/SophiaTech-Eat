package fr.unice.polytech.repositories;

import fr.unice.polytech.entities.restaurant.Restaurant;

import java.util.*;

public class RestaurantRepository extends AbstractRepository<Integer, Restaurant> {

    public Optional<Restaurant> getById(int restaurantId) {
        return Optional.ofNullable(repository.get(restaurantId));
    }

    public void update(Restaurant r){
        repository.put(r.getId(), r);
        //A l'avenir, lorsqu'on ne travaillera plus en mémoire, mais en base de donnée,
        // il va falloir que le repository s'occupe également d'écrire, et pas que de lire.
    }

    public void add(Restaurant r){
        repository.put(r.getId(), r);
    }

    public List<Restaurant> getRestaurants() {
        return new ArrayList<>(repository.values());
    }
}
