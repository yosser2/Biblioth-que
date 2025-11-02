package org.example.bibliotheque.controller;

import org.example.bibliotheque.entities.Author;
import org.example.bibliotheque.iservices.IAuthorService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Author")
public class AuthorController {

    private final IAuthorService iAuthorService;

    public AuthorController(IAuthorService iAuthorService) {
        this.iAuthorService = iAuthorService;
    }

    @PostMapping("/create")
    public Author saveNew(@RequestBody Author author) {
        return iAuthorService.createAuthor(author);
    }

    @PutMapping("/update/{id}")
    public Author updateById(@RequestBody Author author, @PathVariable("id") Long id) {
        return iAuthorService.updateAuthorById(author, id);
    }

    @GetMapping("/all")
    public List<Author> getAllAuthors() {
        return iAuthorService.getAuthors();
    }

    @GetMapping("/get/{id}")
    public Author getAuthorById(@PathVariable Long id) {
        return iAuthorService.getAuthorWithBooks(id);  // Retourne avec livres
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAuthorById(@PathVariable("id") Long id) {
        iAuthorService.deleteAuthorById(id);
    }

    @GetMapping("/name/{name}")
    public Author getAuthorByName(@PathVariable("name") String name) {
        return iAuthorService.findByName(name);
    }

    // NOUVEL ENDPOINT : Spécifique pour voir les livres d'un auteur
    @GetMapping("/{id}/books")
    public List<Map<String, Object>> getAuthorBooks(@PathVariable Long id) {
        Author author = iAuthorService.getAuthorWithBooks(id);

        return author.getBooks().stream()
                .map(book -> {
                    Map<String, Object> bookMap = new HashMap<>();
                    bookMap.put("id", book.getId());
                    bookMap.put("title", book.getTitle());
                    bookMap.put("isbn", book.getIsbn());
                    bookMap.put("publicationYear", book.getPublicationYear());
                    bookMap.put("totalCopies", book.getTotalCopies());
                    bookMap.put("availableCopies", book.getAvailableCopies());
                    return bookMap;
                })
                .toList();
    }
}
