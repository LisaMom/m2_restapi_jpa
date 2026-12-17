package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.CategoryCreateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.dto.CategoryUpdateRequest;
import kh.edu.istad.restapi.mapper.CategoryMapper;
import kh.edu.istad.restapi.model.Category;
import kh.edu.istad.restapi.repository.CategoryRepository;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .toList();
    }

    @Override
    public Page<CategoryResponse> getAllWithPaging(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::mapCategoryToCategoryResponse);
    }

    @Override
    public CategoryResponse getById(Integer id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                ));
    }

    @Override
    public List<CategoryResponse> filterByName(String name, String direction) {
        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction)
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;
        Sort sort = Sort.by(sortDirection, "id", "name");
        return categoryRepository.filterCategories(name, sort)
                .stream()
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .toList();
    }

    @Override
    public CategoryResponse create(CategoryCreateRequest categoryCreateRequest) {
        Category category = categoryMapper.mapCategoryCreateRequestToCategory(categoryCreateRequest);
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.mapCategoryToCategoryResponse(savedCategory);
    }

    @Override
    public CategoryResponse updateById(Integer id, CategoryUpdateRequest categoryUpdateRequest) {
        Category category = findCategoryOrThrow(id);
        category.setName(categoryUpdateRequest.name());
        category.setIcon(categoryUpdateRequest.icon());
        Category updatedCategory = categoryRepository.save(category);
        return categoryMapper.mapCategoryToCategoryResponse(updatedCategory);
    }

    @Override
    public CategoryResponse updateIconById(Integer id, String icon) {
        findCategoryOrThrow(id);
        categoryRepository.updateCategoryIcon(id, icon);
        Category updatedCategory = findCategoryOrThrow(id);
        return categoryMapper.mapCategoryToCategoryResponse(updatedCategory);
    }

    @Override
    public void deleteById(Integer id) {
        Category category = findCategoryOrThrow(id);
        categoryRepository.delete(category);
    }

    @Override
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }

    private Category findCategoryOrThrow(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"
                ));
    }
}
