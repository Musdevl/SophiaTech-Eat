import { Component, EventEmitter, Input, Output } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { Dish } from '../../models/restaurants/dish/dish.model';
import { Topping } from '../../models/restaurants/dish/topping.model';

@Component({
  selector: 'app-topping-popup',
  standalone: true,
  imports: [NgFor, NgIf],
  templateUrl: './topping-popup.html',
  styleUrls: ['./topping-popup.scss']
})

export class ToppingPopup {
  @Input() dish: Dish | null = null;
  @Input() visible: boolean = false;
  @Output() onConfirm = new EventEmitter<Topping[]>();
  @Output() onClose = new EventEmitter<void>();

  selectedToppings: Topping[] = [];

  toggleTopping(topping: Topping) {
    const index = this.selectedToppings.findIndex(t => t.name === topping.name);
    if (index >= 0) {
      this.selectedToppings.splice(index, 1);
    } else {
      this.selectedToppings.push(topping);
    }
  }

  isSelected(topping: Topping): boolean {
    return this.selectedToppings.some(t => t.name === topping.name);
  }

  confirm() {
    this.onConfirm.emit(this.selectedToppings);
    this.selectedToppings = [];
  }

  close() {
    this.selectedToppings = [];
    this.onClose.emit();
  }
}
