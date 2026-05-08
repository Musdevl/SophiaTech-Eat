import { Component, EventEmitter, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-restaurant-management-search-bar',
  imports: [FormsModule],
  templateUrl: './restaurant-management-search-bar.html',
  styleUrl: './restaurant-management-search-bar.scss',
})
export class RestaurantManagementSearchBar {

  protected userInput: string = "";
  @Output()
  searchRestaurant: EventEmitter<string> = new EventEmitter<string>();

  @Output()
  addRestaurant: EventEmitter<boolean> = new EventEmitter<boolean>();

  public search() {
    console.log("User is looking for... ", this.userInput);
    this.searchRestaurant.emit(this.userInput);
  }

  public createRestaurant() {
    this.addRestaurant.emit();
  }

}
