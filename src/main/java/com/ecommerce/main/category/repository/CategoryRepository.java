package com.ecommerce.main.category.repository;

import com.ecommerce.main.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface CategoryRepository extends JpaRepository<Category, Long> {

    /// tested ///
    boolean existsByNameIgnoreCase(String name);

    /// tested ///
    @Query("""
                SELECT DISTINCT c
                FROM Category c
                WHERE c.status = true
            """)
    List<Category> findAllActiveCategories();

    @Query(""" 
            select distinct c 
            from Category c left join fetch c.subCategories order by c.createdAt desc """)

    List<Category> findAllWithSubcategory();

}
