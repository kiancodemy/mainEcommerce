package com.ecommerce.main.book.mapper;

import com.ecommerce.main.book.dto.*;
import com.ecommerce.main.book.entity.Book;
import com.ecommerce.main.category.entity.Category;
import com.ecommerce.main.subcategory.entity.SubCategory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BookMapper {
    public BookListItem toListItem(Book book) {
        return new BookListItem(
                book.getId(),

                book.getTitle(),
                book.getCoverImageUrl(),
                book.getPrice(),

                book.getStock() > 0
        );
    }


    public Book toCreateEntity(CreateBookRequest req, Category category, SubCategory subCategory) {
        return Book.builder()

                .title(req.title())
                .description(req.description())
                .publisher(req.publisher())
                .translator(req.translator())
                .language(req.language())
                .publicationYear(req.publicationYear())
                .pages(req.pages())
                .price(req.price())
                .costPrice(req.costPrice())
                .stock(req.stock())
                .category(category)
                .subCategory(subCategory)
                .build();
    }

    public Book toUpdateEntity(Book book, UpdateBookRequest req, Category category, SubCategory subCategory) {
        return book.builder().title(req.title()).id(req.id())
                .description(req.description())
                .publisher(req.publisher())
                .translator(req.translator())
                .status((req.status()))
                .language(req.language())
                .publicationYear(req.publicationYear())
                .pages(req.pages())
                .price(req.price())
                .costPrice(req.costPrice())
                .stock(req.stock())
                .category(category)
                .subCategory(subCategory)
                .build();
    }


    public AdminBookResponse toAdminResponse(Book book) {
        return new AdminBookResponse(
                book.getId(),
                book.getTitle(),
                book.isStatus(),
                book.getDescription(),
                book.getPublisher(),
                book.getTranslator(),
                book.getLanguage(),
                book.getPublicationYear(),
                book.getPages(),
                book.getPrice(),
                book.getCostPrice(),
                book.getStock(),
                book.getCoverImageUrl()
        );
    }
    public BookResponse toBookResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.isStatus(),
                book.getLanguage().toString(),
                book.getPages(),
                book.getPrice(),
                book.getCostPrice(),
                book.getStock(),
                book.getPublicationYear(),
                book.getDescription(),
                book.getPublisher(),
                book.getTranslator(),
                book.getCoverImageUrl(),
                book.getCategory() != null ? book.getCategory().getId() : null,
                book.getSubCategory() != null ? book.getSubCategory().getId() : null
        );
    }
}
