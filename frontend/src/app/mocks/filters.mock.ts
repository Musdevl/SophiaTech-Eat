import { AvailabilityFilter } from "../models/filters/availabilityFilter.model";
import { CookingTypeFilter } from "../models/filters/cookingTypeFilter.model";
import { EstablishmentTypeFilter } from "../models/filters/establishmentTypeFilter.model";
import { PriceRangeFilter } from "../models/filters/priceRangeFilter.model";
import { SpecificDishFilter } from "../models/filters/specificDishFilter.model";

export const EMPTY_AVAILABILITY_FILTER: AvailabilityFilter = {
    time: { hours: 0, minutes: 0 },
    isActivated: false
}
export const EMPTY_COOKING_TYPE_FILTER: CookingTypeFilter = {
    cookingTypes: [],
    isActivated: false
}
export const EMPTY_ESTABLISHMENT_TYPE_FILTER: EstablishmentTypeFilter = {
    establishmentTypes: [],
    isActivated: false
}
export const EMPTY_PRICE_RANGE_FILTER: PriceRangeFilter = {
    minprice: 0,
    maxprice: 0,
    isActivated: false
}

export const EMPTY_SPECIFIC_DISH_FILTER: SpecificDishFilter = {
    specificDishesTypes: [],
    isActivated: false
}