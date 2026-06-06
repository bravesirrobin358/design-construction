import { Injectable } from '@angular/core';
import { Book, Author } from '../../model/book/book.component';

@Injectable({
  providedIn: 'root',
})
export class BooksService {
  private books = [
    new Book(
      1001,
      'Tech',
      'Introduction to Angular',
      50.25,
      [new Author('Bob', 'T')],
      2017
    ),
    new Book(
      1002,
      'Tech',
      'Angular Advanced Concepts',
      125.95,
      [new Author('Zorb', 'Tar')],
      2019
    ),
    new Book(
      1003,
      'Kids',
      'A Fantastic Story',
      12.25,
      [new Author('Jane', 'C'), new Author('Tala', 'Tolo')],
      2009
    ),
    new Book(
      1004,
      'Cook',
      'The Best Shawarmas',
      18.99,
      [new Author('Chef', 'Z')],
      1978
    ),
    new Book(
      1005,
      'Tech',
      'Angular Demystified',
      210.5,
      [new Author('Zorb', 'Tar')],
      2020
    ),
  ];

  public getBooks(): Book[] {
    // tslint:disable-next-line:radix
    return <Book[]>this.books;
  }

  public addBook(b: Book): void {
    this.books.push(b);
  }
}
