package com.espe.sakilarental.mapper;

import com.espe.sakilarental.dto.AdminRentalResponse;
import com.espe.sakilarental.dto.RentalResponse;
import com.espe.sakilarental.entity.Rental;
import org.springframework.stereotype.Component;

@Component
public class RentalMapper {

    public RentalResponse toResponse(Rental rental) {
        return new RentalResponse(
                rental.getRentalId(),
                rental.getInventory().getFilm().getFilmId(),
                rental.getInventory().getFilm().getTitle(),
                rental.getInventory().getInventoryId(),
                rental.getRentalDate(),
                rental.getReturnDate(),
                rental.isActive() ? "RENTED" : "RETURNED"
        );
    }

    public AdminRentalResponse toAdminResponse(Rental rental) {
        return new AdminRentalResponse(
                rental.getRentalId(),
                rental.getUser().getUsername(),
                rental.getInventory().getFilm().getFilmId(),
                rental.getInventory().getFilm().getTitle(),
                rental.getInventory().getInventoryId(),
                rental.getRentalDate(),
                rental.getReturnDate(),
                rental.isActive() ? "RENTED" : "RETURNED"
        );
    }
}