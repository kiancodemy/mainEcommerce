package com.ecommerce.main.refreshToken.repository;

import com.ecommerce.main.config.PostgresTestConfiguration;
import com.ecommerce.main.refreshToken.entity.RefreshToken;
import com.ecommerce.main.user.dto.Role;
import com.ecommerce.main.user.entity.User;
import com.ecommerce.main.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;


@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
@Import(PostgresTestConfiguration.class)
class RefreshTokenRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;


    private User newUseruser;

    private RefreshToken newRefreshToken;

    @BeforeEach
    public void setup() {
        User user = User.builder().name("a").lastName("b").email("a@gmail.com").role(Role.USER).password("12345678").build();
        newUseruser = userRepository.save(user);
        RefreshToken refreshToken = RefreshToken.builder().token("token").familyId(UUID.randomUUID()).expiryDate(Instant.now().plus(7L, ChronoUnit.DAYS)).token("token").user(newUseruser).build();
        newRefreshToken = refreshTokenRepository.save(refreshToken);
    }


    @Test
    void findByToken() {
        Optional<RefreshToken> byToken = refreshTokenRepository.findByToken(newRefreshToken.getToken());
        assertThat(byToken.get().getToken()).isEqualTo("token");

    }

    @Test
    void updateByFamilyId() {

        refreshTokenRepository.updateByFamilyId(newRefreshToken.getFamilyId());
        Optional<RefreshToken> byToken = refreshTokenRepository.findByToken("token");
        assertThat(byToken.get().getFamilyId()).isEqualTo(newRefreshToken.getFamilyId());
        assertThat(byToken.get().isRevoked()).isTrue();
    }

    @Test
    void clearAllRefreshToken() {
        refreshTokenRepository.clearAllRefreshToken(newRefreshToken.getUser().getId());
        Throwable thrown =catchThrowable(()->{refreshTokenRepository.findByToken(newRefreshToken.getToken()).orElseThrow(()->new RuntimeException("failed"));});
        assertThat(thrown).isExactlyInstanceOf(RuntimeException.class);
        assertThat(thrown.getMessage()).isEqualTo("failed");

    }

    @Test
    void deleteAllRevoked() {
        newRefreshToken.setRevoked(true);
        refreshTokenRepository.deleteAllRevoked();
        Throwable thrown=catchThrowable(()->{ refreshTokenRepository.findByToken("token").orElseThrow(()->new RuntimeException("failed"));});
        assertThat(thrown).isExactlyInstanceOf(RuntimeException.class);
        assertThat(thrown.getMessage()).isEqualTo("failed");

    }
}