import { Filter } from "./filter.model";

export interface SpecificDishFilter extends Filter{
    specificDishesTypes:string[]
}