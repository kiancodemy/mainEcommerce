package com.ecommerce.main.order.controller;
import com.ecommerce.main.book.dto.PageResponse;
import com.ecommerce.main.common.dto.ApiResponse;
import com.ecommerce.main.order.service.impl.OrderServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/admin/order")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminController {
    private final OrderServiceImpl orderService;

    @GetMapping
    @Operation(summary = "all orders for admin use")
    public ResponseEntity<ApiResponse> allOrders(@RequestParam(defaultValue = "0")int page,@RequestParam(required = false)String search,@RequestParam(required = false) String status) {
        PageResponse allAdminOrders = orderService.getAllAdminOrders(page,search, status);
        return ResponseEntity.ok().body(new ApiResponse("بازیابی شد",allAdminOrders ));
    }
}
