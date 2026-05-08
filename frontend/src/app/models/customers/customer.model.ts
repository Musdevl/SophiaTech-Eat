import { DishInCart } from "../restaurants/dish/dishInCart.model";

export interface Customer {
    customerName:string,
    credit:number,
    cart:DishInCart[],
}