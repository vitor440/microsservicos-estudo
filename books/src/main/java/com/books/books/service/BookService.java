package com.books.books.service;

import com.books.books.model.Book;
import com.books.books.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    public List<Book> listar() {
        return repository.findAll();
    }

    public Book getBook(Long id) {
       return repository.findById(id)
               .orElseThrow(() -> new RuntimeException("Erro"));
    }
}
