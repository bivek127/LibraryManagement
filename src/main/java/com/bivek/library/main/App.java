package com.bivek.library.main;

import com.bivek.library.controller.LibraryController;
import com.bivek.library.model.Book;

public class App {
    public static void main(String[] args) {
        LibraryController controller = new LibraryController();

        controller.addBook(new Book(1, "The Alchemist", "Paulo Coelho"));
        controller.addBook(new Book(2, "1984", "George Orwell"));
        controller.showAllBooks();
    }
}