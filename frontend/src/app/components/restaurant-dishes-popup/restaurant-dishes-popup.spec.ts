import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantDishesPopup } from './restaurant-dishes-popup';

describe('RestaurantDishesPopup', () => {
  let component: RestaurantDishesPopup;
  let fixture: ComponentFixture<RestaurantDishesPopup>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantDishesPopup]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantDishesPopup);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
