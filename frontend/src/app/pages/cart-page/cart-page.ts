import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { Total } from '../../components/total/total';
import { NgForOf, NgIf } from '@angular/common';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { DishInCart } from '../../models/restaurants/dish/dishInCart.model';
import { DishService } from '../../services/dish-service/dish-service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-cart-page',
  imports: [
    Navbar,
    Total,
    NgForOf,
    NgIf
  ],
  templateUrl: './cart-page.html',
  styleUrl: './cart-page.scss',
})
export class CartPage {

  private dishesInCart: DishInCart[] = [];

  constructor(private currentCustomerService: CurrentCustomerService, private dishService: DishService, private router: Router) {
    this.currentCustomerService.cartCount$.subscribe((item) => this.dishesInCart = this.currentCustomerService.getCart())
    console.log(this.dishesInCart);
  }


  public getDishes(): DishInCart[] {
    return this.dishesInCart
  }

  public computePrice(dishInCart: DishInCart) {
    return this.dishService.computePrice(dishInCart);
  }

  public removeDish(dishId: number): void {
    this.currentCustomerService.removeDishFromCart(dishId);
  }

  public navigateToHome() {
    this.router.navigate(['/home']);
  }

  public format(data: string): string {
    if (!data) return data;
    data = data.toLowerCase();
    return data.charAt(0).toUpperCase() + data.slice(1);
  }
  
}
