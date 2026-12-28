package com.ecommerce.main.address.respositroy;
import com.ecommerce.main.address.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {

    ///tested//
    @Query("select a from Address a where a.userId=?1 order by a.createdAt desc")
    List<Address> findByUserIdOrderByCreatedAtDesc(Long userId);

    ///tested//
    Optional<Address> findByIdAndUserId(Long id, Long userId);


}