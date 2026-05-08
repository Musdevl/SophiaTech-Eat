import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EditDishPopUp } from './edit-dish-pop-up';

describe('EditDishPopUp', () => {
  let component: EditDishPopUp;
  let fixture: ComponentFixture<EditDishPopUp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EditDishPopUp]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EditDishPopUp);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
