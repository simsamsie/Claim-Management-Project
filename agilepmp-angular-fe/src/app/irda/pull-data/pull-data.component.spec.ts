import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PullDataComponent } from './pull-data.component';

describe('PullDataComponent', () => {
  let component: PullDataComponent;
  let fixture: ComponentFixture<PullDataComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ PullDataComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PullDataComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
