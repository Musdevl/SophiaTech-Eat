import { Topping } from "../restaurants/dish/topping.model";

export interface OrderedDish {
    dishId: number,
    restaurantId: number,
    quantity: number,
    selectedToppings: Topping[],
}