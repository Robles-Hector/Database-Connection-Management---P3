package com.espe.sakilarental.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class FilmCreateRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 150)
    private String title;

    private String description;

    @Min(value = 1900, message = "El año de lanzamiento no es válido")
    private Integer releaseYear;

    @NotNull
    @Min(value = 1, message = "La duración de renta debe ser al menos 1 día")
    private Integer rentalDuration;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "La tarifa debe ser mayor a 0")
    private BigDecimal rentalRate;

    @NotNull(message = "La categoría es obligatoria")
    private Integer categoryId;

    @NotNull
    @Min(value = 1, message = "El stock inicial debe ser mayor a 0")
    private Integer initialStock;

    // getters y setters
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
    public Integer getInitialStock() { return initialStock; }
    public void setInitialStock(Integer initialStock) { this.initialStock = initialStock; }
}