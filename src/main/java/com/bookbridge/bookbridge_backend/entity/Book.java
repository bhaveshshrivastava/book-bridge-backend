package com.bookbridge.bookbridge_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String title;


    @Column(name = "average_rating")
    private Double averageRating;


    @Column(length = 10)
    private String isbn;


    @Column(length = 13)
    private String isbn13;


    @Column(name = "num_pages")
    private Integer numPages;


    @Column(name = "ratings_count")
    private Integer ratingsCount;


    @Column(name = "text_reviews_count")
    private Integer textReviewsCount;


    @Column(name = "publication_date")
    private LocalDate publicationDate;


    /* ===================== RELATIONSHIPS ===================== */


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;


    @ManyToMany
    @JoinTable(
            name = "books_authors",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> authors = new HashSet<>();


    @ManyToMany
    @JoinTable(
            name = "books_genres",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "language_code")
    private LanguageCode language;


}