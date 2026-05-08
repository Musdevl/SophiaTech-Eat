import { Filter } from "./filter.model"

export interface CookingTypeFilter extends Filter{
    cookingTypes:string[]
}