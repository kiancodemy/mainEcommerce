package com.ecommerce.main.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequest(

        @NotBlank(message = "وارد کردن نام الزامی است")
        String name,

        @NotBlank(message = "وارد کردن نام خانوادگی الزامی است")
        String lastName,

        @NotBlank(message = "وارد کردن ایمیل الزامی است")
        @Email(message = "فرمت ایمیل وارد شده معتبر نیست")
        String email

) {
}