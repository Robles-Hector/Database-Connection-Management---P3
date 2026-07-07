package com.espe.sakilarental.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class RentalRequest {

    @NotEmpty(message = "Debe incluir al menos una película en la solicitud")
    @Valid
    private List<RentalItemRequest> items;

    public List<RentalItemRequest> getItems() { return items; }
    public void setItems(List<RentalItemRequest> items) { this.items = items; }
}