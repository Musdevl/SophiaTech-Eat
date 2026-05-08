import { Injectable } from '@angular/core';
import { Restaurant } from '../../models/restaurants/restaurant.model';
import { BehaviorSubject, firstValueFrom } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { EMPTY_RESTAURANT } from '../../mocks/restaurant.mock';

@Injectable({
  providedIn: 'root',
})
export class RestaurantManagementService {

  private restaurants: Restaurant[] = []
  public owner$: BehaviorSubject<string> = new BehaviorSubject<string>("None");
  public selectedRestaurant$: BehaviorSubject<Restaurant> = new BehaviorSubject<Restaurant>(EMPTY_RESTAURANT);
  private logged: boolean = false;

  constructor(private httpClient: HttpClient) { }

  public async setRestaurantOwner(restaurantOwner: string): Promise<void> {
    this.restaurants = await this.fetchRestaurant(restaurantOwner);
    this.owner$.next(restaurantOwner);
    this.logged = true;
  }

  public async fetchRestaurant(restaurantId: string): Promise<Restaurant[]> {
    const url = `http://localhost:8080/restaurants/owner/${restaurantId}/restaurants`;
    const response = await firstValueFrom(
      this.httpClient.get<{ restaurants: Restaurant[] }>(url)
    );
    return response.restaurants;
  }

  public getRestaurants() {
    return this.restaurants;
  }

  public selectRestaurantForManagement(restaurantId: number) {
    console.log("[Restaurant Management Service] - Restarant Management Selection")
    const restaurant: Restaurant | undefined = this.restaurants.find((element) => element.id === restaurantId);
    if (restaurant) {
      console.log("[Restaurant Management Service] - Restaurant Successfully Selected")
      this.selectedRestaurant$.next(restaurant);
    }
    else {
      console.log("[Restaurant Management Service] - Invalid Restaurant Id");
    }
  }

  public isLooged() {
    return this.logged;
  }

  public logOut() {
    this.logged = false;
  }

}
