import { inject, Injectable } from '@angular/core';
import { Book, Author } from '../../model/book/book.component';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map, tap } from 'rxjs/operators';
const Url = 'http://localhost:8080/books-api/';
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

  private http: HttpClient = inject(HttpClient);
  public getBook(id: string): Observable<Book> {
    return this.http.get<Book>(Url + 'books/' + id);
  }
  public addBook(book: Book): Observable<Book> {
    return this.http.post<Book>(Url + 'books', book);
  }
  public addBookAuthor(id: number, author: Author): Observable<Author> {
    return this.http.post<Author>(Url + 'books/' + id + '/authors', author);
  }
  public getAuthorsNamed(firstName: string, lastName: string): Observable<any> {
    const options = {
      params: new HttpParams()
        .set('firstName', firstName)
        .set('lastName', lastName),
    };
    return this.http
      .get<any>(Url + 'authors', options)
      .pipe(
        map((response) =>
          response._embedded ? response._embedded.authors : undefined
        )
      );
  }
  public updateBookAuthors(bookId: number, authorId: number): Observable<any> {
    return this.http.patch(
      Url + 'books/' + bookId + '/authors/' + authorId,
      {}
    );
  }
}
