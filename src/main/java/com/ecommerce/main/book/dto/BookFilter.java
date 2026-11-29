package com.ecommerce.main.book.dto;

import java.math.BigDecimal;
/// use when we want to get book by filtering ////
public record BookFilter(String categoryId,String subCategoryId,      // a subcategory
                         BigDecimal minPrice,
                         BigDecimal maxPrice,
                         String search,
                         Boolean inStock,
                         String language) {
}
