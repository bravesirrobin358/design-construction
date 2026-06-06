import { Injectable } from '@angular/core';
import { Form } from '../model/form';

@Injectable({
  providedIn: 'root',
})
export class FormsService {
  private forms = [
    new Form('John', 'Smith', '6137111111', 'Knowsnothing@gmail.com'),
    new Form(
      'Shrek',
      'The Ogre',
      '9524790125',
      'FairyTaleCreaturesShouldNotHaveEmail@gmail.com'
    ),
  ];

  public getForms(): Form[] {
    // tslint:disable-next-line:radix
    return <Form[]>this.forms;
  }

  public addForm(b: Form): void {
    this.forms.push(b);
  }
}
