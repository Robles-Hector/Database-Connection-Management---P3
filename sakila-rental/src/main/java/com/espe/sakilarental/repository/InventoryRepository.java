package com.espe.sakilarental.repository;

import com.espe.sakilarental.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {

    List<Inventory> findByFilm_FilmId(Integer filmId);

    long countByFilm_FilmId(Integer filmId);

    // Stock disponible = inventario del film SIN renta activa (return_date IS NULL)
    @Query("""
        SELECT i FROM Inventory i
        WHERE i.film.filmId = :filmId
        AND NOT EXISTS (
            SELECT 1 FROM Rental r
            WHERE r.inventory = i AND r.returnDate IS NULL
        )
    """)
    List<Inventory> findAvailableByFilmId(@Param("filmId") Integer filmId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT i FROM Inventory i
        WHERE i.film.filmId = :filmId
        AND NOT EXISTS (
            SELECT 1 FROM Rental r
            WHERE r.inventory = i AND r.returnDate IS NULL
        )
    """)
    List<Inventory> findAvailableByFilmIdForUpdate(@Param("filmId") Integer filmId);

    boolean existsByFilm_FilmId(Integer filmId);

    void deleteByFilm_FilmId(Integer filmId);
}