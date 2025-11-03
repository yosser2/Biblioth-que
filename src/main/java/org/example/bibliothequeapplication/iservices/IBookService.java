package org.example.bibliothequeapplication.iservices;

import org.example.bibliothequeapplication.entities.Book;
import java.util.List;

public interface IBookService {
    Book createBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book updateBookById(Long id, Book book);
    String deleteBookById(Long id);
}
