import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProfilePopUp } from './profile-pop-up';

describe('ProfilePopUp', () => {
  let component: ProfilePopUp;
  let fixture: ComponentFixture<ProfilePopUp>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProfilePopUp]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProfilePopUp);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
