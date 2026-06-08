import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ViewUpdateSurveyComponent } from './view-update-survey.component';

describe('ViewUpdateSurveyComponent', () => {
  let component: ViewUpdateSurveyComponent;
  let fixture: ComponentFixture<ViewUpdateSurveyComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ViewUpdateSurveyComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ViewUpdateSurveyComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
