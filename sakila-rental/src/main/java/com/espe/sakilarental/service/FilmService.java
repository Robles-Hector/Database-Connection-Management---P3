package com.espe.sakilarental.service;

import com.espe.sakilarental.dto.FilmCreateRequest;
import com.espe.sakilarental.dto.FilmResponse;
import com.espe.sakilarental.dto.FilmUpdateRequest;
import com.espe.sakilarental.entity.Category;
import com.espe.sakilarental.entity.Film;
import com.espe.sakilarental.entity.FilmCategory;
import com.espe.sakilarental.entity.Inventory;
import com.espe.sakilarental.exception.ConflictException;
import com.espe.sakilarental.exception.ResourceNotFoundException;
import com.espe.sakilarental.mapper.FilmMapper;
import com.espe.sakilarental.repository.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class FilmService {

    private final FilmRepository filmRepository;
    private final CategoryRepository categoryRepository;
    private final FilmCategoryRepository filmCategoryRepository;
    private final InventoryRepository inventoryRepository;
    private final RentalRepository rentalRepository;
    private final FilmMapper filmMapper;

    public FilmService(
            FilmRepository filmRepository,
            CategoryRepository categoryRepository,
            FilmCategoryRepository filmCategoryRepository,
            InventoryRepository inventoryRepository,
            RentalRepository rentalRepository,
            FilmMapper filmMapper) {
        this.filmRepository = filmRepository;
        this.categoryRepository = categoryRepository;
        this.filmCategoryRepository = filmCategoryRepository;
        this.inventoryRepository = inventoryRepository;
        this.rentalRepository = rentalRepository;
        this.filmMapper = filmMapper;
    }

    // ---- CREATE (transacción: película + categoría + inventario) ----
    @Transactional
    public FilmResponse create(FilmCreateRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Categoría con id " + request.getCategoryId() + " no encontrada"));

        Film film = new Film();
        film.setTitle(request.getTitle().trim());
        film.setDescription(request.getDescription());
        film.setReleaseYear(request.getReleaseYear());
        film.setRentalDuration(request.getRentalDuration());
        film.setRentalRate(request.getRentalRate());
        Film savedFilm = filmRepository.save(film);

        FilmCategory filmCategory = new FilmCategory();
        filmCategory.setFilm(savedFilm);
        filmCategory.setCategory(category);
        filmCategoryRepository.save(filmCategory);

        List<Inventory> copies = new ArrayList<>();
        for (int i = 0; i < request.getInitialStock(); i++) {
            Inventory inventory = new Inventory();
            inventory.setFilm(savedFilm);
            copies.add(inventory);
        }
        inventoryRepository.saveAll(copies);

        return buildResponse(savedFilm, category.getName());
    }

    // ---- READ ----
    @Transactional(readOnly = true)
    public List<FilmResponse> findAll(String title, Integer categoryId) {
        List<Film> films;

        if (categoryId != null) {
            List<Integer> filmIds = filmCategoryRepository.findByCategory_CategoryId(categoryId)
                    .stream()
                    .map(fc -> fc.getFilm().getFilmId())
                    .toList();
            films = filmRepository.findAllById(filmIds);
        } else if (title != null && !title.isBlank()) {
            films = filmRepository.findByTitleContainingIgnoreCase(title);
        } else {
            films = filmRepository.findAll();
        }

        return films.stream().map(this::toResponseWithCategory).toList();
    }

    @Transactional(readOnly = true)
    public FilmResponse findById(Integer id) {
        Film film = findEntityById(id);
        return toResponseWithCategory(film);
    }

    // ---- UPDATE ----
    @Transactional
    public FilmResponse update(Integer id, FilmUpdateRequest request) {
        Film film = findEntityById(id);

        Category newCategory = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Categoría con id " + request.getCategoryId() + " no encontrada"));

        film.setTitle(request.getTitle().trim());
        film.setDescription(request.getDescription());
        film.setReleaseYear(request.getReleaseYear());
        film.setRentalDuration(request.getRentalDuration());
        film.setRentalRate(request.getRentalRate());
        filmRepository.save(film);

        FilmCategory filmCategory = filmCategoryRepository.findByFilm_FilmId(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Relación película-categoría no encontrada para el film " + id));

        if (!filmCategory.getCategory().getCategoryId().equals(newCategory.getCategoryId())) {
            filmCategory.setCategory(newCategory);
            filmCategoryRepository.save(filmCategory);
        }

        return buildResponse(film, newCategory.getName());
    }

    // ---- DELETE ----
    @Transactional
    public void delete(Integer id) {
        Film film = findEntityById(id);

        boolean hasInventory = inventoryRepository.existsByFilm_FilmId(id);
        if (hasInventory) {
            throw new ConflictException(
                    "No se puede eliminar la película '" + film.getTitle() +
                    "' porque tiene inventario o rentas asociadas"
            );
        }

        filmCategoryRepository.deleteByFilm_FilmId(id);

        try {
            filmRepository.delete(film);
        } catch (DataIntegrityViolationException e) {
            throw new ConflictException(
                    "No se puede eliminar la película '" + film.getTitle() +
                    "' por restricciones de integridad en la base de datos"
            );
        }
    }

    // ---- Helpers internos ----

    private Film findEntityById(Integer id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Película con id " + id + " no encontrada"));
    }

    private FilmResponse toResponseWithCategory(Film film) {
        String categoryName = filmCategoryRepository.findByFilm_FilmId(film.getFilmId())
                .map(fc -> fc.getCategory().getName())
                .orElse("Sin categoría");
        return buildResponse(film, categoryName);
    }

    private FilmResponse buildResponse(Film film, String categoryName) {
        long total = inventoryRepository.countByFilm_FilmId(film.getFilmId());
        long available = inventoryRepository.findAvailableByFilmId(film.getFilmId()).size();
        long rented = total - available;

        return filmMapper.toResponse(film, categoryName, total, rented, available);
    }
}