import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ReactFormComponent } from './react-form.component';
import { By } from '@angular/platform-browser';
import { Validators } from '@angular/forms';
import { Form } from './model/form';

describe('ReactFormComponent', () => {
  let component: ReactFormComponent;
  let fixture: ComponentFixture<ReactFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ReactFormComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(ReactFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should add an user form to the list', () => {
    component.UserForm = component.getbuilder().group({
      fn: ['yes', [Validators.required]],
      ln: ['no', [Validators.required]],
      phonenumber: [
        '9998887777',
        Validators.pattern('[1-9]\\d\\d[1-9]\\d\\d\\d\\d\\d\\d'),
      ],
      email: ['yes.no@gmail.com', [Validators.email]],
    });
    const form = new Form(
      <string>component.UserForm.value.fn,
      <string>component.UserForm.value.ln,
      <string>component.UserForm.value.phonenumber,
      <string>component.UserForm.value.email
    );
    component.getformsService().addForm(form);
    expect(component.getformsService().getForms()[2]).toEqual(
      new Form('yes', 'no', '9998887777', 'yes.no@gmail.com')
    );
  });
});
