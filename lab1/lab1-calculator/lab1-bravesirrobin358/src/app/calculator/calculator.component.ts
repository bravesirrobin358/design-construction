import { Component } from '@angular/core';
import { DecimalPipe } from '@angular/common';

@Component({
  selector: 'app-calculator',
  standalone: true,
  imports: [DecimalPipe],
  templateUrl: './calculator.component.html',
  styleUrl: './calculator.component.css'
})
export class CalculatorComponent {
  fnVal = 0;
  snVal = 0;
  resVal = 0;

  add(fnStr: string, snStr: string): void {
    this.resVal = Number(fnStr) + Number(snStr);
  }

  sub(fnStr: string, snStr: string): void {
    this.resVal = Number(fnStr) - Number(snStr);
  }

  mul(fnStr: string, snStr: string): void {
    this.resVal = Number(fnStr) * Number(snStr);
  }

  div(fnStr: string, snStr: string): void {
    this.resVal = Number(fnStr) / Number(snStr);
  }
}
