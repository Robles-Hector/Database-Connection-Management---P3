package com.espe.sakilarental.controller;

import com.espe.sakilarental.dto.InventoryRequest;
import com.espe.sakilarental.dto.InventoryResponse;
import com.espe.sakilarental.service.InventoryService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Inventario", description = "Administración de copias físicas de películas")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/api/admin/inventory")
    public ResponseEntity<InventoryResponse> addCopies(@Valid @RequestBody InventoryRequest request) {
        InventoryResponse response = inventoryService.addCopies(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}