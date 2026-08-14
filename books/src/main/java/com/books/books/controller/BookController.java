package com.books.books.controller;

import com.books.books.model.Book;
import com.books.books.proxy.Cambio.CambioClient;
import com.books.books.proxy.Cambio.CambioDTO;
import com.books.books.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @Autowired
    private CambioClient cambioClient;

    @GetMapping
    public ResponseEntity<List<Book>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}/{currency}")
    public ResponseEntity<Book> getBook(@PathVariable("id") Long id, @PathVariable("currency") String currency) {
        int port = ServletUriComponentsBuilder.fromCurrentRequest().build().getPort();

        Book book = service.getBook(id);
        book.setPort("PORT: " + port);
        var cambio = cambioClient.converted(book.getPrice(), "USD", currency);
        book.setPrice(cambio.getBody().getConvertedValue());
        return ResponseEntity.ok(book);
    }

    @GetMapping("/listarCambios")
    public ResponseEntity<List<CambioDTO>> getCambios() {
        return cambioClient.listarrrr();
    }
}
