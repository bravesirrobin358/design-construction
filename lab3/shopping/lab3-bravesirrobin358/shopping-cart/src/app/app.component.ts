import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { ListElementEntryComponent } from "./list-element-entry/list-element-entry.component";
import { ListItemComponent } from "./list-item/list-item.component";

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, ListElementEntryComponent, ListItemComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'shopping-cart';
}
