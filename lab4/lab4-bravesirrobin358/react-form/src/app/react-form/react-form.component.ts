import { Component, inject } from '@angular/core';
import {
  AbstractControl,
  FormArray,
  FormBuilder,
  FormControl,
  Validators,
  FormsModule,
  ReactiveFormsModule,
} from '@angular/forms';
import { Form } from './model/form';
import { FormsService } from './service/forms.service';
import { NgFor } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-react-form',
  templateUrl: './react-form.component.html',
  styleUrls: ['./react-form.component.css'],
  standalone: true,
  imports: [FormsModule, ReactiveFormsModule, NgFor],
})
export class ReactFormComponent {
  private router: Router = inject(Router);
  private builder: FormBuilder = inject(FormBuilder);
  private formsService: FormsService = inject(FormsService);
  UserForm = this.builder.group({
    fn: ['', [Validators.required]],
    ln: ['', [Validators.required]],
    phonenumber: ['', Validators.pattern('[1-9]\\d\\d[1-9]\\d\\d\\d\\d\\d\\d')],
    email: ['', [Validators.email]],
  });
  get fn(): AbstractControl<string> {
    return <AbstractControl>this.UserForm.get('fn');
  }
  get ln(): AbstractControl<string> {
    return <AbstractControl>this.UserForm.get('ln');
  }
  get phonenumber(): AbstractControl<string> {
    return <AbstractControl>this.UserForm.get('phonenumber');
  }
  get email(): AbstractControl<string> {
    return <AbstractControl>this.UserForm.get('email');
  }
  getbuilder(): FormBuilder {
    return this.builder;
  }
  getformsService(): FormsService {
    return this.formsService;
  }
  onSubmit(): void {
    const form = new Form(
      <string>this.UserForm.value.fn,
      <string>this.UserForm.value.ln,
      <string>this.UserForm.value.phonenumber,
      <string>this.UserForm.value.email
    );
    this.formsService.addForm(form);
    this.UserForm.reset();
    this.router.navigate(['/home']).then(() => {});
  }
}
