import { Injectable } from '@angular/core';
import { AvailabilityFilter } from '../../models/filters/availabilityFilter.model';
import { EMPTY_AVAILABILITY_FILTER, EMPTY_COOKING_TYPE_FILTER, EMPTY_ESTABLISHMENT_TYPE_FILTER, EMPTY_PRICE_RANGE_FILTER, EMPTY_SPECIFIC_DISH_FILTER } from '../../mocks/filters.mock';
import { CookingTypeFilter } from '../../models/filters/cookingTypeFilter.model';
import { EstablishmentTypeFilter } from '../../models/filters/establishmentTypeFilter.model';
import { PriceRangeFilter } from '../../models/filters/priceRangeFilter.model';
import { SpecificDishFilter } from '../../models/filters/specificDishFilter.model';
import { Filter } from '../../models/filters/filter.model';
import { RestaurantsService } from '../restaurants-service/restaurants-service';
import { CookingType } from '../../models/enums/cookingType.enum';
import { EstablishmentType } from '../../models/enums/establishmentType.enum';

@Injectable({
  providedIn: 'root',
})

export class SearchService {

  private availabilityFilter: AvailabilityFilter = EMPTY_AVAILABILITY_FILTER;
  private cookingTypeFilter: CookingTypeFilter = EMPTY_COOKING_TYPE_FILTER;
  private establishmentTypeFilter: EstablishmentTypeFilter = EMPTY_ESTABLISHMENT_TYPE_FILTER;
  private priceRangeFilter: PriceRangeFilter = EMPTY_PRICE_RANGE_FILTER;
  private specificDishFilter: SpecificDishFilter = EMPTY_SPECIFIC_DISH_FILTER;

  private filters: Filter[] = [];

  private filtersPayload: any = {};



  constructor(private restaurantsService: RestaurantsService) {
    this.filters.push(this.availabilityFilter);
    this.filters.push(this.cookingTypeFilter);
    this.filters.push(this.establishmentTypeFilter);
    this.filters.push(this.priceRangeFilter);
    this.filters.push(this.specificDishFilter);
  }

  public async search(userInput: string) {

    const restaurants = await this.restaurantsService.getRestaurants(this.filtersPayload);

    if (!restaurants || restaurants.length === 0) {
      console.warn("[Serach Service] -  No restaurants found");
      this.restaurantsService.setRestaurants([]);
      return;
    }

    console.log('[Search Service] - Restaurants trouvés:', restaurants);

    const filteredRestaurants = restaurants.filter(r =>
      r.name.toLowerCase().includes(userInput.toLowerCase())
    );

    this.restaurantsService.setRestaurants(filteredRestaurants);
  }


  // ---------------------------- Availability Filter ----------------------------
  public setAvailabilityFilter(filter: AvailabilityFilter): void {
    this.availabilityFilter = filter;
  }

  public resetAvailabilityFilter(): void {
    this.availabilityFilter = EMPTY_AVAILABILITY_FILTER;
  }

  public toogleAvailabilityFilter(): void {
    this.availabilityFilter.isActivated = !this.availabilityFilter.isActivated;
  }

  // ---------------------------- CookingType Filter ----------------------------

  public setCookingTypeFilter(filter: CookingTypeFilter): void {
    this.cookingTypeFilter = filter;
  }

  public removeCookingTypeFilter(cookingType: string): void {
    this.cookingTypeFilter.cookingTypes = this.cookingTypeFilter.cookingTypes.filter((element) => cookingType !== element)
  }

  public resetCookingTypeFilter(): void {
    this.cookingTypeFilter = EMPTY_COOKING_TYPE_FILTER;
  }

  public toogleCookingTypeFilter(): void {
    this.cookingTypeFilter.isActivated = !this.cookingTypeFilter.isActivated;
  }

  // ---------------------------- EstablishmentType Filter ----------------------------

  public setEstablishmentTypeFilter(filter: EstablishmentTypeFilter): void {
    this.establishmentTypeFilter = filter;
  }

  public removeEstablismentTypeFilter(establishmentType: string): void {
    this.establishmentTypeFilter.establishmentTypes = this.establishmentTypeFilter.establishmentTypes.filter((element) => element !== establishmentType)
  }

  public resetEstablishmentTypeFilter(): void {
    this.establishmentTypeFilter = EMPTY_ESTABLISHMENT_TYPE_FILTER
  }

  public toogleEstablishmentTypeFilter(): void {
    this.establishmentTypeFilter.isActivated = !this.establishmentTypeFilter.isActivated;
  }

  // ---------------------------- PriceRange Filter ----------------------------

  public setPriceRangeFilter(filter: PriceRangeFilter) {
    this.priceRangeFilter = filter
  }

  public resetPriceRangeFilter(): void {
    this.priceRangeFilter = EMPTY_PRICE_RANGE_FILTER;
  }

  public tooglePriceRangeTypeFilter(): void {
    this.priceRangeFilter.isActivated = !this.priceRangeFilter.isActivated;
  }

  // ---------------------------- SpecificDish Filter ----------------------------

  public setSpecificDishFilter(filter: SpecificDishFilter): void {
    this.specificDishFilter = filter;
  }

  public removeSpecificDishFilter(specificDishInfo: string): void {
    this.specificDishFilter.specificDishesTypes = this.specificDishFilter.specificDishesTypes.filter((element) => element !== specificDishInfo)
  }

  public resetSpecificDishFilter(): void {
    this.specificDishFilter = EMPTY_SPECIFIC_DISH_FILTER;
  }

  public toogleSpecificDishTypeFilter(): void {
    this.specificDishFilter.isActivated = !this.specificDishFilter.isActivated;
  }


  /**
  * Applique les filtres et ferme la popup
  * Construit le JSON au format attendu par le backend
  */
  applyFilters(): void {
    this.filtersPayload = {};

    // Filtre de disponibilité
    if (this.availabilityFilter.isActivated) {
      this.filtersPayload.AvailabilityFilter = {
        hour: this.availabilityFilter.time.hours,
        minute: this.availabilityFilter.time.minutes
      };
    }

    // Filtre de prix
    if (this.priceRangeFilter.isActivated) {
      this.filtersPayload.PriceFilter = {
        minprice: this.priceRangeFilter.minprice,
        maxprice: this.priceRangeFilter.maxprice
      };
    }

    // Filtre de type d'établissement
    if (this.establishmentTypeFilter.isActivated &&
      this.establishmentTypeFilter.establishmentTypes.length > 0) {
      this.filtersPayload.EstablishmentTypeFilter = this.mapToEstablishmentTypes(this.establishmentTypeFilter.establishmentTypes);
    }

    // Filtre de type de cuisine
    if (this.cookingTypeFilter.isActivated &&
      this.cookingTypeFilter.cookingTypes.length > 0) {
      this.filtersPayload.CookingTypeFilter = this.mapToCookingTypes(this.cookingTypeFilter.cookingTypes);

    }

    // Filtre de plats spécifiques
    if (this.specificDishFilter.isActivated &&
      this.specificDishFilter.specificDishesTypes.length > 0) {

      this.filtersPayload.SpecificDishFilter = {
        name: this.specificDishFilter.specificDishesTypes[0]
      };
    }
  }

  private mapToEstablishmentType(value: string): EstablishmentType | undefined {
    const mapping: Record<string, EstablishmentType> = {
      "restaurant": EstablishmentType.Restaurant,
      "bar": EstablishmentType.Bar,
      "cafe": EstablishmentType.Cafe,
      "food truck": EstablishmentType.Food_Truck
    };
    return mapping[value.toLowerCase()];
  }

  private mapToEstablishmentTypes(values: string[]): EstablishmentType[] {
    return values
      .map((val) => this.mapToEstablishmentType(val))
      .filter((v): v is EstablishmentType => v !== undefined);
  }

  private mapToCookingType(value: string): CookingType | undefined {
    const mapping: Record<string, CookingType> = {
      "italian": CookingType.Italian,
      "mexican": CookingType.Mexican,
      "american": CookingType.American,
      "french": CookingType.French
    };
    return mapping[value.toLowerCase()];
  }

  private mapToCookingTypes(values: string[]): CookingType[] {
    return values
      .map((val) => this.mapToCookingType(val))
      .filter((v): v is CookingType => v !== undefined);
  }



}
