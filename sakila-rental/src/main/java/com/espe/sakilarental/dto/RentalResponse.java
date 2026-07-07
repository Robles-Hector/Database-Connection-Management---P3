package com.espe.sakilarental.dto;

import java.time.LocalDateTime;

public class RentalResponse {

    private Integer rentalId;
    private Integer filmId;
    private String title;
    private Integer inventoryId;
    private LocalDateTime rentalDate;
    private LocalDateTime returnDate;
    private String status;

    public RentalResponse(Integer rentalId, Integer filmId, String title, Integer inventoryId,
                           LocalDateTime rentalDate, LocalDateTime returnDate, String status) {
        this.rentalId = rentalId;
        this.filmId = filmId;
        this.title = title;
        this.inventoryId = inventoryId;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public Integer getRentalId() { return rentalId; }
    public Integer getFilmId() { return filmId; }
    public String getTitle() { return title; }
    public Integer getInventoryId() { return inventoryId; }
    public LocalDateTime getRentalDate() { return rentalDate; }
    public LocalDateTime getReturnDate() { return returnDate; }
    public String getStatus() { return status; }
}