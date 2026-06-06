import { Component } from '@angular/core';
import { FormsComponent } from '../react-form/forms/forms.component';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [FormsComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css',
})
export class HomeComponent {}
