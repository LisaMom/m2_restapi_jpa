package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.ProductCreateRequest;
import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.dto.ProductUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    List<ProductResponse> getAll();

    Page<ProductResponse> getAllWithPaging(int pageNumber, int pageSize);

    ProductResponse getById(Integer id);

    List<ProductResponse> findAvailableProducts(Boolean isAvailable, double minPrice);

    ProductResponse create(ProductCreateRequest productCreateRequest);

    ProductResponse updateById(Integer id, ProductUpdateRequest productUpdateRequest);

    void deleteById(Integer id);

    boolean existsByName(String name);

}
