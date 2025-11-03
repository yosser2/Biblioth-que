package org.example.bibliothequeapplication.services;

import org.example.bibliothequeapplication.entities.Book;
import org.example.bibliothequeapplication.entities.Borrow;
import org.example.bibliothequeapplication.entities.Member;
import org.example.bibliothequeapplication.iservices.IBorrowService;
import org.example.bibliothequeapplication.repositories.BookRepository;
import org.example.bibliothequeapplication.repositories.BorrowRepository;
import org.example.bibliothequeapplication.repositories.MemberRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class BorrowService implements IBorrowService {
    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    @Override
    @Transactional
    public Borrow borrowBook(Long bookId, Long memberId, LocalDate borrowDate, LocalDate expectedReturnDate) {
        // Vérifier que le livre existe
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + bookId));

        // Vérifier que le membre existe
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found with id: " + memberId));

        // Vérifier qu'il y a des exemplaires disponibles
        if (book.getAvailableCopies() == null || book.getAvailableCopies() <= 0) {
            throw new IllegalArgumentException("No available copies for this book. Available copies: " + book.getAvailableCopies());
        }

        // Vérifier que le membre n'a pas déjà emprunté ce livre (et qu'il ne l'a pas encore retourné)
        borrowRepository.findByMemberIdAndBookIdAndStatus(memberId, bookId, Borrow.BorrowStatus.BORROWED)
                .ifPresent(borrow -> {
                    throw new IllegalArgumentException("Member has already borrowed this book and hasn't returned it yet.");
                });

        // Créer l'emprunt
        Borrow borrow = new Borrow();
        borrow.setBook(book);
        borrow.setMember(member);
        borrow.setBorrowDate(borrowDate != null ? borrowDate : LocalDate.now());
        borrow.setStatus(Borrow.BorrowStatus.BORROWED);
        // Note: expectedReturnDate pourrait être stocké dans une colonne séparée si nécessaire

        // Diminuer le stock disponible
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        return borrowRepository.save(borrow);
    }

    @Override
    @Transactional
    public Borrow returnBook(Long borrowId, LocalDate returnDate) {
        Borrow borrow = borrowRepository.findById(borrowId)
                .orElseThrow(() -> new IllegalArgumentException("Borrow not found with id: " + borrowId));

        if (borrow.getStatus() == Borrow.BorrowStatus.RETURNED) {
            throw new IllegalArgumentException("This book has already been returned.");
        }

        // Marquer comme retourné
        borrow.setReturnDate(returnDate != null ? returnDate : LocalDate.now());
        borrow.setStatus(Borrow.BorrowStatus.RETURNED);

        // Augmenter le stock disponible
        Book book = borrow.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return borrowRepository.save(borrow);
    }

    @Override
    @Transactional
    public Borrow returnBookByMemberAndBook(Long memberId, Long bookId, LocalDate returnDate) {
        Borrow borrow = borrowRepository.findByMemberIdAndBookIdAndStatus(memberId, bookId, Borrow.BorrowStatus.BORROWED)
                .orElseThrow(() -> new IllegalArgumentException("No active borrow found for member " + memberId + " and book " + bookId));

        return returnBook(borrow.getId(), returnDate);
    }

    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepository.findAll();
    }

    @Override
    public Borrow getBorrowById(Long id) {
        return borrowRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Borrow not found with id: " + id));
    }

    @Override
    public List<Borrow> getBorrowsByMember(Long memberId) {
        return borrowRepository.findByMemberId(memberId);
    }

    @Override
    public List<Borrow> getBorrowsByBook(Long bookId) {
        return borrowRepository.findByBookId(bookId);
    }

    @Override
    public List<Borrow> getActiveBorrowsByMember(Long memberId) {
        return borrowRepository.findByMemberIdAndStatus(memberId, Borrow.BorrowStatus.BORROWED);
    }
}

