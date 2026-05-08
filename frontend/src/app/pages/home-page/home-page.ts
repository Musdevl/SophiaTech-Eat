import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { Restaurant } from '../../models/restaurants/restaurant.model';
import { RestaurantsService } from '../../services/restaurants-service/restaurants-service';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { Schedule } from '../../models/restaurants/schedule.model';

@Component({
  selector: 'app-home-page',
  imports: [
    Navbar,
    NgFor,
    NgIf,
    FormsModule
  ],
  templateUrl: './home-page.html',
  styleUrl: './home-page.scss',
})
export class HomePage {
  protected userInput: string = "";
  protected opened: boolean = false;
  private restaurants: Restaurant[] = []
  protected restaurantStatuses: Map<number, boolean> = new Map();


  constructor(
    private router: Router,
    private restaurantsService: RestaurantsService,
    private currentCustomerService: CurrentCustomerService
  ) {
    this.restaurantsService.restaurants$.subscribe(async (element) => {
      this.restaurants = element;
      await this.loadRestaurantStatuses();
    });
  }

  private async loadRestaurantStatuses() {
    for (const restaurant of this.restaurants) {
      const schedules = await this.restaurantsService.getToDayRestaurantSchedules(restaurant.id);
      this.restaurantStatuses.set(restaurant.id, schedules.length > 0);
    }
  }

  public async navigateToRestaurantMenu(restaurantId: number) {
    await this.restaurantsService.selectRestaurant(restaurantId)
  }

  public getRestaurant(): Restaurant[] {
    return this.restaurants
  }



  public getSuggestion(): Restaurant[] {
    return this.currentCustomerService.getSuggestions();
  }


  public format(data: string): string {
    if (!data) return data;
    data = data.toLowerCase();
    return data.charAt(0).toUpperCase() + data.slice(1);
  }

  public scrollDown() {
    const scrollAmount = window.innerHeight;
    window.scrollBy({
      top: scrollAmount,
      behavior: 'smooth'
    });
  }

  public isLogged() {
    return this.currentCustomerService.isLogged();
  }

  public isRestaurantOpened(restaurantId: number): boolean {
    return this.restaurantStatuses.get(restaurantId) ?? false;
  }

}
