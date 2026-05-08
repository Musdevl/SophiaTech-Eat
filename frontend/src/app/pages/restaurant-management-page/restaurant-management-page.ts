import { Component } from '@angular/core';
import { Navbar } from '../../components/navbar/navbar';
import { RestaurantManagementService } from '../../services/restaurant-management-service/restaurant-management-service';
import { Restaurant } from '../../models/restaurants/restaurant.model';
import { Dish } from '../../models/restaurants/dish/dish.model';
import { NgFor, NgIf } from '@angular/common';
import { RestaurantDishesPopup } from '../../components/restaurant-dishes-popup/restaurant-dishes-popup';
import { RestaurantsService } from '../../services/restaurants-service/restaurants-service';
import { RestaurantManagementSearchBar } from "../../components/restaurant-management-search-bar/restaurant-management-search-bar";
import { LoginPopUp } from '../../components/login-pop-up/login-pop-up';
import { CreateRestaurantPopUp } from "../../components/create-restaurant-pop-up/create-restaurant-pop-up";
import { RestaurantDTO } from '../../models/restaurants/restaurantDTO.model';
import { PopUpService } from '../../services/pop-up/pop-up';

@Component({
  selector: 'app-restaurant-management-page',
  imports: [
    Navbar,
    NgFor,
    NgIf,
    RestaurantDishesPopup,
    RestaurantManagementSearchBar,
    LoginPopUp,
    CreateRestaurantPopUp
  ],
  templateUrl: './restaurant-management-page.html',
  styleUrl: './restaurant-management-page.scss',
})
export class RestaurantManagementPage {

  private owner: string = "Dorian Villard";
  private restaurants: Restaurant[] = [];
  private userInput: string = "";

  public opened: boolean = false;
  showDishesPopup: boolean = false;
  showCreateRestaurant: boolean = false;
  selectedRestaurant: Restaurant | null = null;
  restaurantDishes: Dish[] = [];


  constructor(
    private restaurantManagementService: RestaurantManagementService,
    private restaurantsService: RestaurantsService,
    private popupService: PopUpService
  ) {
    this.restaurantManagementService.owner$.subscribe((element) => {
      this.owner = element
      this.restaurants = this.restaurantManagementService.getRestaurants();
    });
  }

  public getUserName() {
    return this.owner;
  }

  public getRestaurants() {
    const search = this.userInput.toLocaleLowerCase();
    return this.restaurants.filter(element =>
      element.name.toLocaleLowerCase().includes(search)
    );
  }

  public async selectRestaurant(restaurant: Restaurant) {
    console.log('Restaurant Name:', restaurant.name);
    console.log('Restaurant ID:', restaurant.id);

    this.selectedRestaurant = restaurant;
    this.restaurantDishes = await this.restaurantsService.getRestaurantDishes(restaurant.id);
    this.showDishesPopup = true;
  }

  public closeDishesPopup() {
    this.showDishesPopup = false;
    this.selectedRestaurant = null;
    this.restaurantDishes = [];
  }

  public openPopUp() {
    this.opened = true;
  }

  public closePopUp() {
    this.opened = false;
  }

  public searchRestaurant(userInput: string) {
    this.userInput = userInput;
  }

  public showCreateRestaurantPopUp() {
    this.showCreateRestaurant = true;
  }

  public closeCreateRestaurantPopUp() {
    this.showCreateRestaurant = false;
  }

  public handleCreateRestaurant(restaurantData: RestaurantDTO) {
    // Appel HTTP POST
    this.restaurantsService.createRestaurant(restaurantData).subscribe({
      next: (createdRestaurant) => {
        console.log("Restaurant créé :", createdRestaurant);
        this.restaurants.push(createdRestaurant);
        this.closeCreateRestaurantPopUp();

        this.popupService.sendPopup({
          message: 'Création effectuée avec succès !',
          type: 'success',
          duration: 5000
        });
      },
      error: (err) => {
        console.error("Erreur lors de la création :", err);
        this.popupService.sendPopup({
          message: 'Une erreur est survenue lors de la création du restaurant!',
          type: 'error',
          duration: 5000
        });
      }
    });
  }

  public async reloadDishes() {
    if (this.selectedRestaurant) {
      this.restaurantDishes = await this.restaurantsService.getRestaurantDishes(this.selectedRestaurant.id);
    }
  }
}
