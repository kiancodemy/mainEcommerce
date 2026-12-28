package com.ecommerce.main.book.repository;
import com.ecommerce.main.book.dto.BookResponseByYear;
import com.ecommerce.main.book.entity.Book;
import com.ecommerce.main.book.enums.Languages;
import com.ecommerce.main.config.PostgresTestConfiguration;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.AssertionsForClassTypes.catchThrowable;

@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
@Import(PostgresTestConfiguration.class)
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;


    private Book book;


    @BeforeEach
    public void setup(){
        book = Book.builder()
                .title("Clean Code")
                .status(true)
                .language(Languages.ENGLISH)
                .pages(464)
                .price(new BigDecimal("25.99"))
                .costPrice(new BigDecimal("15.00"))
                .stock(10)
                .publicationYear(2008)
                .description("A book about writing clean and maintainable code.")
                .publisher("Prentice Hall")
                .translator(null)
                .coverImageUrl("https://example.com/clean-code.jpg")

                .build();

        book = bookRepository.save(book);



    }


    @Test
    void findByIdLockedFailed() {
       Throwable throwable= catchThrowable(()->bookRepository.findByIdLocked(999L).orElseThrow(()->new RuntimeException("failed")));
       assertThat(throwable).isInstanceOf(RuntimeException.class);
       assertThat(throwable.getMessage()).isEqualTo("failed");
    }
    @Test
    void findByIdLockedSuccess() {
        Book book1 = bookRepository.findByIdLocked(book.getId()).orElseThrow(() -> new RuntimeException("failed"));
        assertThat(book1.getId()).isEqualTo(book.getId());
        assertThat(book1.getTitle()).isEqualTo("Clean Code");
    }


    @Test
    void findByID() {

        Book book1 = bookRepository.findById(book.getId()).orElseThrow(() -> new RuntimeException("failed"));
        assertThat(book1.getId()).isEqualTo(book.getId());
        assertThat(book1.getTitle()).isEqualTo("Clean Code");
    }

    @Test
    void findByYear() {
        List<BookResponseByYear> byYear = bookRepository.findByYear();
        assertThat(byYear.size()).isEqualTo(1);
        assertThat(byYear.get(0).totalBooks()).isEqualTo(1);
        assertThat(byYear.get(0).bookCount()).isEqualTo(1);

    }

    @Test
    void latestBookByCategoryId() {
    }
}