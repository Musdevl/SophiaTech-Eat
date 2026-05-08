import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import {RestaurantManagementService} from '../../services/restaurant-management-service/restaurant-management-service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-login-pop-up',
  imports: [FormsModule, CommonModule],
  templateUrl: './login-pop-up.html',
  styleUrl: './login-pop-up.scss',
})
export class LoginPopUp {

  @Input()
  public showLoginPopup: boolean = false;

  @Output()
  closeLoginPopUp: EventEmitter<boolean> = new EventEmitter<boolean>();

  protected username: string = "";
  protected userType: 'customer' | 'restaurant' = 'customer';

  constructor(private currentCustomerService: CurrentCustomerService,
              private restaurantManageService : RestaurantManagementService,
              private router : Router) { }

  public submitLogin() {
    if (this.username.trim()) {
      this.login(this.username.trim(), this.userType);
    }
  }

  private login(username: string, userType: 'customer' | 'restaurant') {
    if (userType === 'customer') {
      console.log('customer login:', username);
      this.currentCustomerService.login(username);
    } else {
      console.log('Restaurant owner login:', username);
      this.restaurantManageService.setRestaurantOwner(username);
      this.router.navigate(['/manage'])
    }
    this.closeLoginPopup();
  }

  public closeLoginPopup() {
    this.closeLoginPopUp.emit(true);
    this.username = '';
    this.userType = 'customer';
  }
}
