package com.ecommerce.main.address.respositroy;
import com.ecommerce.main.address.entity.Address;
import com.ecommerce.main.config.PostgresTestConfiguration;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
@Import(PostgresTestConfiguration.class)
@DataJpaTest
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class AddressRepositoryTest {

    @Autowired
    private AddressRepository addressRepository;



    private Address address;
    @Autowired
    private AddressRepository addAddressRepository;

    @BeforeEach
    public void setup() {
        address = Address.builder()
                .userId(1L)
                .province("Tehran")
                .city("Tehran")
                .postalCode("1234567890")
                .phoneNumber("09123456789")
                .staticNumber("02112345678")
                .description("Valiasr Street, No. 10")
                .build();
        address = addressRepository.save(address);


    }

    @Test
    @Order(1)
    @DisplayName("get all user addresses")
    void findByUserIdOrderByCreatedAtDesc() {
        List<Address> foundedAddress = addAddressRepository.findByUserIdOrderByCreatedAtDesc(address.getId());
        assertThat(foundedAddress).hasSize(1);
        assertThat(foundedAddress).extracting(Address::getId).contains(address.getId());
    }


    @Test
    @Order(2)
    @DisplayName("return empty address when user id is not right")
    void findByIdAndUserIdFail() {
        Optional<Address> byIdAndUserId = addAddressRepository.findByIdAndUserId(address.getId(), 9999L);
        assertThat(byIdAndUserId).isEmpty();
    }

    @Test
    @Order(3)
    @DisplayName("return single address of user  ")
    void findByIdAndUserIdSuccess() {
        Optional<Address> byIdAndUserId = addAddressRepository.findByIdAndUserId(address.getId(), address.getUserId());
        assertThat(byIdAndUserId.get().getId()).isEqualTo(address.getId());
    }
}