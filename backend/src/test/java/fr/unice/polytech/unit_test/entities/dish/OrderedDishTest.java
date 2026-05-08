package fr.unice.polytech.unit_test.entities.dish;

import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.Topping;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class OrderedDishTest {

    @Test
    void testGetPriceWithoutToppings() {
        Dish dish = mock(Dish.class);
        when(dish.getPrice()).thenReturn(10.0);
//        OrderedDish orderedDish = new OrderedDish(dish, 2, List.of());
//        assertEquals(20, orderedDish.getPrice());
    }

    @Test
    void testGetPriceWithToppings() {
        Dish dish = mock(Dish.class);
        when(dish.getPrice()).thenReturn(10.0);
        Topping topping1 = mock(Topping.class);
        Topping topping2 = mock(Topping.class);
        when(topping1.getPrice()).thenReturn(2.0);
//        when(topping2.getPrice()).thenReturn(3.0);
//        OrderedDish orderedDish = new OrderedDish(dish, 1, List.of(topping1, topping2));
//        assertEquals(15, orderedDish.getPrice());
    }

    @Test
    void testGetQuantity() {
        Dish dish = mock(Dish.class);
//        OrderedDish orderedDish = new OrderedDish(dish, 3, List.of());
//        assertEquals(3, orderedDish.getQuantity());
    }

    @Test
    void testGetDish() {
        Dish dish = mock(Dish.class);
//        OrderedDish orderedDish = new OrderedDish(dish, 1, List.of());
//        assertSame(dish, orderedDish.getDish());
    }

    @Test
    void testGetSelectedToppings() {
        Topping topping = mock(Topping.class);
//        OrderedDish orderedDish = new OrderedDish(mock(Dish.class), 1, List.of(topping));
//        assertEquals(1, orderedDish.getSelectedToppings().size());
//        assertTrue(orderedDish.getSelectedToppings().contains(topping));
    }
}
