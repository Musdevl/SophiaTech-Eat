import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { DishInCart } from '../../models/restaurants/dish/dishInCart.model';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { DishService } from '../../services/dish-service/dish-service';
import { OrderService } from '../../services/order-service/order-service';

@Component({
  selector: 'app-total',
  templateUrl: './total.html',
  styleUrls: ['./total.scss'],
  imports: [
    CommonModule
  ]
})
export class Total {
  @Input() text?: string;
  @Input() context: string = "";
  private dishesInCart: DishInCart[] = [];

  @Output()
  place_order: EventEmitter<boolean> = new EventEmitter<boolean>();

  @Output()
  login: EventEmitter<boolean> = new EventEmitter<boolean>();

  getDishes() {
    return this.dishesInCart || [];
  }

  constructor(private router: Router, private currentCustomerService: CurrentCustomerService, private dishService: DishService, private orderService: OrderService) {
    this.currentCustomerService.cartCount$.subscribe(() => this.dishesInCart = this.currentCustomerService.getCart())
  }

  totalTTC(): number {
    return this.dishService.computeTotalPrice(this.dishesInCart)
  }

  public validateCart(): void {
    if (this.context == "checkout") {
      this.router.navigate(['/payment']);
    }
    else if (this.context == "payment") {
      if (!this.currentCustomerService.isLogged()) {
        this.login.emit(true);
      } else {
        this.place_order.emit(true)
      }
    }
  }

  public getDishesInCart(): DishInCart[] {
    return this.dishesInCart;
  }

  public computeDishInCartPrice(dishInCart: DishInCart) {
    return this.dishService.computePrice(dishInCart);
  }

  public isCartEmpty(): boolean {
    return this.dishesInCart.length === 0;
  }
}
