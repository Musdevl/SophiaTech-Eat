import { OrderedDish } from "./orderedDish.model";

export interface OrderDTO {
    customerName: string,
    restaurantId: number,
    orderedDishes: OrderedDish[],
    scheduleId: number,
    location: string,
    paymentType:string,
    paymentInfo:string
}