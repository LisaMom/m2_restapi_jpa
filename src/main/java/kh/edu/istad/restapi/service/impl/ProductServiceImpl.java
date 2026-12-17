package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.ProductCreateRequest;
import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.dto.ProductUpdateRequest;
import kh.edu.istad.restapi.mapper.ProductMapper;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.model.Product;
import kh.edu.istad.restapi.repository.CategoryRepository;
import kh.edu.istad.restapi.repository.ProductRepository;
import kh.edu.istad.restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }

    @Override
    public Page<ProductResponse> getAllWithPaging(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return productRepository.findAll(pageable)
                .map(productMapper::mapProductToProductResponse);
    }

    @Override
    public ProductResponse getById(Integer id) {
        return productRepository.findById(id)
                .map(productMapper::mapProductToProductResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));
    }

    @Override
    public List<ProductResponse> findAvailableProducts(Boolean isAvailable, double minPrice) {
        return productRepository.findAvailableProduct(isAvailable, minPrice)
                .stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }

    @Override
    public ProductResponse create(ProductCreateRequest productCreateRequest) {
        Product product = productMapper.mapProductCreateRequestToProduct(productCreateRequest);
        if (product.getIsAvailable() == null) {
            product.setIsAvailable(true);
        }
        if (productCreateRequest.categoryId() != null) {
            product.setCategory(findCategoryOrThrow(productCreateRequest.categoryId()));
        }
        Product savedProduct = productRepository.save(product);
        return productMapper.mapProductToProductResponse(savedProduct);
    }

    @Override
    public ProductResponse updateById(Integer id, ProductUpdateRequest productUpdateRequest) {
        Product product = findProductOrThrow(id);
        product.setName(productUpdateRequest.name());
        product.setDescription(productUpdateRequest.description());
        product.setPrice(productUpdateRequest.price());
        product.setQuantity(productUpdateRequest.quantity());
        if (productUpdateRequest.isAvailable() != null) {
            product.setIsAvailable(productUpdateRequest.isAvailable());
        }
        if (productUpdateRequest.categoryId() != null) {
            product.setCategory(findCategoryOrThrow(productUpdateRequest.categoryId()));
        }
        Product updatedProduct = productRepository.save(product);
        return productMapper.mapProductToProductResponse(updatedProduct);
    }

    @Override
    public void deleteById(Integer id) {
        Product product = findProductOrThrow(id);
        productRepository.delete(product);
    }

    @Override
    public boolean existsByName(String name) {
        return productRepository.existsByName(name);
    }

    private Product findProductOrThrow(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));
    }

    private Category findCategoryOrThrow(Integer categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                ));
    }
}
