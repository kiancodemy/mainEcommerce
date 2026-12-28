package com.ecommerce.main.book.controller;

import com.ecommerce.main.book.dto.BookListItem;
import com.ecommerce.main.book.dto.BookResponse;
import com.ecommerce.main.book.dto.BookResponseByYear;
import com.ecommerce.main.book.dto.PageResponse;
import com.ecommerce.main.book.dto.latestBook.LatestBookResponse;
import com.ecommerce.main.book.service.impl.BookServiceImpl;
import com.ecommerce.main.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("api/v1/book")
@Tag(name="user book controller")
@RequiredArgsConstructor
public class BookController {

    private final BookServiceImpl bookService;

    @GetMapping("/year")
    @Operation(summary = "group books by publication year")
    public ResponseEntity<ApiResponse> findByYear() {

        List<BookResponseByYear> byYear = bookService.findByYear();
        return ResponseEntity.ok().body(new ApiResponse("موفقیت امیز بود", byYear));
    }


    @GetMapping
    public ResponseEntity<ApiResponse> search(@RequestParam(required = false) String SubCategoryName,
                                              @RequestParam(required = false) String categoryName,
                                              @RequestParam(required = false) BigDecimal minPrice,
                                              @RequestParam(required = false) BigDecimal maxPrice,
                                              @RequestParam(required = false) String Search,
                                              @RequestParam(defaultValue = "0") Integer page, @RequestParam(required = false) Boolean inStock,
                                              @RequestParam(defaultValue = "true") Boolean active,
                                              @RequestParam(defaultValue = "price") String sortBy,
                                              @RequestParam(required = false) String language,
                                              @RequestParam(required = false) Integer publicationYear,
                                              @RequestParam(required = false) Integer pages,
                                              @RequestParam(defaultValue = "asc") String direction) {
        PageResponse<BookListItem> search = bookService.search(publicationYear,active, language, sortBy, SubCategoryName, minPrice, categoryName, maxPrice, Search, page, inStock, direction, pages);
        return ResponseEntity.ok()
                .body(new ApiResponse("success", search));

    }


    @GetMapping("/{id}")
    @Operation(summary = "get single  book by id ")
    public ResponseEntity<ApiResponse> getSingleBook(@PathVariable(name = "id") Long id) {

        BookResponse byID = bookService.findByID(id);
        return ResponseEntity.ok().body(new ApiResponse("success", byID));
    }

    @GetMapping("/lastest")
    @Operation(summary = "get the latest four book for each category")
    public ResponseEntity<ApiResponse> getTheLatestBooksByCategoryId() {

        List<LatestBookResponse> latestBookResponses = bookService.latestBookByCategoryId();
        return ResponseEntity.ok().body(new ApiResponse("success", latestBookResponses));
    }
}
