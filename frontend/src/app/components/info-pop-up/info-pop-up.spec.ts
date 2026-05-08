import { ComponentFixture, TestBed } from '@angular/core/testing';

import { InfoPopUp } from './info-pop-up';

describe('InfoPopUp', () => {
  let component: InfoPopUp;
  let fixture: ComponentFixture<InfoPopUp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [InfoPopUp]
    })
    .compileComponents();

    fixture = TestBed.createComponent(InfoPopUp);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
