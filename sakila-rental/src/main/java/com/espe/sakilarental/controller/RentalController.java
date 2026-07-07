package com.espe.sakilarental.controller;

import com.espe.sakilarental.dto.AdminRentalResponse;
import com.espe.sakilarental.dto.RentalRequest;
import com.espe.sakilarental.dto.RentalResponse;
import com.espe.sakilarental.service.RentalService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Rentas", description = "Renta, historial y devolución de películas")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    // ---- Usuario autenticado ----

    @PostMapping("/api/rentals")
    public ResponseEntity<List<RentalResponse>> rent(@Valid @RequestBody RentalRequest request) {
        List<RentalResponse> response = rentalService.rent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/api/rentals/my-active-rentals")
    public ResponseEntity<List<RentalResponse>> myActiveRentals() {
        return ResponseEntity.ok(rentalService.myActiveRentals());
    }

    @GetMapping("/api/rentals/my-history")
    public ResponseEntity<List<RentalResponse>> myHistory() {
        return ResponseEntity.ok(rentalService.myHistory());
    }

    @PutMapping("/api/rentals/{rentalId}/return")
    public ResponseEntity<RentalResponse> returnRental(@PathVariable Integer rentalId) {
        return ResponseEntity.ok(rentalService.returnRental(rentalId));
    }

    // ---- Administración ----

    @GetMapping("/api/admin/rentals")
    public ResponseEntity<List<AdminRentalResponse>> findAll() {
        return ResponseEntity.ok(rentalService.findAll());
    }

    @GetMapping("/api/admin/rentals/active")
    public ResponseEntity<List<AdminRentalResponse>> findActive() {
        return ResponseEntity.ok(rentalService.findActive());
    }

    @GetMapping("/api/admin/rentals/returned")
    public ResponseEntity<List<AdminRentalResponse>> findReturned() {
        return ResponseEntity.ok(rentalService.findReturned());
    }

    @GetMapping("/api/admin/rentals/user/{userId}")
    public ResponseEntity<List<AdminRentalResponse>> findByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(rentalService.findByUser(userId));
    }
}