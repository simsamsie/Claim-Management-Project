/// <reference types="jasmine" />
import { TestBed } from '@angular/core/testing';

import { InsuranceCompanyBackendService } from './insurance-company-backend.service';

describe('InsuranceCompanyBackendService', () => {
  let service: InsuranceCompanyBackendService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(InsuranceCompanyBackendService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
