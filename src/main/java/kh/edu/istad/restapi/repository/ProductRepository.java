
package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // JPQL Query
    @Query("""
            SELECT p
            FROM Product p
            WHERE p.isAvailable = :isAvailable
            AND p.price >= :price
            """)
    List<Product> findAvailableProduct(
            @Param("isAvailable") Boolean isAvailable,
            @Param("price") double price
    );

    boolean existsByName(String name);

}
