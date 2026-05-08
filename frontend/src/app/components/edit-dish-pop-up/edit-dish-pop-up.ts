import { Component, EventEmitter, Input, Output, SimpleChanges, OnChanges } from '@angular/core';
import { DishDTO } from '../../models/restaurants/dish/dishDTO.model';
import { EMPTY_DISH } from '../../mocks/dishes.mock';
import { Dish } from '../../models/restaurants/dish/dish.model';
import { Topping } from '../../models/restaurants/dish/topping.model';
import { FormsModule } from '@angular/forms';
import { NgIf, NgFor } from '@angular/common';
import { DishSubType } from '../../models/enums/dishSubType.enum';
import { DishType } from '../../models/enums/dishTypeMenu.enum';
import { SpecificDishInfo } from '../../models/enums/specificDishInfo.enum';

@Component({
  selector: 'app-edit-dish-pop-up',
  imports: [NgIf, NgFor, FormsModule],
  templateUrl: './edit-dish-pop-up.html',
  styleUrl: './edit-dish-pop-up.scss',
})
export class EditDishPopUp implements OnChanges {
  @Input() visible: boolean = false;
  @Input() restaurantId!: number;
  @Input() dish: Dish = EMPTY_DISH;
  @Output() onClose = new EventEmitter<void>();
  @Output() onEdit = new EventEmitter<DishDTO>();

  dishName: string = '';
  dishPrice: number | null = null;
  dishType: string = '';
  dishSubType: string = '';
  picture: string = '';
  toppings: Topping[] = [];
  newToppingName = '';
  newToppingPrice: number | null = null;
  diet: string[] = [];
  newDietValue = '';

  // Rendre les enums accessibles dans le template
  dishTypes = Object.values(DishType)
  dishSubTypes = Object.values(DishSubType)
  dietTypes = Object.values(SpecificDishInfo)

  ngOnChanges(changes: SimpleChanges): void {
    // Se déclenche chaque fois qu'un @Input change
    if (changes['dish'] && this.dish.id !== -1) {
      this.dishName = this.dish.name;
      this.dishPrice = this.dish.price;
      this.dishSubType = this.dish.dishSubType;
      this.dishType = this.dish.dishType;
      this.picture = this.dish.picture;
      this.toppings = [...this.dish.toppings];
      this.diet = this.dish.diet ? [...this.dish.diet] : [];
    }
  }

  closePopup() {
    this.onClose.emit();
  }

  addTopping() {
    if (!this.newToppingName || this.newToppingPrice === null) return;
    this.toppings.push({ name: this.newToppingName, price: this.newToppingPrice });
    this.newToppingName = '';
    this.newToppingPrice = null;
  }

  removeTopping(index: number) {
    this.toppings.splice(index, 1);
  }

  addDiet() {
    if (!this.newDietValue) return;
    // Vérifier que la valeur n'existe pas déjà
    if (!this.diet.includes(this.newDietValue)) {
      this.diet.push(this.newDietValue);
    }
    this.newDietValue = '';
  }

  removeDiet(index: number) {
    this.diet.splice(index, 1);
  }

  editDish() {
    if (!this.dishName || !this.dishPrice || !this.dishType) {
      alert("Veuillez remplir les champs obligatoires");
      return;
    }

    const toppingsMap: { [key: string]: number } = {};
    this.toppings.forEach(t => toppingsMap[t.name] = t.price);

    const newDish: DishDTO = {
      name: this.dishName,
      price: this.dishPrice,
      toppings: toppingsMap,
      diet: this.diet,
      dishType: this.dishType,
      dishSubType: this.dishSubType,
      picture: this.picture
    };

    this.onEdit.emit(newDish);
    this.closePopup();
  }
}