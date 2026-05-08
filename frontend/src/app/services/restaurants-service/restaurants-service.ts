import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, firstValueFrom } from 'rxjs';
import { Restaurant } from '../../models/restaurants/restaurant.model';
import { EMPTY_RESTAURANT } from '../../mocks/restaurant.mock';
import { Dish } from '../../models/restaurants/dish/dish.model';
import { Schedule } from '../../models/restaurants/schedule.model';
import { RestaurantDTO } from '../../models/restaurants/restaurantDTO.model';
import {Router} from '@angular/router';
import {PopUpService} from '../pop-up/pop-up';

@Injectable({
  providedIn: 'root',
})
export class RestaurantsService {
  public restaurants$: BehaviorSubject<Restaurant[]> = new BehaviorSubject<Restaurant[]>([]);

  public selectedRestaurant$: BehaviorSubject<Restaurant> = new BehaviorSubject<Restaurant>(EMPTY_RESTAURANT);

  private locations: string[] = [];

  private selectedRestaurantOpened: boolean = false;

  constructor(private httpClient: HttpClient, private router:Router, private popUpService:PopUpService) { }

  public async getRestaurants(filtersJSON: any): Promise<Restaurant[]> {
    console.log("[Restaurant Service] - Fetching restaurants")
    console.log("[Restaurant Service] - Filters applied : ", filtersJSON)
    const response = await firstValueFrom(
      this.httpClient.post<{ restaurants: Restaurant[] }>(
        "http://localhost:8080/restaurants",
        filtersJSON,
        {
          headers: {
            'Content-Type': 'application/json'
          }
        }
      )
    );

    return response.restaurants;
  }

  public isSelcetedRestaurantOpened() {
    return this.selectedRestaurantOpened;
  }

  public async selectRestaurant(restaurantId: number): Promise<void> {
    console.log("[RestaurantService] - Restaurant Selection");
    const restaurant: Restaurant | undefined = this.restaurants$.value.find((element) => element.id === restaurantId)
    if (restaurant) {
      console.log("[Restaurant Service] - Restaurant selected : ", restaurantId);
      this.selectedRestaurant$.next(restaurant);
      this.selectedRestaurantOpened = (await this.getToDayRestaurantSchedules(restaurant.id)).length > 0;
      await this.router.navigate(['/restaurant']);
    } else {
      console.log("[Restaurant Service] - Invalid Restaurant id")
      this.popUpService.sendPopup({
        message: "Erreur lors du chargement du menu",
        type: "error",
        duration: 4000
      })
    }
  }

  public setRestaurants(restaurants: Restaurant[]) {
    this.restaurants$.next(restaurants);
  }
  public async getRestaurantLocations(): Promise<string[]> {
    if (this.locations.length === 0) {
      const response = await firstValueFrom(
        this.httpClient.get<{ locations: string[] }>("http://localhost:8080/restaurants/locations")
      );
      this.locations = response.locations;
    }
    return this.locations;
  }

  public async getRestaurantSchedules(restaurantId: number): Promise<Schedule[]> {
    const url = `http://localhost:8080/restaurants/${restaurantId}/schedules`;
    const response = await firstValueFrom(
      this.httpClient.get<{ schedules: Schedule[] }>(url)
    );
    return response.schedules;
  }

  public async getRestaurantDishes(restaurantId: number): Promise<Dish[]> {
    const url = `http://localhost:8080/restaurants/${restaurantId}/dishes`;
    const response = await firstValueFrom(
      this.httpClient.get<{ dishes: Dish[] }>(url)
    );
    return response.dishes;
  }

  public getSelectedRestaurantId(): number {
    return this.selectedRestaurant$.value.id;
  }

  public createRestaurant(restaurantDTO: RestaurantDTO) {
    console.log("[Restaurant Service] - Restaurant creation...")
    return this.httpClient.post<Restaurant>(
      'http://localhost:8080/restaurants/create',
      restaurantDTO,
    );
  }

  public async getToDayRestaurantSchedules(restaurantId: number) {
    const schedules: Schedule[] = await this.getRestaurantSchedules(restaurantId)
    const toDayNumber: number = new Date().getDay();
    return schedules.filter((schedule) => this.getDayNumber(schedule.dayOfWeek) == toDayNumber);
  }

  private getDayNumber(dayName: string): number {
    const days: { [key: string]: number } = {
      'SUNDAY': 0,
      'MONDAY': 1,
      'TUESDAY': 2,
      'WEDNESDAY': 3,
      'THURSDAY': 4,
      'FRIDAY': 5,
      'SATURDAY': 6,
    };
    return days[dayName.toUpperCase()] ?? -1;
  }

}
