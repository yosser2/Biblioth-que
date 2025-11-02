package org.example.bibliotheque.iservices;

import org.example.bibliotheque.entities.Author;
import java.util.List;

public interface IAuthorService {

    Author createAuthor(Author author);

    List<Author> getAuthors();

    Author updateAuthorById(Author author, Long id);

    void deleteAuthorById(Long id);

    Author findByName(String name);

    Author getAuthorWithBooks(Long id);
}
