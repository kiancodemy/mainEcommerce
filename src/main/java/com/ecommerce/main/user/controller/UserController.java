package com.ecommerce.main.user.controller;

import com.ecommerce.main.auth.service.impl.CustomUserDetails;
import com.ecommerce.main.auth.service.impl.JwtService;
import com.ecommerce.main.common.dto.ApiResponse;
import com.ecommerce.main.user.dto.UpdateUserRequest;
import com.ecommerce.main.user.entity.User;
import com.ecommerce.main.user.service.impl.UserServicesesImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/user")
@Tag(name = "user section")
@PreAuthorize("hasAnyRole('USER','ADMIN')")
@Slf4j
@RequiredArgsConstructor
public class UserController {
    private final UserServicesesImpl userservice;
    private final JwtService jwtService;

    @Operation(summary = "update user personal information")
    @PutMapping
    public ResponseEntity<ApiResponse> updateUser(@AuthenticationPrincipal CustomUserDetails userDetails, @RequestBody UpdateUserRequest request) {
        log.info(request.toString());
        User user = userservice.updateUser(userDetails, request);
        CustomUserDetails userDetails1 = new CustomUserDetails(user);
        String details = jwtService.generateToken(userDetails1);
        return ResponseEntity.ok().body(new ApiResponse("اطلاعات به روز شد", details));
    }
}
