import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SurveyorFeesComponent } from './surveyor-fees.component';

describe('SurveyorFeesComponent', () => {
  let component: SurveyorFeesComponent;
  let fixture: ComponentFixture<SurveyorFeesComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ SurveyorFeesComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SurveyorFeesComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
