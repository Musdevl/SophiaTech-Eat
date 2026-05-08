import { Filter } from "./filter.model";

export interface PriceRangeFilter extends Filter {
    minprice: number,
    maxprice: number,
}