package com.bookshop.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO used for creating and updating books.
 */
public class BookRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Author is required")
    private String author;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal price;

    // Getters and Setters

    // ✅ GETTERS
     public String getTitle() {
         return title;
     }

     public String getAuthor() {
         return author;
     }

     public BigDecimal getPrice() {
         return price;
     }

     // ✅ SETTERS
     public void setTitle(String title) {
         this.title = title;
     }

     public void setAuthor(String author) {
         this.author = author;
     }

     public void setPrice(BigDecimal price) {
         this.price = price;
     }

}
