package com.ecommerce.main.user.repository;

import com.ecommerce.main.config.PostgresTestConfiguration;
import com.ecommerce.main.user.dto.Role;
import com.ecommerce.main.user.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
@Import(PostgresTestConfiguration.class)
class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    private User newUseruser;

    @BeforeEach
    public void setup() {
        User user = User.builder().name("a").email("a@gmail.com").role(Role.USER).password("12345678").build();
        newUseruser=userRepository.save(user);
    }

    @Test
    void findByEmail() {
        User byEmail = userRepository.findByEmail(newUseruser.getEmail()).orElseThrow(()->new RuntimeException("failed"));
        assertThat(byEmail.getEmail()).isEqualTo(newUseruser.getEmail());


    }

    @Test
    void existsByEmail() {
        boolean byEmail = userRepository.existsByEmail(newUseruser.getEmail());
        assertThat(byEmail).isTrue();

    }
}