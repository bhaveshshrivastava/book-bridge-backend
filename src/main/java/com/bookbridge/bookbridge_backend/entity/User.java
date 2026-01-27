package com.bookbridge.bookbridge_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.awt.print.Book;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;


/* ===================== USER ===================== */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "full_name", nullable = false)
    private String fullName;


    @Column(nullable = false, unique = true)
    private String email;


    @Column(name = "password_hash", nullable = false)
    private String passwordHash;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;


    private Double latitude; // nullable
    private Double longitude; // nullable


    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;


    /* ===================== USER PREFERENCES ===================== */


    // Wishlist books
    @ManyToMany
    @JoinTable(
            name = "user_wishlist",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private Set<Book> wishlist = new HashSet<>();


    // Preferred publishers
    @ManyToMany
    @JoinTable(
            name = "user_publishers",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "publisher_id")
    )
    private Set<Publisher> preferredPublishers = new HashSet<>();


    // Preferred authors
    @ManyToMany
    @JoinTable(
            name = "user_authors",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> preferredAuthors = new HashSet<>();


// Preferred genres
@ManyToMany
@JoinTable(
        name = "user_genres",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
)
private Set<Genre> preferredGenres = new HashSet<>();


    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
