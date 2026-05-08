import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FilterPopUp } from './filter-pop-up';

describe('FilterPopUp', () => {
  let component: FilterPopUp;
  let fixture: ComponentFixture<FilterPopUp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FilterPopUp]
    })
    .compileComponents();

    fixture = TestBed.createComponent(FilterPopUp);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
