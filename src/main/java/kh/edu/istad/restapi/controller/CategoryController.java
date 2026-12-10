package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.CategoryCreateRequest;
import kh.edu.istad.restapi.dto.CategoryResponse;
import kh.edu.istad.restapi.dto.CategoryUpdateRequest;
import kh.edu.istad.restapi.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getAll() {
        return categoryService.getAll();
    }

    @GetMapping("/pagination")
    public Page<CategoryResponse> getAllWithPaging(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return categoryService.getAllWithPaging(pageNumber, pageSize);
    }

    @GetMapping("/filter")
    public List<CategoryResponse> filterByName(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return categoryService.filterByName(name, direction);
    }

    @GetMapping("/exists")
    public boolean existsByName(@RequestParam String name) {
        return categoryService.existsByName(name);
    }

    @GetMapping("/{id}")
    public CategoryResponse getById(@PathVariable Integer id) {
        return categoryService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse create(@RequestBody CategoryCreateRequest categoryCreateRequest) {
        return categoryService.create(categoryCreateRequest);
    }

    @PutMapping("/{id}")
    public CategoryResponse updateById(
            @PathVariable Integer id,
            @RequestBody CategoryUpdateRequest categoryUpdateRequest
    ) {
        return categoryService.updateById(id, categoryUpdateRequest);
    }

    @PatchMapping("/{id}/icon")
    public CategoryResponse updateIconById(
            @PathVariable Integer id,
            @RequestParam String icon
    ) {
        return categoryService.updateIconById(id, icon);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Integer id) {
        categoryService.deleteById(id);
    }

}
