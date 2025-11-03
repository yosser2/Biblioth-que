package org.example.bibliothequeapplication.repositories;

import org.example.bibliothequeapplication.entities.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowRepository extends JpaRepository<Borrow, Long> {
    // Trouver tous les emprunts d'un membre
    List<Borrow> findByMemberId(Long memberId);
    
    // Trouver tous les emprunts d'un livre
    List<Borrow> findByBookId(Long bookId);
    
    // Trouver les emprunts actifs (non retournés) d'un livre
    List<Borrow> findByBookIdAndStatus(Long bookId, Borrow.BorrowStatus status);
    
    // Trouver les emprunts actifs d'un membre
    List<Borrow> findByMemberIdAndStatus(Long memberId, Borrow.BorrowStatus status);
    
    // Trouver un emprunt actif spécifique (membre + livre)
    Optional<Borrow> findByMemberIdAndBookIdAndStatus(Long memberId, Long bookId, Borrow.BorrowStatus status);
}

