import { Pipe, PipeTransform } from '@angular/core';
import { Form } from '../react-form/model/form';

@Pipe({
  name: 'usernames',
  standalone: true,
})
export class UsernamesPipe implements PipeTransform {
  transform(value: Form[] | undefined): string {
    if (value === undefined) return '';
    return value
      .map((user) => `${user.firstname}, ${user.lastname}`)
      .join(' <b>and</b> ');
  }
}
