import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { RestaurantManagementService } from '../../services/restaurant-management-service/restaurant-management-service';

@Component({
  selector: 'app-profile-pop-up',
  imports: [CommonModule],
  templateUrl: './profile-pop-up.html',
  styleUrl: './profile-pop-up.scss',
})
export class ProfilePopUp {

  @Input()
  showProfilePopup: boolean = false;

  @Input()
  context!: string
  @Output()
  closeProfilePopUp: EventEmitter<boolean> = new EventEmitter<boolean>();

  constructor(private currentCustomerService: CurrentCustomerService, private router: Router, private restaurantManagementService: RestaurantManagementService) { }

  public getCustomerName() {
    if (this.context === "customer")
      return this.currentCustomerService.customerName$.value;
    else if (this.context === "owner")
      return this.restaurantManagementService.owner$.value;
    return;
  }

  public getUserCredits(): number {
    return this.currentCustomerService.getCredit();
  }
  public logout(): void {
    if (this.context === "customer") {
      this.currentCustomerService.logOut();
    }
    else if (this.context === "owner") {
      this.restaurantManagementService.logOut();
    }
    this.closeProfilePopUp.emit(true);
    this.router.navigate(['/home']);

  }

  public closeProfilePopup() {
    this.showProfilePopup = false;
    this.closeProfilePopUp.emit(true);
  }

}
