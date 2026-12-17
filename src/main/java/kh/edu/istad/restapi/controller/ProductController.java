package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.ProductCreateRequest;
import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.dto.ProductUpdateRequest;
import kh.edu.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductResponse> getAll() {
        return productService.getAll();
    }

    @GetMapping("/pagination")
    public Page<ProductResponse> getAllWithPaging(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return productService.getAllWithPaging(pageNumber, pageSize);
    }

    @GetMapping("/available")
    public List<ProductResponse> findAvailableProducts(
            @RequestParam(defaultValue = "true") Boolean isAvailable,
            @RequestParam(defaultValue = "0") double minPrice
    ) {
        return productService.findAvailableProducts(isAvailable, minPrice);
    }

    @GetMapping("/exists")
    public boolean existsByName(@RequestParam String name) {
        return productService.existsByName(name);
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Integer id) {
        return productService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@RequestBody ProductCreateRequest productCreateRequest) {
        return productService.create(productCreateRequest);
    }

    @PutMapping("/{id}")
    public ProductResponse updateById(
            @PathVariable Integer id,
            @RequestBody ProductUpdateRequest productUpdateRequest
    ) {
        return productService.updateById(id, productUpdateRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Integer id) {
        productService.deleteById(id);
    }

}
