import { Restaurant } from "../models/restaurants/restaurant.model";

export const EMPTY_RESTAURANT: Restaurant = {
    id: -1,
    name: "Empty Restaurant",
    address: "Empty Address",
    dishes: [],
    schedules: [],
    establishmentType: "None",
    cookingType: "None",
    picture:"None"
}