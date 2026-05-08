import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EMPTY_DISH } from '../../mocks/dishes.mock';
import { Dish } from '../../models/restaurants/dish/dish.model';
import { DishService } from '../../services/dish-service/dish-service';
import { Navbar } from '../../components/navbar/navbar';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { DishInCart } from '../../models/restaurants/dish/dishInCart.model';
import { Topping } from '../../models/restaurants/dish/topping.model';
import { RestaurantsService } from '../../services/restaurants-service/restaurants-service';
import { Router } from '@angular/router';
import { PopUpService } from '../../services/pop-up/pop-up';


@Component({
  selector: 'app-dish-page',
  imports: [Navbar, CommonModule],
  templateUrl: './dish-page.html',
  styleUrl: './dish-page.scss',
})
export class DishPage {

  private dish: Dish = EMPTY_DISH;
  private selectedToppings: Topping[] = [];
  public quantity: number = 1;
  public restaurantOpened: boolean = false;

  constructor(
    private dishService: DishService,
    private currentCustomerService: CurrentCustomerService,
    private restaurantsService: RestaurantsService,
    private router: Router,
    private popupService: PopUpService
  ) {
    this.dishService.selectedDish$.subscribe((dish) => this.dish = dish);
    this.restaurantsService.selectedRestaurant$.subscribe(async (restaurant) => {
      this.restaurantOpened = (await this.restaurantsService.getToDayRestaurantSchedules(restaurant.id)).length > 0;
    })
  }

  public getDishName() {
    return this.dish.name;
  }

  public getDishToppings() {
    return this.dish.toppings || [];
  }

  public getDishPrice() {
    return this.dish.price;
  }

  public getDishPicture() {
    return this.dish.picture;
  }

  public getDishType() {
    return this.dish.dishType;
  }

  public getDishSubType() {
    return this.dish.dishSubType;
  }

  public isRestaurantOpened() {
    return this.restaurantsService.isSelcetedRestaurantOpened();
  }

  public format(data: string): string {
    if (!data) return data;
    data = data.toLowerCase();
    return data.charAt(0).toUpperCase() + data.slice(1);
  }

  public getTotalPrice(): number {
    const basePrice = this.getDishPrice();
    const toppingsPrice = this.selectedToppings.reduce((sum, topping) => sum + topping.price, 0);
    return (basePrice + toppingsPrice) * this.quantity;
  }

  public isToppingSelected(toppingName: string): boolean {
    return this.selectedToppings.some(t => t.name === toppingName);
  }

  public toggleTopping(toppingName: string, toppingPrice: number) {
    const index = this.selectedToppings.findIndex(t => t.name === toppingName);

    if (index > -1) {
      this.selectedToppings.splice(index, 1);
    } else {
      this.selectedToppings.push({ name: toppingName, price: toppingPrice });
    }
  }

  public increaseQuantity() {
    this.quantity++;
  }

  public decreaseQuantity() {
    if (this.quantity > 1) {
      this.quantity--;
    }
  }

  public addToCart() {
    if (this.currentCustomerService.isDishFromTheSameRestaurant(this.dish.restaurantId)) {
      for (let i = 0; i < this.quantity; i++) {
        const dishInCart: DishInCart = this.dishService.convertDishToDishInCart(this.dish, this.selectedToppings);
        this.currentCustomerService.addDishToCart(dishInCart);
      }
      this.selectedToppings = [];
      this.quantity = 1;
    }
    else {
      this.popupService.sendPopup({
        message: "Article provenant d'un restaurant différent de celui de la commande en cours",
        type: 'error',
        duration: 3000
      });
    }
  }

  public navigateToRestaurant() {
    this.router.navigate(['/restaurant']);
  }

}
