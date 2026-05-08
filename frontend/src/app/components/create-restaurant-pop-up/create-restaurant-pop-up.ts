import { Component, EventEmitter, Input, Output } from '@angular/core';
import { RestaurantDTO } from '../../models/restaurants/restaurantDTO.model';
import { CookingType } from '../../models/enums/cookingType.enum';
import { EstablishmentType } from '../../models/enums/establishmentType.enum';
import { FormsModule } from '@angular/forms';
import { NgFor, NgIf } from '@angular/common';
import { RestaurantManagementService } from '../../services/restaurant-management-service/restaurant-management-service';

@Component({
  selector: 'app-create-restaurant-pop-up',
  imports: [FormsModule, NgFor,
    NgIf,],
  templateUrl: './create-restaurant-pop-up.html',
  styleUrl: './create-restaurant-pop-up.scss',
})
export class CreateRestaurantPopUp {

  @Input() visible: boolean = false;
  @Output() onClose = new EventEmitter<void>();
  @Output() onCreate = new EventEmitter<RestaurantDTO>();

  name: string = '';
  address: string = '';
  establishmentType: string = '';
  cookingType: string = '';
  picture: string = '';
  owner: string = '';

  constructor(private restaurantManagementService: RestaurantManagementService) {
    this.restaurantManagementService.owner$.subscribe((owner) => this.owner = owner)
  }



  // Rendre les enums accessibles dans le template
  establishmentTypes = Object.values(EstablishmentType);
  cookingTypes = Object.values(CookingType);

  closePopup() {
    this.onClose.emit();
  }

  createRestaurant() {
    if (!this.name || !this.owner || !this.address || !this.establishmentType || !this.cookingType) {
      alert("Veuillez remplir tous les champs obligatoires");
      return;
    }

    const newRestaurant: RestaurantDTO = {
      name: this.name,
      owner: this.owner,
      address: this.address,
      establishmentType: this.establishmentType,
      cookingType: this.cookingType,
      picture: this.picture
    };

    this.onCreate.emit(newRestaurant);
    this.resetForm();
    this.closePopup();
  }

  resetForm() {
    this.name = '';
    this.address = '';
    this.establishmentType = '';
    this.cookingType = '';
    this.picture = '';
  }



}
