import { Component } from '@angular/core';
import { DecimalPipe } from '@angular/common';

@Component({
  selector: 'app-temp-converter',
  standalone: true,
  imports: [DecimalPipe],
  templateUrl: './temp-converter.component.html',
  styleUrl: './temp-converter.component.css'
})
export class TempConverterComponent {
  celsiusValue = 0;
  fahrenheitValue = 0;

  convertCelsius(value: string): void {
    this.celsiusValue = Number(value);
    this.fahrenheitValue = ((this.celsiusValue * 9) / 5 ) + 32;
    console.log(this.fahrenheitValue);
  }

  convertFahrenheit(value: string): void {
    this.fahrenheitValue = Number(value);
    this.celsiusValue = ((this.fahrenheitValue - 32) * 5 ) / 9;
    console.log(this.celsiusValue);
  }
}
