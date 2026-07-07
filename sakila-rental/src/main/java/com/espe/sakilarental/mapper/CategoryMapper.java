package com.espe.sakilarental.mapper;

import com.espe.sakilarental.dto.CategoryResponse;
import com.espe.sakilarental.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getCategoryId(),
                category.getName(),
                category.getLastUpdate()
        );
    }
}