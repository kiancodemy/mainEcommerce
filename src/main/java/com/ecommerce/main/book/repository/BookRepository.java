package com.ecommerce.main.book.repository;

import com.ecommerce.main.book.dto.BookResponseByYear;
import com.ecommerce.main.book.dto.latestBook.LatestBooksProjection;
import com.ecommerce.main.book.entity.Book;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long>, JpaSpecificationExecutor<Book> {

    @Query("SELECT s from Book s WHERE s.id=?1 AND s.status=true")
    Optional<Book> findByIdAndStatusTrue(Integer id);

    /// tested///
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM Book b WHERE b.id=?1")
    Optional<Book> findByIdLocked(Long id);


    /// tested///
    @Query("SELECT distinct b FROM Book b LEFT JOIN FETCH b.category LEFT JOIN FETCH b.subCategory WHERE b.id = :id")
    Optional<Book> findByID(@Param("id") Long id);



    /// tested ///
    @Query("""
                SELECT new com.ecommerce.main.book.dto.BookResponseByYear(b.publicationYear,count(b),sum(count(b)) over())
                  FROM Book b GROUP BY b.publicationYear order by b.publicationYear asc 
            """)
    List<BookResponseByYear> findByYear();


    @Query(value = """
            select * from(select b.id as id,b.title as title,b.cover_image_url as coverImageUrl,b.price as price,c.name as categoryName,
             row_number() over (
             PARTITION BY c.id
             order by b.created_at desc ) as rn
              from books b 
                         join category c on c.id=b.category_id and c.status=true where b.stock>0 ) as ranked
                         where rn<=4
            
            
                         order by categoryName,id desc """,nativeQuery = true)
            

    List<LatestBooksProjection> latestBookByCategoryId();
}