import { OrderDTO } from "../models/orders/orderDTO.model";

export const EMPTY_ORDER_DTO: OrderDTO = {
    customerName: "None",
    restaurantId: -1,
    orderedDishes: [],
    scheduleId: -1,
    location: "",
    paymentType: "",
    paymentInfo: ""
}