import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { Dish } from '../../models/restaurants/dish/dish.model';
import { DishService } from '../../services/dish-service/dish-service';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { CommonModule, NgFor } from '@angular/common';
import { Restaurant } from '../../models/restaurants/restaurant.model';
import { EMPTY_RESTAURANT } from '../../mocks/restaurant.mock';
import { RestaurantsService } from '../../services/restaurants-service/restaurants-service';
import { ToppingPopup } from '../../components/topping-popup/topping-popup';
import { Topping } from '../../models/restaurants/dish/topping.model';
import { Router } from '@angular/router';
import { LoginPopUp } from '../../components/login-pop-up/login-pop-up';
import { PopUpService } from '../../services/pop-up/pop-up';

@Component({
  selector: 'app-restaurant-page',
  imports: [
    Navbar,
    NgFor,
    ToppingPopup,
    CommonModule,
    LoginPopUp
  ],
  templateUrl: './restaurant-page.html',
  styleUrl: './restaurant-page.scss',
})
export class RestaurantPage {

  public isLogginPopUp: boolean = false;

  public restaurantDishes: Dish[] = [];
  private restaurant: Restaurant = EMPTY_RESTAURANT;

  showToppingPopup: boolean = false;
  selectedDish: Dish | null = null;
  restaurantOpened: boolean = false;

  constructor(private dishService: DishService,
    private currentCustomerService: CurrentCustomerService,
    private restaurantsService: RestaurantsService,
    private router: Router,
    private popupService: PopUpService) {
    this.restaurantsService.selectedRestaurant$.subscribe(async (restaurant) => {
      this.restaurant = restaurant
      this.restaurantDishes = await this.restaurantsService.getRestaurantDishes(this.restaurant.id);
      this.restaurantOpened = (await this.restaurantsService.getToDayRestaurantSchedules(this.restaurant.id)).length > 0;
    });
  }

  public getRestaurantDishes(): Dish[] {
    return this.restaurantDishes;
  }

  public getRestaurantName(): string {
    return this.restaurant.name;
  }

  public addToCart(dish: Dish) {
    if (this.currentCustomerService.isDishFromTheSameRestaurant(dish.restaurantId)) {
      if (dish.toppings.length == 0) {
        this.selectedDish = dish;
        this.onToppingsConfirmed([])
        return;
      }
      this.selectedDish = dish;
      this.showToppingPopup = true;
    } else {
        this.popupService.sendPopup({
          message: "Article provenant d'un restaurant différent de celui de la commande en cours",
          type: 'error',
          duration: 3000
        });
    }
  }

  public onToppingsConfirmed(toppings: Topping[]) {
    if (this.selectedDish) {
      const dishInCart = this.dishService.convertDishToDishInCart(this.selectedDish, toppings);
      this.currentCustomerService.addDishToCart(dishInCart);
      this.popupService.sendPopup({
        message: 'Plat ajouté au panier avec succès !',
        type: 'success',
        duration: 1000
      });
    }
    this.showToppingPopup = false;
    this.selectedDish = null;
  }

  public onPopupClosed() {
    this.showToppingPopup = false;
    this.selectedDish = null;
  }

  public selectDish(dish: Dish) {
    this.dishService.selectDish(dish);
    this.router.navigate(['/dish'])
  }

  public format(data: string): string {
    if (!data) return data;
    data = data.toLowerCase();
    return data.charAt(0).toUpperCase() + data.slice(1);
  }

  public closeLoginPopup() {
    this.isLogginPopUp = false;
  }

  public openLoginPopup() {
    this.isLogginPopUp = true;
  }

  public navigateToHome() {
    this.router.navigate(['/home'])
  }
}
