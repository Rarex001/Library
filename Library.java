package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Library {
    public int bookcount = 0;
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public int getBookcount() { return books.size(); }
    public void setBookcount(int bookcount) { this.bookcount = bookcount; }

    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    public void printBooks() {
        for(Book book: books) {
            System.out.println(book);
        }
    }

    public void printBooksByTitle(String title) {
        for(Book book: books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase()))
                System.out.println(book);
        }
    }

    public void removeBookByTitle(String title) {
        for(Book book: books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                books.remove(book);
                break;
            }
        }
    }


}
