package com.ecommerce.main.user.repository;
import com.ecommerce.main.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {


    /// tested ///
    Optional<User> findByEmail(String email);

    /// tested ////
    boolean existsByEmail(String email);

}