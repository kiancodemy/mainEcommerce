package com.ecommerce.main.category.repository;

import com.ecommerce.main.category.entity.Category;
import com.ecommerce.main.config.PostgresTestConfiguration;
import com.ecommerce.main.subcategory.entity.SubCategory;
import com.ecommerce.main.subcategory.repository.SubCategoryRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;


@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE)
@DataJpaTest
@Import(PostgresTestConfiguration.class)
class CategoryRepositoryTest {
    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    SubCategoryRepository subCategoryRepository;


    @Test
    void existsByNameIgnoreCase() {
        Category category = Category.builder()
                .name("Spring")
                .status(true)
                .build();

        categoryRepository.save(category);
        entityManager.flush();
        entityManager.clear();
        boolean b = categoryRepository.existsByNameIgnoreCase(category.getName().toUpperCase());
        assertThat(b).isTrue();
    }

    @Test
    void findAllActiveCategories() {
        Category active1 = Category.builder()
                .name("Java")
                .status(true)
                .build();

        Category active2 = Category.builder()
                .name("Spring")
                .status(true)
                .build();

        Category inactive = Category.builder()
                .name("Python")
                .status(false)
                .build();

        categoryRepository.saveAll(List.of(active1, active2, inactive));
        entityManager.flush();
        entityManager.clear();

        List<Category> result = categoryRepository.findAllActiveCategories();

        assertThat(result).hasSize(2).allMatch(c -> c.isStatus());
    }

    @Test
    void findAllWithSubcategory() {

        Category category_One = Category.builder()
                .name("Spring")
                .status(true)
                .build();

        Category category_two  = Category.builder()
                .name("java")
                .status(true)
                .build();
        categoryRepository.save(category_One);
        categoryRepository.save(category_two);

        SubCategory newSubCategory= SubCategory.builder().name("a").build();

        newSubCategory.setCategory(category_two);
        category_two.getSubCategories().add(newSubCategory);
        subCategoryRepository.save(newSubCategory);

        entityManager.flush();
        entityManager.clear();
        List<Category> allWithSubcategory = categoryRepository.findAllWithSubcategory();
        assertThat(allWithSubcategory).hasSize(2);
        assertThat(allWithSubcategory).extracting(category -> category.getName()).containsExactly("java","Spring");
        assertThat(allWithSubcategory.get(0).getSubCategories()).hasSize(1);
    }
}