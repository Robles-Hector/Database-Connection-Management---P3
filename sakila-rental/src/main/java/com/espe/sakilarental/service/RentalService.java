package com.espe.sakilarental.service;

import com.espe.sakilarental.dto.*;
import com.espe.sakilarental.entity.Film;
import com.espe.sakilarental.entity.Inventory;
import com.espe.sakilarental.entity.Rental;
import com.espe.sakilarental.entity.User;
import com.espe.sakilarental.exception.BadRequestException;
import com.espe.sakilarental.exception.ConflictException;
import com.espe.sakilarental.exception.ResourceNotFoundException;
import com.espe.sakilarental.exception.UnauthorizedException;
import com.espe.sakilarental.mapper.RentalMapper;
import com.espe.sakilarental.repository.FilmRepository;
import com.espe.sakilarental.repository.InventoryRepository;
import com.espe.sakilarental.repository.RentalRepository;
import com.espe.sakilarental.security.AuthenticatedUserProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final InventoryRepository inventoryRepository;
    private final FilmRepository filmRepository;
    private final AuthenticatedUserProvider authenticatedUserProvider;
    private final RentalMapper rentalMapper;

    public RentalService(
            RentalRepository rentalRepository,
            InventoryRepository inventoryRepository,
            FilmRepository filmRepository,
            AuthenticatedUserProvider authenticatedUserProvider,
            RentalMapper rentalMapper) {
        this.rentalRepository = rentalRepository;
        this.inventoryRepository = inventoryRepository;
        this.filmRepository = filmRepository;
        this.authenticatedUserProvider = authenticatedUserProvider;
        this.rentalMapper = rentalMapper;
    }

    /**
     * Renta una o varias películas en una sola transacción.
     * Si alguna película no tiene stock suficiente, TODA la operación se revierte.
     */
    @Transactional
    public List<RentalResponse> rent(RentalRequest request) {
        User user = authenticatedUserProvider.getCurrentUser();

        List<RentalItemRequest> items = request.getItems();

        // 1. Validar que no haya películas duplicadas en el mismo request
        Set<Integer> filmIds = items.stream()
                .map(RentalItemRequest::getFilmId)
                .collect(Collectors.toSet());
        if (filmIds.size() != items.size()) {
            throw new BadRequestException("No se puede solicitar la misma película más de una vez en el mismo pedido");
        }

        // 2. Procesar en orden ascendente de filmId para evitar deadlocks
        //    entre transacciones concurrentes que rentan las mismas películas.
        List<RentalItemRequest> sortedItems = items.stream()
                .sorted(Comparator.comparing(RentalItemRequest::getFilmId))
                .toList();

        List<Rental> rentalsToSave = new ArrayList<>();

        for (RentalItemRequest item : sortedItems) {
            if (item.getQuantity() <= 0) {
                throw new BadRequestException("La cantidad para la película " + item.getFilmId() + " debe ser mayor a 0");
            }

            Film film = filmRepository.findById(item.getFilmId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Película con id " + item.getFilmId() + " no encontrada"));

            // Bloqueo pesimista: mientras esta transacción esté abierta, ninguna otra
            // puede leer/tomar estas mismas filas de inventario disponible.
            List<Inventory> available = inventoryRepository.findAvailableByFilmIdForUpdate(film.getFilmId());

            if (available.size() < item.getQuantity()) {
                throw new ConflictException(
                        "La película '" + film.getTitle() + "' solo tiene " + available.size() +
                        " copia(s) disponible(s)"
                );
            }

            for (int i = 0; i < item.getQuantity(); i++) {
                Rental rental = new Rental();
                rental.setInventory(available.get(i));
                rental.setUser(user);
                rentalsToSave.add(rental);
            }
        }

        // 3. Solo si TODO fue validado, se guarda. Si cualquier paso anterior
        //    lanzó una excepción, Spring revierte automáticamente la transacción
        //    y ningún INSERT llega a confirmarse.
        List<Rental> saved = rentalRepository.saveAll(rentalsToSave);

        return saved.stream().map(rentalMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<RentalResponse> myActiveRentals() {
        User user = authenticatedUserProvider.getCurrentUser();
        return rentalRepository.findByUser_UserIdAndReturnDateIsNull(user.getUserId())
                .stream().map(rentalMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<RentalResponse> myHistory() {
        User user = authenticatedUserProvider.getCurrentUser();
        return rentalRepository.findByUser_UserIdOrderByRentalDateDesc(user.getUserId())
                .stream().map(rentalMapper::toResponse).toList();
    }

    @Transactional
    public RentalResponse returnRental(Integer rentalId) {
        User user = authenticatedUserProvider.getCurrentUser();

        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new ResourceNotFoundException("Renta con id " + rentalId + " no encontrada"));

        if (!rental.getUser().getUserId().equals(user.getUserId())) {
            throw new UnauthorizedException("Esta renta no pertenece al usuario autenticado");
        }

        if (!rental.isActive()) {
            throw new ConflictException("Esta renta ya fue devuelta anteriormente");
        }

        rental.setReturnDate(LocalDateTime.now());
        Rental updated = rentalRepository.save(rental);

        return rentalMapper.toResponse(updated);
    }

    // ---- Consultas administrativas ----

    @Transactional(readOnly = true)
    public List<AdminRentalResponse> findAll() {
        return rentalRepository.findAll().stream().map(rentalMapper::toAdminResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<AdminRentalResponse> findActive() {
        return rentalRepository.findByReturnDateIsNull().stream().map(rentalMapper::toAdminResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<AdminRentalResponse> findReturned() {
        return rentalRepository.findByReturnDateIsNotNull().stream().map(rentalMapper::toAdminResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<AdminRentalResponse> findByUser(Integer userId) {
        return rentalRepository.findByUser_UserIdOrderByRentalDateDesc(userId)
                .stream().map(rentalMapper::toAdminResponse).toList();
    }
}