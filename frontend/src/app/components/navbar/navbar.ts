import { Component, HostListener, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CurrentCustomerService } from '../../services/current-customer-service/current-customer-service';
import { Router } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';
import { RestaurantManagementService } from '../../services/restaurant-management-service/restaurant-management-service';
import { ProfilePopUp } from '../profile-pop-up/profile-pop-up';
import { SearchService } from '../../services/search-service/search-service';
import { Filter } from '../../models/filters/filter.model';
import { FilterPopUp } from '../filter-pop-up/filter-pop-up';
import { LoginPopUp } from '../login-pop-up/login-pop-up';


@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule, ProfilePopUp, FilterPopUp, LoginPopUp],
  templateUrl: './navbar.html',
  styleUrl: './navbar.scss',
})

export class Navbar implements OnInit {
  private cartCount: number = 0;
  public customerName: string = "";
  public ownerName: string = "";

  public showProfilePopup: boolean = false;

  //Search bar 
  protected userInput: string = "";
  isScrolled: boolean = false;

  filtersList: Filter[] = [];
  filtersOpened: boolean = false;

  @Input() context!: string;
  @Input() searchBar: boolean = false;
  @Input()
  loginPopupOpened: boolean = false;


  constructor(
    private currentCustomerService: CurrentCustomerService,
    private router: Router,
    private restaurantManagementService: RestaurantManagementService,
    private searchService: SearchService
  ) {
    this.currentCustomerService.cartCount$.subscribe((cartCount) => this.cartCount = cartCount);
    this.currentCustomerService.customerName$.subscribe((customerName) => this.customerName = customerName)
    this.restaurantManagementService.owner$.subscribe((owner) => this.ownerName = owner);
  }

  ngOnInit() {
    this.searchService.search(this.userInput);
    this.updateSearchBarPosition();
  }

  @HostListener('window:scroll', [])
  onWindowScroll() {
    this.updateSearchBarPosition();
  }

  updateSearchBarPosition() {
    const scrollPosition = window.pageYOffset || document.documentElement.scrollTop;
    const windowHeight = window.innerHeight;
    const startPosition = windowHeight * 0.55;
    const endPosition = 25;
    const maxScroll = startPosition - endPosition;
    let currentTop;

    if (scrollPosition >= maxScroll) {
      currentTop = endPosition;
    } else {
      const progress = scrollPosition / maxScroll;
      currentTop = 25 + startPosition - (startPosition - endPosition) * progress;
    }

    const searchBar = document.querySelector('.search-bar') as HTMLElement;
    if (searchBar) {
      searchBar.style.top = `${currentTop}px`;
      searchBar.style.transform = scrollPosition < maxScroll ? 'translateY(-50%)' : 'translateY(0)';
    }
  }


  public scrollDown() {
    const scrollAmount = window.innerHeight;
    window.scrollBy({
      top: scrollAmount,
      behavior: 'smooth'
    });
  }

  public getCartCount() {
    return this.cartCount;
  }

  public getCurrentUsername(): string {
    return this.customerName;
  }

  public getOwnerName(): string {
    return this.ownerName;
  }

  public isCustomerLoggedIn(): boolean {
    return this.currentCustomerService.isLogged();
  }

  public isOwnerLoggedIn() {
    return this.restaurantManagementService.isLooged();
  }

  public navigateToHome() {
    this.context = "customer";
    this.router.navigate(['/home']);
  }

  public navigateToCart() {
    this.router.navigate(['/cart']);
  }

  public openLoginPopup() {
    console.log("loggin pop up clicked")
    if (!this.isCustomerLoggedIn()) this.loginPopupOpened = true;
  }

  public closeLoginPopUp() {
    this.loginPopupOpened = false;
  }

  public openProfilePopup() {
    if (this.isCustomerLoggedIn() || this.isOwnerLoggedIn()) this.showProfilePopup = true;
  }

  public closeProfilePopup() {
    this.showProfilePopup = false;
  }

  public search() {
    this.scrollDown();
    this.searchService.search(this.userInput);
  }

  public toggleFilters() {
    this.filtersOpened = !this.filtersOpened;
  }

}
