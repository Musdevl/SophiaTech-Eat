import { Component, EventEmitter, Input, Output, OnInit, OnDestroy } from '@angular/core';
import {NgIf, NgFor, NgOptimizedImage} from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DishDTO } from '../../models/restaurants/dish/dishDTO.model';
import { Topping } from '../../models/restaurants/dish/topping.model';
import { DishType } from '../../models/enums/dishTypeMenu.enum';
import { DishSubType } from '../../models/enums/dishSubType.enum';
import { SpecificDishInfo } from '../../models/enums/specificDishInfo.enum';
import { Subject } from 'rxjs';
import { debounceTime, distinctUntilChanged } from 'rxjs/operators';
import { SuggestionService } from '../../services/suggestion-service/suggestion-service'

@Component({
  selector: 'app-create-dish-popup',
  standalone: true,
  imports: [NgIf, NgFor, FormsModule, NgOptimizedImage],
  templateUrl: './create-dish-popup.html',
  styleUrls: ['./create-dish-popup.scss']
})
export class CreateDishPopup implements OnInit {
  @Input() visible: boolean = false;
  @Input() restaurantId!: number;
  @Output() onClose = new EventEmitter<void>();
  @Output() onCreate = new EventEmitter<DishDTO>();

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
  dishTypes = Object.values(DishType);
  dishSubTypes = Object.values(DishSubType);
  dietTypes = Object.values(SpecificDishInfo);

  private dishNameSubject = new Subject<string>();

  protected toggleSuggestion: boolean = false;

  constructor(private suggestionService: SuggestionService) {
    suggestionService.dishTemplate$.subscribe(val => {
      this.dishName = val.name;
      this.dishType = val.dishType;
      this.dishSubType = val.dishSubType;
      this.picture = val.url;
      this.diet = val.dietInformation;
    })
  }

  public takePicture(picture_data:string){
    this.suggestionService.retrieveSuggestionFromPicture(picture_data);
  }

  ngOnInit() {
    this.dishNameSubject.pipe(
      debounceTime(1000),  // Wait 300ms after user stops typing
      distinctUntilChanged()  // Only emit if value actually changed
    ).subscribe(value => {
      this.onDishNameChange(value);
    });
  }

  onDishNameInput(value: string) {
    this.dishNameSubject.next(value);
  }

  onDishNameChange(value: string) {
    // Your debounced logic here (API call, search, etc.)
    if (this.toggleSuggestion) {
      console.log('Debounced value:', value);
      this.suggestionService.retrieveSuggestionFromName(value);
    }

  }

  ngOnDestroy() {
    this.dishNameSubject.complete();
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

  createDish() {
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

    this.onCreate.emit(newDish);
    this.closePopup();
  }
}
