package org.example.bibliothequeapplication.services;

import org.example.bibliothequeapplication.entities.Book;
import org.example.bibliothequeapplication.iservices.IBookService;
import org.example.bibliothequeapplication.repositories.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BookService implements IBookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public Book createBook(Book book) {
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Book title is required");
        }
        if (book.getTotalCopies() == null || book.getTotalCopies() < 1) {
            throw new IllegalArgumentException("Total copies must be at least 1");
        }

        // Gestion de l'auteur
        if (book.getAuthor() != null) {
            if (book.getAuthor().getId() != null) {
                // Auteur existant - le récupérer de la base
                Author existingAuthor = authorRepository.findById(book.getAuthor().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + book.getAuthor().getId()));
                book.setAuthor(existingAuthor);
            } else {
                // Nouvel auteur - vérifier s'il existe déjà par nom
                if (book.getAuthor().getName() != null && !book.getAuthor().getName().trim().isEmpty()) {
                    Author existingAuthor = authorRepository.findByName(book.getAuthor().getName());
                    if (existingAuthor != null) {
                        book.setAuthor(existingAuthor);
                    }
                    // Sinon, l'auteur sera sauvegardé en cascade si configuré
                }
            }
        } else {
            // Auteur non fourni - on peut soit lancer une erreur, soit permettre un livre sans auteur
            // Pour cette bibliothèque, un livre doit avoir un auteur
            throw new IllegalArgumentException("Author is required. Please provide an author with 'id' or 'name'.");
        }

        // Initialiser les copies disponibles
        if (book.getAvailableCopies() == null) {
            book.setAvailableCopies(book.getTotalCopies());
        }

        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id " + id));
    }

    @Override
    public Book updateBookById(Long id, Book book) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id " + id));

        existingBook.setTitle(book.getTitle());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setPublicationYear(book.getPublicationYear());
        existingBook.setTotalCopies(book.getTotalCopies());
        existingBook.setAvailableCopies(book.getAvailableCopies());

        // Gestion de l'auteur
        if (book.getAuthor() != null && book.getAuthor().getId() != null) {
            Author existingAuthor = authorRepository.findById(book.getAuthor().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + book.getAuthor().getId()));
            existingBook.setAuthor(existingAuthor);
        }

        // Note: La gestion des emprunts se fait maintenant via le BorrowService
        // Ne plus gérer les borrowers directement ici

        return bookRepository.save(existingBook);
    }

    @Override
    public String deleteBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id " + id));
        bookRepository.delete(book);
        return "Book deleted successfully";
    }
}