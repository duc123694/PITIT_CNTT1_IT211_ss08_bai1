package com.bank.digital.repository;

import com.bank.digital.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    Optional<Product> findBySku(String sku);

    @Transactional
    @Modifying
    @Query("UPDATE Product p SET p.quantity=p.quantity+:quantity WHERE p.sku = :sku")
    int stockIn(@Param("sku") String sku, @Param("quantity") Integer quantity);


    @Transactional
    @Modifying
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku and p.quantity >= :quantity")
    int stockOut(@Param("sku") String sku, @Param("quantity") Integer quantity);
}
