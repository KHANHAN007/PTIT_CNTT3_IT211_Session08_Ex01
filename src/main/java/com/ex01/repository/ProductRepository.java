package com.ex01.repository;

import com.ex01.dto.InspectInventoryResponse;
import com.ex01.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    @Modifying
    @Query("""
            UPDATE Product p
            SET p.quantity = p.quantity + :quantity
            WHERE p.sku = :sku
            """)
    int stockInBySku(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );

    @Modifying
    @Query("""
            UPDATE Product p
            SET p.quantity = p.quantity - :quantity
            WHERE p.sku = :sku
              AND p.quantity >= :quantity
            """)
    int stockOutBySku(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );

    @Query("""
            SELECT new com.ex01.dto.InspectInventoryResponse(
                COALESCE(SUM(p.quantity), 0),
                COALESCE(SUM(p.quantity * p.price), 0)
            )
            FROM Product p
            """)
    InspectInventoryResponse inspectInventory();
}