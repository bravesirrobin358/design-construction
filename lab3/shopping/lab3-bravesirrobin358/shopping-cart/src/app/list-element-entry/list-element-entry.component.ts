import { Component, input, Output, EventEmitter } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { NgFor, NgIf } from '@angular/common';

@Component({
  selector: 'app-list-element-entry',
  standalone: true,
  imports: [FormsModule, NgIf, NgFor],
  templateUrl: './list-element-entry.component.html',
  styleUrl: './list-element-entry.component.css'
})
export class ListElementEntryComponent {
  entryData: string = "";
  @Output() fireCreate: EventEmitter<string> = new EventEmitter();
  onSubmit(newItem: NgForm): void{
    this.entryData = newItem.value.data;
  }
  addItem(): void{
    this.fireCreate.emit(this.entryData);
  }
  
}
