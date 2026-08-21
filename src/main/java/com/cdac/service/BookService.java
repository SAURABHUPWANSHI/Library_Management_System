package com.cdac.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdac.entity.Book;
import com.cdac.repository.BookRepository;

@Service
public class BookService {

    @Autowired
   private BookRepository repo;

    public void saveBook(Book book) {
        repo.save(book);
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }
    
    public Book getBookById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void updateBook(Book book) {
        repo.save(book);
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }
}
