package com.ecommerce.main.book.dto;

import java.math.BigDecimal;
/// after filtering the book we get this data ///
public record BookListItem(Long id,
                           String title,
                           String coverImageUrl,
                           BigDecimal price,
                           boolean inStock                        ) {
}
