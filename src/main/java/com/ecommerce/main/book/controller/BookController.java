package com.ecommerce.main.book.controller;
import com.ecommerce.main.book.dto.BookListItem;
import com.ecommerce.main.book.dto.BookResponse;
import com.ecommerce.main.book.dto.PageResponse;
import com.ecommerce.main.book.service.impl.BookServiceImpl;
import com.ecommerce.main.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("api/v1/book")
@RequiredArgsConstructor
public class BookController {

    private final BookServiceImpl bookService;

     // note: capital A, parentheses
    @GetMapping
    public ResponseEntity<ApiResponse> search(@RequestParam(required = false) String SubCategoryName,
                                              @RequestParam(required = false) String categoryName,
                                              @RequestParam(required = false) BigDecimal minPrice,
                                              @RequestParam(required = false) BigDecimal maxPrice,
                                              @RequestParam(required = false) String Search,
                                              @RequestParam(defaultValue = "0") Integer page, @RequestParam(required = false) Boolean inStock,
                                              @RequestParam(required = false) Boolean active,
                                              @RequestParam(defaultValue = "price") String sortBy,
                                              @RequestParam(required = false) String language,
                                              @RequestParam(required = false) Integer pages,
                                              @RequestParam(defaultValue = "asc") String direction) {
        PageResponse<BookListItem> search = bookService.search(active,language ,sortBy,SubCategoryName,minPrice,categoryName,maxPrice,Search, page, inStock, direction,pages);
        return ResponseEntity.ok()
                .body(new ApiResponse("success", search));

    }

    /// find book by id /////
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getSingleBook( @PathVariable(name = "id") Long id){

        BookResponse byID = bookService.findByID(id);
        return ResponseEntity.ok().body(new ApiResponse("success", byID));
    }
}
