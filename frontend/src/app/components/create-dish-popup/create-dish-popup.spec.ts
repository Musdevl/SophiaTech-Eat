import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreateDishPopup } from './create-dish-popup';

describe('CreateDishPopup', () => {
  let component: CreateDishPopup;
  let fixture: ComponentFixture<CreateDishPopup>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreateDishPopup]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CreateDishPopup);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
