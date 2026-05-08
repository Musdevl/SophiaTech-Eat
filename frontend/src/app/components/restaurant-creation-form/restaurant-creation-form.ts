import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { EstablishmentType } from '../../models/enums/establishmentType.enum';
import { CookingType } from '../../models/enums/cookingType.enum';
import { NgIf } from '@angular/common';

@Component({
  selector: 'app-restaurant-creation-form',
  imports: [FormsModule, NgIf],
  templateUrl: './restaurant-creation-form.html',
  styleUrl: './restaurant-creation-form.scss',
})


export class AddRestaurantPage {
  restaurantName: string = '';
  address: string = '';
  establishmentType: string = '';
  cookingType: string = '';

  establishmentTypes = Object.values(EstablishmentType);
  cookingTypes = Object.values(CookingType);

  onSubmit() {
    const newRestaurant = {
      name: this.restaurantName,
      address: this.address,
      establishmentType: this.establishmentType,
      cookingType: this.cookingType,
      picture: "empty_path"
    };

    console.log('Restaurant à créer:', newRestaurant);
  }
}
