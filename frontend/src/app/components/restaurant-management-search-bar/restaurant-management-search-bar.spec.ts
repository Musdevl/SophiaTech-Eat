import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RestaurantManagementSearchBar } from './restaurant-management-search-bar';

describe('RestaurantManagementSearchBar', () => {
  let component: RestaurantManagementSearchBar;
  let fixture: ComponentFixture<RestaurantManagementSearchBar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RestaurantManagementSearchBar]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RestaurantManagementSearchBar);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
