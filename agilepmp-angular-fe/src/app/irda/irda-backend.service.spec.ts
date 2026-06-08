import { TestBed } from '@angular/core/testing';

import { IrdaBackendService } from './irda-backend.service';

describe('IrdaBackendService', () => {
  let service: IrdaBackendService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(IrdaBackendService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
