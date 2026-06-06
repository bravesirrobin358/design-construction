import { Component } from '@angular/core';
import { NgIf, NgFor } from '@angular/common';
import { ListElementEntryComponent } from "../list-element-entry/list-element-entry.component";

@Component({
  selector: 'app-list-item',
  standalone: true,
  imports: [NgIf, NgFor, ListElementEntryComponent],
  templateUrl: './list-item.component.html',
  styleUrl: './list-item.component.css'
})
export class ListItemComponent {
  itemlist: string[] = [];

  addToList(item: string){
    this.itemlist = [item, ...this.itemlist];
  }

  removeFromList(removedItem: number){
    this.itemlist.splice(removedItem, 1);
  }
  
}
