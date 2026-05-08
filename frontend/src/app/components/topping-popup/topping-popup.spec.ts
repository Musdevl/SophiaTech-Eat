import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ToppingPopup } from './topping-popup';

describe('ToppingPopup', () => {
  let component: ToppingPopup;
  let fixture: ComponentFixture<ToppingPopup>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ToppingPopup]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ToppingPopup);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
