package com.espe.sakilarental.service;

import com.espe.sakilarental.dto.InventoryRequest;
import com.espe.sakilarental.dto.InventoryResponse;
import com.espe.sakilarental.entity.Film;
import com.espe.sakilarental.entity.Inventory;
import com.espe.sakilarental.exception.ResourceNotFoundException;
import com.espe.sakilarental.repository.FilmRepository;
import com.espe.sakilarental.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final FilmRepository filmRepository;

    public InventoryService(InventoryRepository inventoryRepository, FilmRepository filmRepository) {
        this.inventoryRepository = inventoryRepository;
        this.filmRepository = filmRepository;
    }

    @Transactional
    public InventoryResponse addCopies(InventoryRequest request) {
        Film film = filmRepository.findById(request.getFilmId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Película con id " + request.getFilmId() + " no encontrada"));

        List<Inventory> newCopies = new ArrayList<>();
        for (int i = 0; i < request.getQuantity(); i++) {
            Inventory inventory = new Inventory();
            inventory.setFilm(film);
            newCopies.add(inventory);
        }
        inventoryRepository.saveAll(newCopies);

        long total = inventoryRepository.countByFilm_FilmId(film.getFilmId());
        long available = inventoryRepository.findAvailableByFilmId(film.getFilmId()).size();
        long rented = total - available;

        return new InventoryResponse(
                film.getFilmId(),
                film.getTitle(),
                total,
                rented,
                available,
                request.getQuantity()
        );
    }
}