package com.cdac.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cdac.entity.Book;
import com.cdac.service.BookService;

@Controller
public class BookController {

    @Autowired
    private BookService service;

    @GetMapping("/addBook")
    public String addBookPage(Model model) {

        model.addAttribute("book", new Book());

        return "add-book";
    }

    @PostMapping("/saveBook")
    public String saveBook(@ModelAttribute Book book) {

        service.saveBook(book);

        return "redirect:/dashboard";
    }
    
    @GetMapping("/viewBooks")
    public String viewBooks(Model model) {

        List<Book> books = service.getAllBooks();

        model.addAttribute("books", books);

        return "view-books";
    }
    
    @GetMapping("/editBook/{id}")
    public String editBook(@PathVariable Long id, Model model) {

        Book book = service.getBookById(id);

        model.addAttribute("book", book);

        return "edit-book";
    }

    @PostMapping("/updateBook")
    public String updateBook(@ModelAttribute Book book) {

        service.updateBook(book);

        return "redirect:/viewBooks";
    }

    @GetMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable Long id) {

        service.deleteBook(id);

        return "redirect:/viewBooks";
    }

}