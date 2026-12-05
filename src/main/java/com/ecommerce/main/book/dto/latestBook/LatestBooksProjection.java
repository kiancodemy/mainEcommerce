package com.ecommerce.main.book.dto.latestBook;

import java.math.BigDecimal;

public interface LatestBooksProjection {
    Long getId();
    String getTitle();
    String getCoverImageUrl();
    BigDecimal getPrice();
    String getCategoryName();

}
