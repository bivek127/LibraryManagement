package com.bivek.library.view;

import com.bivek.library.model.Book;
import java.util.List;

public class LibraryView {
    public void displayBooks(List<Book> books) {
        System.out.println("Library Book List:");
        for (Book book : books) {
            System.out.println(book.getId() + ": " + book.getTitle() + " by " + book.getAuthor());
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
