package com.ecommerce.main.book.dto.latestBook;

import java.util.List;

public record LatestBookResponse<latestBooks>(
        String categoryName,
        List<LatestBookDto> latestBooks
) {
}
