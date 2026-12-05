package com.ecommerce.main.user.service.impl;

import com.ecommerce.main.auth.service.impl.CustomUserDetails;
import com.ecommerce.main.common.exception.ResourceNotFoundException;
import com.ecommerce.main.user.dto.UpdateUserRequest;
import com.ecommerce.main.user.entity.User;
import com.ecommerce.main.user.repository.UserRepository;
import com.ecommerce.main.user.service.UserServices;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class UserServicesesImpl implements UserServices {
    private final UserRepository userRepository;


    @Override
    @Transactional
    public User updateUser(CustomUserDetails userDetails , UpdateUserRequest request) {
        boolean b = userRepository.existsByEmail(request.email());
        if(b){
            throw new ResourceNotFoundException("لظفا ایمیل دیگری امتخواب کنید");

        }
        User user = userRepository.findById(userDetails.getId()).orElseThrow(() -> new ResourceNotFoundException("کاربر موجود نیست"));
        user.setEmail(request.email());
        user.setLastName(request.lastName());
        user.setName(request.name());
        return user;

    }
}
