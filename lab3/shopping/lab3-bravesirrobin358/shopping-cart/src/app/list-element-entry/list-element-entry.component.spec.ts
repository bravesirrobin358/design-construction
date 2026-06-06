import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ListElementEntryComponent } from './list-element-entry.component';

describe('ListElementEntryComponent', () => {
  let component: ListElementEntryComponent;
  let fixture: ComponentFixture<ListElementEntryComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListElementEntryComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ListElementEntryComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
