package com.espe.sakilarental.service;

import com.espe.sakilarental.dto.CategoryRequest;
import com.espe.sakilarental.dto.CategoryResponse;
import com.espe.sakilarental.entity.Category;
import com.espe.sakilarental.exception.ConflictException;
import com.espe.sakilarental.exception.ResourceNotFoundException;
import com.espe.sakilarental.mapper.CategoryMapper;
import com.espe.sakilarental.repository.CategoryRepository;
import com.espe.sakilarental.repository.FilmCategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final FilmCategoryRepository filmCategoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(
            CategoryRepository categoryRepository,
            FilmCategoryRepository filmCategoryRepository,
            CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.filmCategoryRepository = filmCategoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        String name = request.getName().trim();

        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new ConflictException("Ya existe una categoría con el nombre '" + name + "'");
        }

        Category category = new Category();
        category.setName(name);

        Category saved = categoryRepository.save(category);
        return categoryMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponse findById(Integer id) {
        Category category = findEntityById(id);
        return categoryMapper.toResponse(category);
    }

    @Transactional
    public CategoryResponse update(Integer id, CategoryRequest request) {
        Category category = findEntityById(id);
        String newName = request.getName().trim();

        boolean nameChanged = !category.getName().equalsIgnoreCase(newName);
        if (nameChanged && categoryRepository.existsByNameIgnoreCase(newName)) {
            throw new ConflictException("Ya existe una categoría con el nombre '" + newName + "'");
        }

        category.setName(newName);
        Category updated = categoryRepository.save(category);
        return categoryMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Integer id) {
        Category category = findEntityById(id);

        boolean hasFilms = filmCategoryRepository.existsByCategory_CategoryId(id);
        if (hasFilms) {
            throw new ConflictException(
                    "No se puede eliminar la categoría '" + category.getName() +
                    "' porque tiene películas asociadas"
            );
        }

        categoryRepository.delete(category);
    }

    private Category findEntityById(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría con id " + id + " no encontrada"));
    }
}