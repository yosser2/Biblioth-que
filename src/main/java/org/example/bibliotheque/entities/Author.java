package org.example.bibliotheque.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "authors")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String nationality;

    // Relation inverse vers Book
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    @ToString.Exclude  // Évite la récursion infinie dans toString()
    private List<Book> books;
}
