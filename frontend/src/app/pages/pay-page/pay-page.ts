import { Component, OnInit } from '@angular/core';
import { Navbar } from "../../components/navbar/navbar";
import { NgClass, NgForOf, NgIf } from "@angular/common";
import { Total } from "../../components/total/total";
import { HttpClientModule } from '@angular/common/http';
import { Schedule } from '../../models/restaurants/schedule.model';
import { FormsModule } from '@angular/forms';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { DishService } from '../../services/dish-service/dish-service';
import { RestaurantsService } from '../../services/restaurants-service/restaurants-service';
import { OrderService } from '../../services/order-service/order-service';
import { OrderDTO } from '../../models/orders/orderDTO.model';
import { PopUpService } from '../../services/pop-up/pop-up';
import { Router } from '@angular/router';

@Component({
  selector: 'app-pay-page',
  imports: [
    Navbar,
    NgForOf,
    NgIf,
    Total,
    HttpClientModule,
    FormsModule,
    NgClass
  ],
  templateUrl: './pay-page.html',
  styleUrl: './pay-page.scss',
})
export class PayPage implements OnInit {
  dishes = [
    { image: "https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg", name: "Villard", toppings: "frites - caca", price: 20.04, quantity: 2 },
    { image: "https://www.yabio.fr/wp-content/uploads/2025/06/ingredients-burger.jpg", name: "Villard", toppings: "frites - caca", price: 20.04, quantity: 2 },
  ];

  // Restaurant Related Informations
  protected restaurantId: number = -1;
  protected days: string[] = [];
  private schedules: Schedule[] = [];
  private schedulesByDay: { [day: string]: Schedule[] } = {};
  protected locations: string[] = [];

  // Order Related Informations
  protected selectedTime: Schedule | null = null;
  protected selectedLocation: string | null = null;
  protected selectedPaymentType: 'CREDITS' | 'CARD' | null = null;
  protected paymentInformations: string = '';

  protected loginPopUp: boolean = false;

  constructor(
    private currentCustomerService: CurrentCustomerService,
    private dishService: DishService,
    private restaurantsService: RestaurantsService,
    private orderService: OrderService,
    private popupService: PopUpService,
    private router: Router
  ) {
    this.restaurantsService.selectedRestaurant$.subscribe(async (restaurant) => {
      this.restaurantId = restaurant.id;
    });
  }

  hasEnoughCredits(): boolean {
    return this.currentCustomerService.getCredit() >=
      this.dishService.computeTotalPrice(this.currentCustomerService.getCart());
  }

  async ngOnInit() {
    this.locations = await this.restaurantsService.getRestaurantLocations();
    await this.loadSchedules();
    if (this.currentCustomerService.getCart().length === 0) {
      await this.router.navigate(['/']);
    }
  }




  private async loadSchedules() {
    this.schedules = await this.restaurantsService.getToDayRestaurantSchedules(this.restaurantId)
  }

  public getSchedules() { return this.schedules; }

  public getScheduleByDay() {
    return this.schedulesByDay;
  }



  public getScheduleTime(schedule: Schedule): string {
    const start = schedule.startTime.split(':');
    const end = schedule.endTime.split(':');
    return `${start[0]}h${start[1]} - ${end[0]}h${end[1]}`;
  }

  public placeOrder(): void {

    if (!this.validateOrderFields()) {
      return;
    }

    const orderedDishes = this.dishService.convertDishInCartToOrderedDish(this.currentCustomerService.getCart());

    const orderDTO: OrderDTO = {
      customerName: this.currentCustomerService.getName(),
      restaurantId: this.restaurantsService.getSelectedRestaurantId(),
      orderedDishes: orderedDishes,
      scheduleId: this.selectedTime!.id,
      location: this.selectedLocation!,
      paymentType: this.selectedPaymentType!,
      paymentInfo: this.paymentInformations
    }

    this.orderService.setOrder(orderDTO);
    this.orderService.placeOrder(orderDTO);
  }

  private validateOrderFields(): boolean {
    const customerName = this.currentCustomerService.getName();
    const restaurantId = this.restaurantsService.getSelectedRestaurantId();
    const cart = this.currentCustomerService.getCart();

    if (!customerName || customerName.trim() === '') {
      console.error('Erreur: Nom du client manquant');
      this.openLoginPopUp();
      return false;
    }

    if (restaurantId === null || restaurantId === undefined || restaurantId < 0) {
      console.error('Erreur: Restaurant non sélectionné, ', restaurantId);
      this.popupService.sendPopup({
        message: 'Something went wrong!',
        type: 'error',
        duration: 5000
      });
      return false;
    }

    if (!cart || cart.length === 0) {
      console.error('Erreur: Panier vide');
      this.popupService.sendPopup({
        message: 'Your cart is empty',
        type: 'error',
        duration: 5000
      });
      return false;
    }

    if (!this.selectedTime) {
      console.error('Erreur: Horaire de livraison non sélectionné');
      this.popupService.sendPopup({
        message: 'No schedule selected',
        type: 'error',
        duration: 5000
      });
      return false;
    }

    if (!this.selectedLocation) {
      console.error('Erreur: Lieu de livraison non sélectionné');
      this.popupService.sendPopup({
        message: 'No location selected',
        type: 'error',
        duration: 5000
      });
      return false;
    }

    if (!this.selectedPaymentType) {
      console.error('Erreur: Méthode de paiement non sélectionnée');
      this.popupService.sendPopup({
        message: 'No payment method selected',
        type: 'error',
        duration: 5000
      });
      return false;
    }

    return true;
  }

  public openLoginPopUp(): void {
    this.loginPopUp = true;
  }
}
