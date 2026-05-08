import { Filter } from "./filter.model";

export interface EstablishmentTypeFilter extends Filter{
    establishmentTypes:string[];
}