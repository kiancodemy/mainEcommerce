package com.ecommerce.main.book.service.impl;

import com.ecommerce.main.book.dto.*;
import com.ecommerce.main.book.dto.latestBook.LatestBookDto;
import com.ecommerce.main.book.dto.latestBook.LatestBookResponse;
import com.ecommerce.main.book.dto.latestBook.LatestBooksProjection;
import com.ecommerce.main.book.entity.Book;
import com.ecommerce.main.book.mapper.BookMapper;
import com.ecommerce.main.book.repository.BookRepository;
import com.ecommerce.main.book.service.BookService;
import com.ecommerce.main.category.entity.Category;
import com.ecommerce.main.category.repository.CategoryRepository;
import com.ecommerce.main.common.components.FileStorageService;
import com.ecommerce.main.common.exception.FileStorageException;
import com.ecommerce.main.subcategory.entity.SubCategory;
import com.ecommerce.main.subcategory.repository.SubCategoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;
    private final BookMapper bookMapper;
    private final FileStorageService fileStorageService;


    @Override
    @Cacheable(value = "product",key = "#id")
    public BookResponse findByID(Long id) {
        Book book = bookRepository.findByID(id).orElseThrow(() -> new UsernameNotFoundException("کتاب پیدا نشد"));
        BookResponse bookResponse = bookMapper.toBookResponse(book);
        return bookResponse;

    }

    @Override
    /// find and group books base on year of publication ///
    public List<BookResponseByYear> findByYear() {
        return bookRepository.findByYear();
    }


    @Override
    public BookResponse createBook(CreateBookRequest request) {
        SubCategory subcategory = subCategoryRepository.findById(request.subcategoryId()).orElseThrow(() -> new RuntimeException("زیر گروه موجود نیست"));

        if (!subcategory.getCategory().getId().equals(request.categoryId())) {
            throw new UsernameNotFoundException("ریز دسته با دسته تطابق ندارد");
        }

        Category category = categoryRepository.findById(request.categoryId()).orElseThrow(() -> new RuntimeException("دسته بندی موجود نیست"));
        Book entity = bookMapper.toCreateEntity(request, category, subcategory);
        return bookMapper.toBookResponse(bookRepository.save(entity));
    };

    @Override
    @CachePut(value="product",key = "#result.id")
    public BookResponse updateBook(UpdateBookRequest request) {

        SubCategory subcategory = subCategoryRepository.findById(request.subcategoryId()).orElseThrow(() -> new RuntimeException("زیر گروه موجود نیست"));

        if (!subcategory.getCategory().getId().equals(request.categoryId())) {
            throw new UsernameNotFoundException("ریز دسته با دسته تطابق ندارد");
        }
        Category category = categoryRepository.findById(request.categoryId()).orElseThrow(() -> new RuntimeException("دسته بندی موجود نیست"));
        Book book = bookRepository.findByIdLocked(request.id()).orElseThrow(() -> new RuntimeException("کتاب موجود نیست"));
        Book entity = bookMapper.toUpdateEntity(book, request, category, subcategory);
        bookRepository.save(entity);
        return bookMapper.toBookResponse(entity);

    }

    @Override
    @Transactional(readOnly = true)
    /// get the four  latest book for each actvie category /////
    public List<LatestBookResponse> latestBookByCategoryId() {
        List<LatestBooksProjection> latestBooks = bookRepository.latestBookByCategoryId();
        Map<String, List<LatestBooksProjection>> collect = latestBooks.stream().collect(Collectors.groupingBy(item -> item.getCategoryName()));
        return collect.entrySet().stream().map(items -> new LatestBookResponse(items.getKey(), items.getValue().stream().map(item -> new LatestBookDto(item.getId(), item.getTitle(), item.getCoverImageUrl(), item.getPrice(), item.getCategoryName())).toList())).toList();


    }


    @Override
    @Transactional
    public String uploadImage(MultipartFile file, Long id) {
        try {

            Book book = bookRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("کتاب مورد نظر یافت نشد"));
            String url = fileStorageService.save(file, "book");
            book.setCoverImageUrl(url);
            return url;
        } catch (IOException e) {
            throw new FileStorageException("دخیره سازی با خطا مواجه شد");

        }
    }

    private static final Map<String, String> SORT_FIELDS = Map.of(
            "price", "price",
            "newest", "createdAt",
            "title", "title");

    /// find  books by filter using specification interface /////
    @Override
    @Transactional(readOnly = true)
    public PageResponse<BookListItem> search(Integer publicationYear, Boolean active, String language, String sortBy, String SubCategoryName, BigDecimal minPrice, String categoryName, BigDecimal maxPrice, String Search, int page, Boolean inStock, String direction, Integer pages) {

        int safePage = Math.min(Math.max(page, 0), 50);


        String field = SORT_FIELDS.getOrDefault(sortBy, "createdAt");   // only allowed fields
        Sort.Direction dir = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Sort sort = Sort.by(dir, field).and(Sort.by(Sort.Direction.ASC, "id"));   // stable order

        Specification<Book> spec = Specification.allOf(
                BookSpecifications.isActive(active),
                BookSpecifications.publicationYear(publicationYear),
                BookSpecifications.pages(pages),

                BookSpecifications.hasCategory(categoryName),
                BookSpecifications.inStock(inStock),
                BookSpecifications.hasSubCategory(SubCategoryName),
                BookSpecifications.hasLanguage(language),
                BookSpecifications.priceAtLeast(minPrice),
                BookSpecifications.priceAtMost(maxPrice),
                BookSpecifications.titleContains(Search));

        Page<Book> result = bookRepository.findAll(spec, PageRequest.of(safePage, 8, sort));
        return PageResponse.from(result.map(bookMapper::toListItem));
    }


}
