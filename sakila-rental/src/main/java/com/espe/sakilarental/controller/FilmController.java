package com.espe.sakilarental.controller;

import com.espe.sakilarental.dto.FilmCreateRequest;
import com.espe.sakilarental.dto.FilmResponse;
import com.espe.sakilarental.dto.FilmUpdateRequest;
import com.espe.sakilarental.service.FilmService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Películas", description = "Consulta pública y administración de películas")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    // ---- Público ----

    @GetMapping("/api/films")
    public ResponseEntity<List<FilmResponse>> findAll(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Integer categoryId) {
        return ResponseEntity.ok(filmService.findAll(title, categoryId));
    }

    @GetMapping("/api/films/{id}")
    public ResponseEntity<FilmResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(filmService.findById(id));
    }

    @GetMapping("/api/films/{id}/availability")
    public ResponseEntity<FilmResponse> availability(@PathVariable Integer id) {
        // Reutiliza la misma respuesta: ya incluye totalStock/rentedStock/availableStock
        return ResponseEntity.ok(filmService.findById(id));
    }

    // ---- Administración ----

    @PostMapping("/api/admin/films")
    public ResponseEntity<FilmResponse> create(@Valid @RequestBody FilmCreateRequest request) {
        FilmResponse created = filmService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/api/admin/films/{id}")
    public ResponseEntity<FilmResponse> update(
            @PathVariable Integer id,
            @Valid @RequestBody FilmUpdateRequest request) {
        return ResponseEntity.ok(filmService.update(id, request));
    }

    @DeleteMapping("/api/admin/films/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        filmService.delete(id);
        return ResponseEntity.noContent().build();
    }
}