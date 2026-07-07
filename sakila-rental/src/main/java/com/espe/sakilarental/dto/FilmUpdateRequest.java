package com.espe.sakilarental.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class FilmUpdateRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 150)
    private String title;

    private String description;

    @Min(1900)
    private Integer releaseYear;

    @NotNull
    @Min(1)
    private Integer rentalDuration;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal rentalRate;

    @NotNull(message = "La categoría es obligatoria")
    private Integer categoryId;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }
    public Integer getRentalDuration() { return rentalDuration; }
    public void setRentalDuration(Integer rentalDuration) { this.rentalDuration = rentalDuration; }
    public BigDecimal getRentalRate() { return rentalRate; }
    public void setRentalRate(BigDecimal rentalRate) { this.rentalRate = rentalRate; }
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
}