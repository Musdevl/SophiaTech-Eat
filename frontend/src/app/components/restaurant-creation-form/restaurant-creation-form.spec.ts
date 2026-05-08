import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddRestaurantPage } from './restaurant-creation-form';

describe('RestaurantCreationForm', () => {
  let component: AddRestaurantPage;
  let fixture: ComponentFixture<AddRestaurantPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddRestaurantPage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddRestaurantPage);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
