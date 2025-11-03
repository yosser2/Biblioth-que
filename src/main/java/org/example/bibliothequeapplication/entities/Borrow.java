package org.example.bibliothequeapplication.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "borrows")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    @JsonIgnoreProperties({"borrows", "author", "borrowers"})
    private Book book;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    @JsonIgnoreProperties({"borrows", "borrowedBooks"})
    private Member member;

    @Column(nullable = false)
    private LocalDate borrowDate; // Date d'acquisition (date de début d'emprunt)

    private LocalDate returnDate; // Date de retour (null si pas encore retourné)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BorrowStatus status = BorrowStatus.BORROWED; // Statut de l'emprunt

    public enum BorrowStatus {
        BORROWED,  // Emprunté
        RETURNED   // Retourné
    }
}

