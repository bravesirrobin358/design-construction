import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ListItemComponent } from './list-item.component';
import { ListElementEntryComponent } from '../list-element-entry/list-element-entry.component';
import { By } from '@angular/platform-browser';

describe('ListItemComponent', () => {
  let component: ListItemComponent;
  let fixture: ComponentFixture<ListItemComponent>;
  let entry_component: ListElementEntryComponent;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListItemComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ListItemComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should add an item to the shopping list', () => {
    const itemEntry = fixture.debugElement.query(By.directive(ListElementEntryComponent)).componentInstance;
    itemEntry.entryData = "Paper";
    component.itemlist = [];
    itemEntry.addItem();
    expect(component.itemlist[0]).toEqual("Paper");
  });

  it('should remove items from the shopping list', () => {
    component.itemlist = ["Tacos", "Cat Food"];
    component.removeFromList(1);
    expect(component.itemlist).toEqual(["Tacos"]);
  });
});
