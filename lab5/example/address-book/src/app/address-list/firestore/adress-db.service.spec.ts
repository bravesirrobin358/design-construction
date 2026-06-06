import { TestBed } from '@angular/core/testing';

import { AddressDbService } from './adress-db.service';

describe('AdressDbService', () => {
  let service: AddressDbService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AddressDbService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
