import { Component, EventEmitter, Input, Output } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { SearchService } from '../../services/search-service/search-service';
import { AvailabilityFilter } from '../../models/filters/availabilityFilter.model';
import { CookingTypeFilter } from '../../models/filters/cookingTypeFilter.model';
import { EstablishmentTypeFilter } from '../../models/filters/establishmentTypeFilter.model';
import { PriceRangeFilter } from '../../models/filters/priceRangeFilter.model';
import { SpecificDishFilter } from '../../models/filters/specificDishFilter.model';
import { CookingType } from '../../models/enums/cookingType.enum';
import { EstablishmentType } from '../../models/enums/establishmentType.enum';
import { SpecificDishInfo } from '../../models/enums/specificDishInfo.enum';

@Component({
  selector: 'app-filter-pop-up',
  imports: [NgIf, NgFor, FormsModule],
  templateUrl: './filter-pop-up.html',
  styleUrl: './filter-pop-up.scss',
})
export class FilterPopUp {
  // ============================================
  // PROPRIÉTÉS D'ENTRÉE/SORTIE
  // ============================================
  @Input() showFiltersPopup: boolean = false;
  @Output() closeFilterPopUp = new EventEmitter<void>();

  // ============================================
  // FILTRES (copies locales pour modifications)
  // ============================================
  availabilityFilter: AvailabilityFilter = {
    isActivated: false,
    time: { hours: 0, minutes: 0 }
  };

  priceRangeFilter: PriceRangeFilter = {
    isActivated: false,
    minprice: 0,
    maxprice: 100
  };

  establishmentTypeFilter: EstablishmentTypeFilter = {
    isActivated: false,
    establishmentTypes: []
  };

  cookingTypeFilter: CookingTypeFilter = {
    isActivated: false,
    cookingTypes: []
  };

  specificDishFilter: SpecificDishFilter = {
    isActivated: false,
    specificDishesTypes: []
  };

  // ============================================
  // LISTES DES OPTIONS DISPONIBLES (depuis les énumérations)
  // ============================================

  /**
   * Liste des types d'établissement disponibles
   */
  availableEstablishmentTypes: { key: string; label: string }[] = [
    { key: EstablishmentType.Restaurant, label: 'Restaurant' },
    { key: EstablishmentType.Bar, label: 'Bar' },
    { key: EstablishmentType.Cafe, label: 'Café' },
    { key: EstablishmentType.Food_Truck, label: 'Food Truck' }
  ];

  /**
   * Liste des types de cuisine disponibles
   */
  availableCookingTypes: { key: string; label: string }[] = [
    { key: CookingType.French, label: 'Français' },
    { key: CookingType.Italian, label: 'Italien' },
    { key: CookingType.Mexican, label: 'Mexicain' },
    { key: CookingType.American, label: 'Américain' }
  ];

  /**
   * Liste des informations spécifiques sur les plats
   */
  availableSpecificDishes: { key: string; label: string }[] = [
    { key: SpecificDishInfo.Vegetarian, label: 'Végétarien' },
    { key: SpecificDishInfo.Vegan, label: 'Végan' }
  ];

  // ============================================
  // CONSTRUCTEUR
  // ============================================
  constructor(private searchService: SearchService) { }

  // ============================================
  // GESTION DE LA POPUP
  // ============================================

  /**
   * Ferme la popup sans appliquer les filtres
   */
  closeFiltersPopup(): void {
    console.log("emitted")
    this.closeFilterPopUp.emit();
  }

  /**
   * Applique les filtres et ferme la popup
   * Construit le JSON au format attendu par le backend
   */
  applyFilters(): void {
    this.searchService.setPriceRangeFilter(this.priceRangeFilter);
    this.searchService.setAvailabilityFilter(this.availabilityFilter);
    this.searchService.setCookingTypeFilter(this.cookingTypeFilter);
    this.searchService.setEstablishmentTypeFilter(this.establishmentTypeFilter);
    this.searchService.setSpecificDishFilter(this.specificDishFilter);
    this.searchService.applyFilters();
    this.closeFiltersPopup();
  }

  /**
   * Réinitialise tous les filtres à leurs valeurs par défaut
   */
  resetFilters(): void {
    // Réinitialise les filtres dans le service
    this.searchService.resetAvailabilityFilter();
    this.searchService.resetPriceRangeFilter();
    this.searchService.resetEstablishmentTypeFilter();
    this.searchService.resetCookingTypeFilter();
    this.searchService.resetSpecificDishFilter();

    // Réinitialise les filtres locaux
    this.availabilityFilter = {
      isActivated: false,
      time: { hours: 0, minutes: 0 },
    };

    this.priceRangeFilter = {
      isActivated: false,
      minprice: 0,
      maxprice: 100
    };

    this.establishmentTypeFilter = {
      isActivated: false,
      establishmentTypes: []
    };

    this.cookingTypeFilter = {
      isActivated: false,
      cookingTypes: []
    };

    this.specificDishFilter = {
      isActivated: false,
      specificDishesTypes: []
    };
  }


  toggleEstablishmentType(type: string): void {
    const index = this.establishmentTypeFilter.establishmentTypes.indexOf(type);

    if (index === -1) {
      // Type non présent : on l'ajoute
      this.establishmentTypeFilter.establishmentTypes.push(type);
    } else {
      // Type présent : on le retire
      this.establishmentTypeFilter.establishmentTypes.splice(index, 1);
    }
  }
  isEstablishmentTypeSelected(type: string): boolean {
    return this.establishmentTypeFilter.establishmentTypes.includes(type);
  }

  toggleCookingType(type: string): void {
    const index = this.cookingTypeFilter.cookingTypes.indexOf(type);

    if (index === -1) {
      // Type non présent : on l'ajoute
      this.cookingTypeFilter.cookingTypes.push(type);
    } else {
      // Type présent : on le retire
      this.cookingTypeFilter.cookingTypes.splice(index, 1);
    }
  }

  isCookingTypeSelected(type: string): boolean {
    return this.cookingTypeFilter.cookingTypes.includes(type);
  }

  toggleSpecificDish(dish: string): void {
    const index = this.specificDishFilter.specificDishesTypes.indexOf(dish);

    if (index === -1) {
      // Plat non présent : on l'ajoute
      this.specificDishFilter.specificDishesTypes.push(dish);
    } else {
      // Plat présent : on le retire
      this.specificDishFilter.specificDishesTypes.splice(index, 1);
    }
  }

  isSpecificDishSelected(dish: string): boolean {
    return this.specificDishFilter.specificDishesTypes.includes(dish);
  }

  validateHours(): void {
    if (this.availabilityFilter.time.hours < 0) {
      this.availabilityFilter.time.hours = 0;
    }
    if (this.availabilityFilter.time.hours > 23) {
      this.availabilityFilter.time.hours = 23;
    }
  }

  validateMinutes(): void {
    if (this.availabilityFilter.time.minutes < 0) {
      this.availabilityFilter.time.minutes = 0;
    }
    if (this.availabilityFilter.time.minutes > 59) {
      this.availabilityFilter.time.minutes = 59;
    }
  }

  validatePriceRange(): void {
    if (this.priceRangeFilter.minprice < 0) {
      this.priceRangeFilter.minprice = 0;
    }
    if (this.priceRangeFilter.maxprice < this.priceRangeFilter.minprice) {
      this.priceRangeFilter.maxprice = this.priceRangeFilter.minprice;
    }
  }
}