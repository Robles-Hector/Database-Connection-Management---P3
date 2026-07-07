package com.espe.sakilarental.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class RentalItemRequest {

    @NotNull(message = "El id de la película es obligatorio")
    private Integer filmId;

    @NotNull
    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    private Integer quantity;

    public Integer getFilmId() { return filmId; }
    public void setFilmId(Integer filmId) { this.filmId = filmId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}