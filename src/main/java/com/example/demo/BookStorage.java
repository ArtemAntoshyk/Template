package com.example.demo;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;

@Component
public class BookStorage {
    private ArrayList<Book> books = new ArrayList<Book>();
    public void addBook(Book book) {
        books.add(book);
    }
    public ArrayList<Book> getBooks() {
        return books;
    }
    public Book getBook(int index) {
        return books.get(index);
    }

    public HashMap<Integer, Book> getBookMap() {
        HashMap<Integer, Book> booksMap = new HashMap<>();
        for (int i = 0; i < books.size(); i++) {
            booksMap.put(i, books.get(i));
        }
        return booksMap;
    }
}
