package fr.unice.polytech.unit_test.entities.filter;

import fr.unice.polytech.entities.dish.DishSubType;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.filter.CookingTypeFilter;
import fr.unice.polytech.entities.restaurant.CookingType;
import fr.unice.polytech.entities.restaurant.Restaurant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class CookingTypeFilterTest {

    private List<Restaurant> restaurantsMock;
    private CookingTypeFilter cookingTypeFilter;

    @BeforeEach
    public void setUp() {
        restaurantsMock = new ArrayList<>();

        Restaurant restaurant1 = mock(Restaurant.class);
        Restaurant restaurant2 = mock(Restaurant.class);
        Restaurant restaurant3 = mock(Restaurant.class);

        when(restaurant1.getCookingType()).thenReturn(CookingType.ITALIAN);
        when(restaurant2.getCookingType()).thenReturn(CookingType.AMERICAN);
        when(restaurant3.getCookingType()).thenReturn(CookingType.MEXICAN);

        restaurantsMock.add(restaurant1);
        restaurantsMock.add(restaurant2);
        restaurantsMock.add(restaurant3);

        cookingTypeFilter = new CookingTypeFilter();
    }

    @Test
    public void testFilter() {
        // Filtre : ITALIAN -> restaurant1
        cookingTypeFilter.setCookingTypes(List.of("ITALIAN"));
        assertEquals(List.of(restaurantsMock.get(0)), cookingTypeFilter.filter(restaurantsMock));

        // Filtre : AMERICAN & MEXICAN -> restaurant2
        cookingTypeFilter.setCookingTypes(List.of("AMERICAN", "MEXICAN"));
        assertEquals(List.of(restaurantsMock.get(1), restaurantsMock.get(2)), cookingTypeFilter.filter(restaurantsMock));

        // Filtre : AMERICAN -> restaurant3
        cookingTypeFilter.setCookingTypes(List.of("MEXICAN"));
        assertEquals(List.of(restaurantsMock.get(2)), cookingTypeFilter.filter(restaurantsMock));

        // Filtre : ITALIAN + AMERICAN -> restaurant1 + restaurant2
        cookingTypeFilter.setCookingTypes(List.of("ITALIAN", "AMERICAN"));
        assertEquals(List.of(restaurantsMock.get(0), restaurantsMock.get(1)), cookingTypeFilter.filter(restaurantsMock));

        // Filtre vide -> tous
        cookingTypeFilter.setCookingTypes(List.of());
        assertEquals(restaurantsMock, cookingTypeFilter.filter(restaurantsMock));
    }
}
