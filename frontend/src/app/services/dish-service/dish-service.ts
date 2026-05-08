import {Injectable} from '@angular/core';
import {Dish} from '../../models/restaurants/dish/dish.model';
import {DishInCart} from '../../models/restaurants/dish/dishInCart.model';
import {Topping} from '../../models/restaurants/dish/topping.model';
import {OrderedDish} from '../../models/orders/orderedDish.model';
import {HttpClient} from '@angular/common/http';
import {DishDTO} from '../../models/restaurants/dish/dishDTO.model';
import {BehaviorSubject} from 'rxjs';
import {EMPTY_DISH} from '../../mocks/dishes.mock';

@Injectable({
  providedIn: 'root',
})
export class DishService {

  constructor(private httpClient: HttpClient) { }

  public selectedDish$: BehaviorSubject<Dish> = new BehaviorSubject<Dish>(EMPTY_DISH);


  public createDish(restaurantId: number, dishDTO: DishDTO) {
    return this.httpClient.post(
      'http://localhost:8080/restaurants/' + restaurantId + '/dishes',
      dishDTO,
      {
        headers: { 'Content-Type': 'application/json' },
        responseType: 'text'
      }
    );
  }

  public editDish(restaurantId: number, dishDTO: DishDTO, dishId: number) {
    return this.httpClient.put(
      `http://localhost:8080/restaurants/${restaurantId}/dishes/${dishId}`,
      dishDTO,
      {
        headers: { 'Content-Type': 'application/json' },
        responseType: 'text'
      }
    );
  }



  public convertDishToDishInCart(dish: Dish, selectedToppings: Topping[]): DishInCart {
    return {
      dish: dish,
      quantity: 1,
      selectedToppings: selectedToppings,
    };
  }

  public convertDishInCartToOrderedDish(dishes: DishInCart[]): OrderedDish[] {
    const orderedDishes: OrderedDish[] = [];
    dishes.forEach((dishInCart) => {
      const orderedDish: OrderedDish = {
        dishId: dishInCart.dish.id,
        restaurantId: dishInCart.dish.restaurantId,
        quantity: dishInCart.quantity,
        selectedToppings: dishInCart.selectedToppings
      }
      orderedDishes.push(orderedDish);
    })
    return orderedDishes
  }

  public computeTotalPrice(dishInCart: DishInCart[]) {
    let price = 0;
    dishInCart.forEach((dishInCart) => {
      price += (dishInCart.dish.price * dishInCart.quantity)
      dishInCart.selectedToppings.forEach((topping) => {
        price += (topping.price * dishInCart.quantity)
      })
    })


    return price;
  }

  public computePrice(dishInCart: DishInCart) {
    return dishInCart.dish.price * dishInCart.quantity;
  }

  public selectDish(dish: Dish) {
    console.log("[Dish Service] - Selecting a dish")
    if (dish.id !== -1) {
      this.selectedDish$.next(dish);
      console.log("[Dish Service] - Dish successfully selected")
    } else {
      "[Dish Service] - Error while selecting a dish"
    }
  }
}
