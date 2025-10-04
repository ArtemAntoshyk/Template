package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.HashMap;

@Controller
public class BookController {

    private BookStorage bookStorage;

    @Autowired
    public BookController(BookStorage bookStorage) {
        this.bookStorage = bookStorage;
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("book", new Book());
        return "addBook";
    }

    @PostMapping("/add")
    public String addBook(@ModelAttribute("book") Book book) {
        bookStorage.addBook(book);
        return "redirect:/all";
    }

    @GetMapping("/all")
    public String all(Model model) {
        HashMap<Integer, Book> books = bookStorage.getBookMap();
        model.addAttribute("books", books);
        return "allBooks";
    }

    @GetMapping("/details/{id}")
    public String details(@PathVariable("id") int index, Model model){
        Book book = bookStorage.getBook(index);
        model.addAttribute("book", book);
        return "details";
    }



}
