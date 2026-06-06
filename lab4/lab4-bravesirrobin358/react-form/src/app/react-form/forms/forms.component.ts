import { Component, inject, OnInit } from '@angular/core';
import { Form } from '../model/form';
import { FormsService } from '../service/forms.service';
import { NgFor, NgIf } from '@angular/common';
import { UsernamesPipe } from '../../pipes/usernames.pipe';

@Component({
  selector: 'app-forms',
  templateUrl: './forms.component.html',
  styleUrls: ['./forms.component.css'],
  standalone: true,
  imports: [NgIf, UsernamesPipe, NgFor],
})
export class FormsComponent implements OnInit {
  Forms!: Form[];
  private formsService: FormsService = inject(FormsService);

  ngOnInit(): void {
    this.Forms = this.formsService.getForms();
  }
}
