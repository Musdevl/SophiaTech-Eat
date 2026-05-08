import { Dish } from "./dish/dish.model";
import { Schedule } from "./schedule.model";

export interface Restaurant{
    id:number,
    name:string,
    address:string,
    dishes:number[],
    schedules:Schedule[],
    establishmentType:string,
    cookingType:string,
    picture:string
}