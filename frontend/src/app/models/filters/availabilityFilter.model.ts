import { Filter } from "./filter.model";
import { Time } from "./time.model";

export interface AvailabilityFilter extends Filter {
    time: Time
}