import { TestBed } from '@angular/core/testing';

import { SurveyorBackendService } from './surveyor-backend.service';

describe('SurveyorBackendService', () => {
  let service: SurveyorBackendService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(SurveyorBackendService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
