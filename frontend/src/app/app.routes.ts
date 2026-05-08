import { Routes } from '@angular/router';
import { HomePage } from './pages/home-page/home-page';
import { RestaurantPage } from './pages/restaurant-page/restaurant-page';
import { CartPage } from './pages/cart-page/cart-page';
import { PayPage } from './pages/pay-page/pay-page';
import { RestaurantManagementPage } from './pages/restaurant-management-page/restaurant-management-page';
import { DishPage } from './pages/dish-page/dish-page';

export const routes: Routes = [
  { path: '', component: HomePage },
  { path: 'home', component: HomePage },
  { path: 'restaurant', component: RestaurantPage },
  { path: 'cart', component: CartPage },
  { path: 'payment', component: PayPage },
  { path: 'manage', component: RestaurantManagementPage },
  { path: 'dish', component: DishPage },
  { path: '**', component: HomePage }

];
