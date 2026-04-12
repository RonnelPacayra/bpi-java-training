package com.bookshop.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO used for returning book details.
 */
public class BookResponseDTO {

    private Long id;
    private String title;
    private String author;
    private BigDecimal price;
    private LocalDateTime createdAt;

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
