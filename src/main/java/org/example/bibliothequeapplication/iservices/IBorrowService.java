package org.example.bibliothequeapplication.iservices;

import org.example.bibliothequeapplication.entities.Borrow;

import java.time.LocalDate;
import java.util.List;

public interface IBorrowService {
    // Emprunter un livre
    Borrow borrowBook(Long bookId, Long memberId, LocalDate borrowDate, LocalDate expectedReturnDate);
    
    // Retourner un livre
    Borrow returnBook(Long borrowId, LocalDate returnDate);
    
    // Retourner un livre par membre et livre
    Borrow returnBookByMemberAndBook(Long memberId, Long bookId, LocalDate returnDate);
    
    // Obtenir tous les emprunts
    List<Borrow> getAllBorrows();
    
    // Obtenir un emprunt par ID
    Borrow getBorrowById(Long id);
    
    // Obtenir les emprunts d'un membre
    List<Borrow> getBorrowsByMember(Long memberId);
    
    // Obtenir les emprunts d'un livre
    List<Borrow> getBorrowsByBook(Long bookId);
    
    // Obtenir les emprunts actifs (non retournés) d'un membre
    List<Borrow> getActiveBorrowsByMember(Long memberId);
}

