package com.ecommerce.main.category.controller;

import com.ecommerce.main.category.dto.AdminCategoryResponse;
import com.ecommerce.main.category.service.impl.CategoryServiceImpl;
import com.ecommerce.main.common.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryServiceImpl categoryService;


    @GetMapping
    @Operation(summary = "get All category for general users")
    public ResponseEntity<ApiResponse> getAllCategories() {
        List<AdminCategoryResponse> adminCategoryResponses = categoryService.GetAllActiveCategories();

        return ResponseEntity.ok().body(new ApiResponse("بازیابی شد", adminCategoryResponses));
    }

    // public / customer endpoints
}
