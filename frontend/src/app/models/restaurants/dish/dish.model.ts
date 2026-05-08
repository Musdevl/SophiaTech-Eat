import { Topping } from "./topping.model";

export interface Dish{
    diet: string;
    id:number,
    name:string,
    price:number,
    restaurantId:number,
    toppings:Topping[],
    dishType:string,
    dishSubType:string,
    picture:string,
}