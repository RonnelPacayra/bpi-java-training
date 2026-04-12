package com.bookshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entity representing a Book in the system.
 */
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
		if (this.createdAt == null) {
		        this.createdAt = LocalDateTime.now();
		    }
    }

    // Getters and Setters

 // ✅ GETTERS

     public Long getId() {
         return id;
     }

     public String getTitle() {
         return title;
     }

     public String getAuthor() {
         return author;
     }

     public BigDecimal getPrice() {
         return price;
     }

     public LocalDateTime getCreatedAt() {
         return createdAt;
     }

     // ✅ SETTERS

     public void setId(Long id) {
         this.id = id;
     }

     public void setTitle(String title) {
         this.title = title;
     }

     public void setAuthor(String author) {
         this.author = author;
     }

     public void setPrice(BigDecimal price) {
         this.price = price;
     }

     public void setCreatedAt(LocalDateTime createdAt) {
         this.createdAt = createdAt;
     }

}