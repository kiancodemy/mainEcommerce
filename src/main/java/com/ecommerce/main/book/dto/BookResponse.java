package com.ecommerce.main.book.dto;

import java.math.BigDecimal;
/// when we need the whole data of  book ///
public record BookResponse(Long id,
                           String title,
                           boolean status,
                           String language,
                           Integer pages,
                           BigDecimal price,
                           BigDecimal costPrice,
                           int stock,
                           Integer publicationYear,
                           String description,
                           String publisher,
                           String translator,
                           String coverImageUrl,
                           Long categoryId,
                           Long subCategoryId) {
}
