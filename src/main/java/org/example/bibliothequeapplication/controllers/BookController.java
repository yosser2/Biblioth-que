package org.example.bibliothequeapplication.controllers;

import org.example.bibliothequeapplication.entities.Book;
import org.example.bibliothequeapplication.iservices.IBookService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/books")
public class BookController {
    private IBookService iBookService;

    @GetMapping("/all")
    public List<Book> getAllBooks(){
        return iBookService.getAllBooks();
    }

    @PostMapping("/create")
    public Book createBook(@RequestBody Book book) {
        return iBookService.createBook(book);
    }

    @PutMapping("/update/{id}")
    public Book updateBookById(@PathVariable Long id, @RequestBody Book book) {
        return iBookService.updateBookById(id, book);
    }

    @GetMapping("/get/{id}")
    public Book getBookById(@PathVariable Long id) {
        return iBookService.getBookById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBookById(@PathVariable Long id) {
        return iBookService.deleteBookById(id);
    }
}
