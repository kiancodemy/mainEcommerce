package com.ecommerce.main.user.service;

import com.ecommerce.main.auth.service.impl.CustomUserDetails;
import com.ecommerce.main.user.dto.UpdateUserRequest;
import com.ecommerce.main.user.entity.User;

public interface UserServices {
    User updateUser(CustomUserDetails userDetails, UpdateUserRequest request);
}
