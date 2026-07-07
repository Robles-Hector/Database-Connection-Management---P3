package com.espe.sakilarental.dto;

import java.time.LocalDateTime;

public class CategoryResponse {

    private Integer categoryId;
    private String name;
    private LocalDateTime lastUpdate;

    public CategoryResponse(Integer categoryId, String name, LocalDateTime lastUpdate) {
        this.categoryId = categoryId;
        this.name = name;
        this.lastUpdate = lastUpdate;
    }

    public Integer getCategoryId() { return categoryId; }
    public String getName() { return name; }
    public LocalDateTime getLastUpdate() { return lastUpdate; }
}