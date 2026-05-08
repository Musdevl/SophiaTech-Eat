import { OrderedDish } from "./orderedDish.model";

export interface Order{
    id:number,
    customerName:string,
    restaruantId:number,
    cart:OrderedDish[],
    scheduleId:number,
    location:string,
    paymentStatus:string,
    creationDate:number,
}