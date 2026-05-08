import { Dish } from "./dish.model";
import { Topping } from "./topping.model";

export interface DishInCart {
    dish:Dish,
    quantity:number,
    selectedToppings:Topping[]
}