import { Injectable } from '@angular/core';
import { Customer } from '../../models/customers/customer.model';
import { NOT_LOGGED_CUSTOMER } from '../../mocks/customer.mock';
import { BehaviorSubject } from 'rxjs';
import { DishInCart } from '../../models/restaurants/dish/dishInCart.model';
import { HttpClient } from '@angular/common/http';
import { SUGGESTIONS } from '../../mocks/suggestions.mock';
import { Restaurant } from '../../models/restaurants/restaurant.model';

@Injectable({
  providedIn: 'root',
})
export class CurrentCustomerService {
  private customer: Customer = NOT_LOGGED_CUSTOMER;
  private suggestions: Restaurant[] = SUGGESTIONS;
  public cartCount$: BehaviorSubject<number> = new BehaviorSubject<number>(0);
  public customerName$: BehaviorSubject<string> = new BehaviorSubject<string>("None");

  constructor(private httpClient: HttpClient) { }


  public getCart(): DishInCart[] {
    return this.customer.cart;
  }

  public setCustomer(customer: Customer) {
    this.customer = customer;
  }

  public isLogged(): boolean {
    return this.customer != NOT_LOGGED_CUSTOMER;
  }

  public getName(): string {
    return this.customer.customerName;
  }

  public getCredit(): number {
    return this.customer.credit;
  }

  public addDishToCart(dishInCart: DishInCart): void {

    const existing = this.customer.cart.find(item => item.dish.id === dishInCart.dish.id);

    if (existing) {
      existing.quantity += dishInCart.quantity;
      this.cartCount$.next(this.computeCartCount());
    } else {
      this.customer.cart.push(dishInCart);
      this.cartCount$.next(this.computeCartCount());
    }

    console.log("[Current Customer Service] - Dish added to Cart")
  }

  public isDishFromTheSameRestaurant(dishRestaurantId: number) {
    for (let i = 0; i < this.customer.cart.length; i++) {
      const dishInCart = this.customer.cart[i];
      if (dishInCart.dish.restaurantId !== dishRestaurantId) {
        return false;
      }
    }
    return true;
  }

  public removeDishFromCart(dishId: number): void {
    this.customer.cart = this.customer.cart.filter((item) => item.dish.id != dishId)
    this.cartCount$.next(this.computeCartCount());
  }

  private computeCartCount(): number {
    let count = 0;
    this.customer.cart.forEach(element => {
      count += element.quantity
    });
    return count;
  }

  public login(username: string) {
    console.log("[Current Customer Service] Loggin in")
    this.httpClient.get<any>("http://localhost:8080/customers/" + username).subscribe({
      next: (data) => {
        let currentUsername = data['customerName'];
        let credit = data['credit'];
        let customer: Customer = {
          customerName: currentUsername,
          credit: credit,
          cart: this.getCart()
        };
        this.customerName$.next(currentUsername);
        this.setCustomer(customer);
      },
      error: (err) => {
        if (err.status === 400 || err.status === 404) {
          this.createCustomer(username);
        } else {
          console.error('Erreur lors du login:', err);
        }
      }
    });
  }

  private createCustomer(username: string) {
    const payload = { customerName: username };

    this.httpClient.post("http://localhost:8080/customers", payload, {
      headers: { 'Content-Type': 'application/json' },
      responseType: 'text'
    }).subscribe({
      next: (response) => {
        console.log('Customer créé:', response);
        this.login(username);
      },
      error: (err) => {
        console.error('Erreur lors de la création du customer:', err);
      }
    });
  }

  public getSuggestions(): Restaurant[] {
    return this.suggestions;
  }

  public logOut(): void {
    console.log("[Customer Service] - logged out")
    this.customer = NOT_LOGGED_CUSTOMER
    this.customerName$.next(this.customer.customerName)
    this.cartCount$.next(0);
    this.customer.cart = [];
  }

  public orderPlaced() {
    this.cartCount$.next(0);
    this.customer.cart = [];
    this.login(this.customerName$.value)
  }

}
