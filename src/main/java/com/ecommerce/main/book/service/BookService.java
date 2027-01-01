package com.ecommerce.main.book.service;

import com.ecommerce.main.book.dto.*;
import com.ecommerce.main.book.dto.latestBook.LatestBookResponse;
import com.ecommerce.main.book.entity.Book;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

public interface BookService {
    BookResponse findByID(Long id);
    List<BookResponseByYear> findByYear();
    BookResponse createBook(CreateBookRequest request);
    BookResponse updateBook( UpdateBookRequest request);
    List<LatestBookResponse> latestBookByCategoryId();
    String uploadImage(MultipartFile file,Long  id);
    PageResponse<BookListItem> search(Integer publicationYear,Boolean active,String language ,String sortBy,String SubCategoryName, BigDecimal minPrice, String  categoryName, BigDecimal maxPrice, String  Search, int page, Boolean inStock, String  direction,Integer pages);
}
