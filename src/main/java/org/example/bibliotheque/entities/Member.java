package org.example.bibliotheque.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "members")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private LocalDate registrationDate;

    // Relation inverse vers Book
    @ManyToMany(mappedBy = "borrowers")
    @ToString.Exclude
    private List<Book> borrowedBooks;
}
