import { Component, EventEmitter, Input, Output } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { CreateDishPopup } from '../create-dish-popup/create-dish-popup';
import { DishService } from '../../services/dish-service/dish-service';
import { Restaurant } from '../../models/restaurants/restaurant.model';
import { DishDTO } from '../../models/restaurants/dish/dishDTO.model';
import { Dish } from '../../models/restaurants/dish/dish.model';
import { EditDishPopUp } from '../edit-dish-pop-up/edit-dish-pop-up';
import { EMPTY_DISH } from '../../mocks/dishes.mock';
import { PopUpService } from '../../services/pop-up/pop-up';

@Component({
  selector: 'app-restaurant-dishes-popup',
  standalone: true,
  imports: [NgFor, NgIf, CreateDishPopup, EditDishPopUp],
  templateUrl: './restaurant-dishes-popup.html',
  styleUrls: ['./restaurant-dishes-popup.scss']
})
export class RestaurantDishesPopup {
  @Input({ required: true }) restaurant!: Restaurant;
  @Input() dishes: any[] = [];
  @Input() visible: boolean = false;
  @Output() onClose: EventEmitter<void> = new EventEmitter<void>();
  @Output() reload: EventEmitter<void> = new EventEmitter<void>();

  showCreateDishPopup: boolean = false;

  showEditDishPopup: boolean = false;

  selectedDish: Dish = EMPTY_DISH;

  constructor(private dishService: DishService, private popupService: PopUpService) { }

  close() {
    this.onClose.emit();
  }

  openCreateDishPopup() {
    this.showCreateDishPopup = true;
  }

  closeCreateDishPopup() {
    this.showCreateDishPopup = false;
  }

  openEditDishPopup(dish: Dish) {
    this.selectedDish = dish;
    this.showEditDishPopup = true;
  }

  closeEditDishPopup() {
    this.showEditDishPopup = false;
  }

  deleteDish(dish: Dish) {
    console.log("remove dish");
  }

  handleCreateDish(dishData: DishDTO) {
    // Appel HTTP POST
    this.dishService.createDish(this.restaurant.id, dishData).subscribe({
      next: (createdDish) => {
        console.log("Dish créé :", createdDish);
        this.dishes.push(createdDish); // Mettre à jour la liste localement
        this.reload.emit();
        this.closeCreateDishPopup();

        this.popupService.sendPopup({
          message: 'Création effectuée avec succès !',
          type: 'success',
          duration: 5000
        });

      }, error: (err) => {
        console.error("Erreur lors de la création :", err);
        this.popupService.sendPopup({
          message: "Une erreur est survenue lors de la création d'un plat !",
          type: 'error',
          duration: 5000
        });
      }
    });
  }

  handleEditDish(dishData: DishDTO) {
    // Appel HTTP PUT
    this.dishService.editDish(this.restaurant.id, dishData, this.selectedDish.id).subscribe({
      next: (editedDish) => {
        console.log("Dish créé :", editedDish);
        this.dishes.push(editedDish);
        this.reload.emit();
        this.closeEditDishPopup();

        this.popupService.sendPopup({
          message: 'Modification effectuée avec succès !',
          type: 'success',
          duration: 5000
        });
      }, error: (err) => {
        console.error("Erreur lors de la modification :", err);
        this.popupService.sendPopup({
          message: "Une erreur est survenue lors de la modification d'un plat!",
          type: 'error',
          duration: 5000
        });
      }
    });
  }
}
