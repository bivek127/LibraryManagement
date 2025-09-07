package com.bivek.library.controller;

import com.bivek.library.model.Book;
import com.bivek.library.view.LibraryView;

import java.util.ArrayList;
import java.util.List;

public class LibraryController {
    private List<Book> books = new ArrayList<>();
    private LibraryView view = new LibraryView();

    public void addBook(Book book) {
        books.add(book);
        view.showMessage("Book added: " + book.getTitle());
    }

    public void showAllBooks() {
        view.displayBooks(books);
    }
}
