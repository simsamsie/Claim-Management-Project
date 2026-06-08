import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FetchReportComponent } from './fetch-report.component';

describe('FetchReportComponent', () => {
  let component: FetchReportComponent;
  let fixture: ComponentFixture<FetchReportComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ FetchReportComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(FetchReportComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
