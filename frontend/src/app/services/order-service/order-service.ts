import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { EMPTY_ORDER_DTO } from '../../mocks/order.mock';
import { OrderDTO } from '../../models/orders/orderDTO.model';
import { HttpClient } from '@angular/common/http';
import { PopUpService } from '../pop-up/pop-up';
import { CurrentCustomerService } from '../current-customer-service/current-customer-service';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class OrderService {

  public orderDTO$: BehaviorSubject<OrderDTO> = new BehaviorSubject<OrderDTO>(EMPTY_ORDER_DTO);

  constructor(private httpClient: HttpClient, private router: Router, private popupService: PopUpService, private currentCustomerService: CurrentCustomerService) { }

  public setOrder(order: OrderDTO) {
    this.orderDTO$.next(order);
  }

  public placeOrder(order: OrderDTO): void {
    console.log("[Order Service] - Placing order ");
    this.httpClient.post(
      "http://localhost:8080/orders",
      order,
      {
        headers: { 'Content-Type': 'application/json' },
        observe: 'response',
        responseType: 'text'
      }
    ).subscribe({
      next: (response) => {
        if (response.status === 201) {
          console.log('[Order Service] - Order created with success');
          this.popupService.sendPopup({
            message: 'Order placed !',
            type: 'success',
            duration: 4000
          });
          this.currentCustomerService.orderPlaced();
          this.router.navigate(['/home'])
        }
      },
      error: (err) => {
        console.error('[Order Service] - Order creation failed:', err);
        this.popupService.sendPopup({
          message: 'Order creation Failed ...',
          type: 'error',
          duration: 4000
        });
      }
    });
  }
}
