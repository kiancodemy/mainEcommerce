package com.ecommerce.main.cart.repositroy;
import com.ecommerce.main.cart.entity.Cart;
import com.ecommerce.main.config.PostgresTestConfiguration;
import com.ecommerce.main.user.dto.Role;
import com.ecommerce.main.user.entity.User;
import com.ecommerce.main.user.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
@Import(PostgresTestConfiguration.class)

class CartRepositroyTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepositroy cartRepositroy;


    @Autowired
    private EntityManager entityManager;

    private Cart cart;

    @BeforeEach
    public void setup() {
        User user=User.builder().name("name").lastName("lastname").email("1233@gmail.com").password("123456789").role(Role.USER).build();
        userRepository.save(user);
        Cart newCard= Cart.builder().user(user).build();
        cartRepositroy.save(newCard);
        cart=newCard;

        entityManager.flush();
        entityManager.clear();
    }


    @Test
    void findByUserId(){
        Optional<Cart> byUserId = cartRepositroy.findByUserId(cart.getUser().getId());

        assertThat(byUserId).isPresent();
        assertThat(byUserId.get().getUser().getName()).isEqualTo("name");
        assertThat(byUserId.get().getUser().getLastName()).isEqualTo("lastname");
        assertThat(byUserId.get().getItems()).isEmpty();
    }
}