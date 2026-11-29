package com.ecommerce.main.book.service;

import com.ecommerce.main.book.dto.*;
import com.ecommerce.main.book.entity.Book;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

public interface BookService {
    BookResponse findByID(Long id);
    Book createBook(CreateBookRequest request);
    Book updateBook( UpdateBookRequest request);
    String uploadImage(MultipartFile file,Long  id);
    PageResponse<BookListItem> search(Boolean active,String language ,String sortBy,String SubCategoryName, BigDecimal minPrice, String  categoryName, BigDecimal maxPrice, String  Search, int page, Boolean inStock, String  direction,Integer pages);
}
