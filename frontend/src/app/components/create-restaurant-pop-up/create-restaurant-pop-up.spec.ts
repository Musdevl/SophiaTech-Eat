import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreateRestaurantPopUp } from './create-restaurant-pop-up';

describe('CreateRestaurantPopUp', () => {
  let component: CreateRestaurantPopUp;
  let fixture: ComponentFixture<CreateRestaurantPopUp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreateRestaurantPopUp]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CreateRestaurantPopUp);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
