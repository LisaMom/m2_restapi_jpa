package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CategoryCreateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.dto.CategoryUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getAll();

    Page<CategoryResponse> getAllWithPaging(int pageNumber, int pageSize);

    CategoryResponse getById(Integer id);

    List<CategoryResponse> filterByName(String name, String direction);

    CategoryResponse create(CategoryCreateRequest categoryCreateRequest);

    CategoryResponse updateById(Integer id, CategoryUpdateRequest categoryUpdateRequest);

    CategoryResponse updateIconById(Integer id, String icon);

    void deleteById(Integer id);

    boolean existsByName(String name);

}
