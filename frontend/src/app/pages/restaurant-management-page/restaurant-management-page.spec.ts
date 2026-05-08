import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantManagementPage } from './restaurant-management-page';

describe('RestaurantManagementPage', () => {
  let component: RestaurantManagementPage;
  let fixture: ComponentFixture<RestaurantManagementPage>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantManagementPage]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantManagementPage);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
