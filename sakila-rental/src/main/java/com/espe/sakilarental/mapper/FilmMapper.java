package com.espe.sakilarental.mapper;

import com.espe.sakilarental.dto.FilmResponse;
import com.espe.sakilarental.entity.Film;
import org.springframework.stereotype.Component;

@Component
public class FilmMapper {

    public FilmResponse toResponse(Film film, String categoryName,
                                    long totalStock, long rentedStock, long availableStock) {
        return new FilmResponse(
                film.getFilmId(),
                film.getTitle(),
                film.getDescription(),
                film.getReleaseYear(),
                film.getRentalDuration(),
                categoryName,
                film.getRentalRate(),
                totalStock,
                rentedStock,
                availableStock
        );
    }
}