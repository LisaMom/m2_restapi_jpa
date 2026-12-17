
package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test // This is a unit test for the findAvailableProducts
    void testFindAvailableProducts() {
        List<Product> products = productRepository.findAvailableProduct(
                true,
                10
        );

        products.forEach(product -> {
            IO.println("Product found: " + product.getId() + " - " + product.getName());
        });
    }

}
