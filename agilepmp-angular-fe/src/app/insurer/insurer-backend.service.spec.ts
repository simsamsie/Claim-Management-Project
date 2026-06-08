import { TestBed } from '@angular/core/testing';

import { InsurerBackendService } from './insurer-backend.service';

describe('InsurerBackendService', () => {
  let service: InsurerBackendService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(InsurerBackendService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
