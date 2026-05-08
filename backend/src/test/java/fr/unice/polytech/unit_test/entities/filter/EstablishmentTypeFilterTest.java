package fr.unice.polytech.unit_test.entities.filter;

import fr.unice.polytech.entities.filter.EstablishmentTypeFilter;
import fr.unice.polytech.entities.restaurant.EstablishmentType;
import fr.unice.polytech.entities.restaurant.Restaurant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class EstablishmentTypeFilterTest {

    private List<Restaurant> restaurantsMock;
    private EstablishmentTypeFilter establishmentTypeFilter;

    @BeforeEach
    public void setUp() {
        restaurantsMock = new ArrayList<>();

        Restaurant restaurant1 = mock(Restaurant.class);
        Restaurant restaurant2 = mock(Restaurant.class);
        Restaurant restaurant3 = mock(Restaurant.class);
        Restaurant restaurant4 = mock(Restaurant.class);

        when(restaurant1.getEstablishmentType()).thenReturn(EstablishmentType.RESTAURANT);
        when(restaurant2.getEstablishmentType()).thenReturn(EstablishmentType.BAR);
        when(restaurant3.getEstablishmentType()).thenReturn(EstablishmentType.CAFE);
        when(restaurant4.getEstablishmentType()).thenReturn(EstablishmentType.FOODTRUCK);

        restaurantsMock.add(restaurant1);
        restaurantsMock.add(restaurant2);
        restaurantsMock.add(restaurant3);
        restaurantsMock.add(restaurant4);

        establishmentTypeFilter = new EstablishmentTypeFilter();
    }

    @Test
    public void testFilter() {
        // Filtre : RESTAURANT -> restaurant1
        establishmentTypeFilter.setEstablishmentTypes(List.of("RESTAURANT"));
        assertEquals(List.of(restaurantsMock.get(0)), establishmentTypeFilter.filter(restaurantsMock));

        // Filtre : BAR -> restaurant2
        establishmentTypeFilter.setEstablishmentTypes(List.of("BAR"));
        assertEquals(List.of(restaurantsMock.get(1)), establishmentTypeFilter.filter(restaurantsMock));

        // Filtre : CAFE + FOODTRUCK -> restaurant3
        establishmentTypeFilter.setEstablishmentTypes(List.of("CAFE", "FOODTRUCK"));
        assertEquals(List.of(restaurantsMock.get(2), restaurantsMock.get(3)), establishmentTypeFilter.filter(restaurantsMock));

        // Filtre vide -> tous
        establishmentTypeFilter.setEstablishmentTypes(List.of());
        assertEquals(restaurantsMock, establishmentTypeFilter.filter(restaurantsMock));
    }
}
