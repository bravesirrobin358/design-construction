import { Component, inject, OnInit, OnDestroy } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Book } from '../model/book/book.component';
import { BooksService } from '../service/books/books.component';
import { AuthornamesPipe } from '../../pipes/authornames.pipe';
import { NgIf, NgFor } from '@angular/common';
import {Subscription} from "rxjs";

@Component({
  selector: 'app-book',
  templateUrl: './book.component.html',
  styleUrls: ['./book.component.css'],
  standalone: true,
  imports: [NgIf, AuthornamesPipe, NgFor],
})
export class BookComponent implements OnInit {
  selectedBook!: Book[];
  private route: ActivatedRoute = inject(ActivatedRoute);
  private booksService: BooksService = inject(BooksService);

  ngOnInit(): void {
    this.route.params.subscribe((params) => {
      this.selectedBook = this.booksService.getBooks();
    });
  }
}


selector: 'app-book',
templateUrl: './book.component.html',
styleUrls: ['./book.component.css'],
standalone: true,
imports: [NgIf, AuthornamesPipe]
})
export class BookComponent implements OnInit, OnDestroy {
selectedBook!: Book | null;
private subscription!: Subscription;
private route: ActivatedRoute = inject(ActivatedRoute);
private booksService: BooksService = inject(BooksService);
ngOnInit(): void {
this.route.params.subscribe(params => {
const id = params['id'];
this.subscription = this.booksService.getBook(id).subscribe({
next: (data: Book) => {
this.selectedBook = data;
},
error: (_: any) => {
this.selectedBook = null;
}
});
});
}
ngOnDestroy(): void {
this.subscription.unsubscribe();
}
}