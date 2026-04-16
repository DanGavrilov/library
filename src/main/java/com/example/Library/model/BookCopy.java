package com.example.Library.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="bookCopies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookCopy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long availableCopies;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;
}
