package com.ecommerce.main.book.dto;

public record BookResponseByYear(
        Integer publicationYear,
        Long bookCount,
        Long totalBooks
) {
}
