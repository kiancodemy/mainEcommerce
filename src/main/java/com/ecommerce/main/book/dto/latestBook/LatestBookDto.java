package com.ecommerce.main.book.dto.latestBook;

import java.math.BigDecimal;

public record LatestBookDto(
        Long id,
        String title,
        String coverImageUrl,
        BigDecimal price,
        String categoryName
) {
}
