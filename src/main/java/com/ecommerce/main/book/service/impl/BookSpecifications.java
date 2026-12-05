package com.ecommerce.main.book.service.impl;

import com.ecommerce.main.book.entity.Book;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;


public final class BookSpecifications {
    public static Specification<Book> pages(Integer pages) {
        return (root, query, cb) ->
                (pages == null)
                        ? cb.conjunction()
                        :  cb.lessThanOrEqualTo(root.get("pages"),pages);
    }


    public static Specification<Book> isActive(Boolean active) {
        return (root, query, cb) ->
                (active == null)
                        ? cb.conjunction()
                        : (active ? cb.isTrue(root.get("status")) : cb.isFalse(root.get("status")));
    }

    public static Specification<Book> hasCategory(String categoryName) {
                          // null = no filter
        return (root, query, cb) ->  (categoryName == null)  ? cb.conjunction():  cb.equal(root.get("category").get("name"),  categoryName);
    }
    public static Specification<Book> hasSubCategory(String subcategoryName) {
                 // null = no filter
        return (root, query, cb) ->(subcategoryName== null)? cb.conjunction(): cb.equal(root.get("subCategory").get("name"),subcategoryName);
    }

    public static Specification<Book> priceAtLeast(BigDecimal min) {

        return (root, query, cb) ->(min == null)?cb.conjunction(): cb.greaterThanOrEqualTo(root.get("price"), min);
    }

    public static Specification<Book> priceAtMost(BigDecimal max) {

        return (root, query, cb) ->(max == null)?cb.conjunction(): cb.lessThanOrEqualTo(root.get("price"), max);
    }

    public static Specification<Book> titleContains(String text) {

        String escaped =text!=null? text.trim().toLowerCase()
                .replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_"):null;
        return (root, query, cb) ->(text == null || text.isBlank())?cb.conjunction():
                cb.like(cb.lower(root.get("title")), "%" + escaped + "%", '\\');
    }

    public static Specification<Book> inStock(Boolean inStock) {

        return (root, query, cb) ->(inStock == null)?cb.conjunction():(inStock?cb.greaterThan(root.get("stock"), 0):cb.equal(root.get("stock"),0)) ;
    }

    public static Specification<Book> hasLanguage(String language) {

        return (root, query, cb) ->(language == null || language.isBlank()) ?cb.conjunction(): cb.equal(root.get("language"), language);
    }

    public static Specification<Book> publicationYear(Integer publicationYear) {

        return (root, query, cb) ->(publicationYear == null) ?cb.conjunction(): cb.equal(root.get("publicationYear"), publicationYear);
    }


}