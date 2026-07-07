package com.espe.sakilarental.dto;

import java.time.LocalDateTime;

public class AdminRentalResponse {

    private Integer rentalId;
    private String username;
    private Integer filmId;
    private String title;
    private Integer inventoryId;
    private LocalDateTime rentalDate;
    private LocalDateTime returnDate;
    private String status;

    public AdminRentalResponse(Integer rentalId, String username, Integer filmId, String title,
                                Integer inventoryId, LocalDateTime rentalDate,
                                LocalDateTime returnDate, String status) {
        this.rentalId = rentalId;
        this.username = username;
        this.filmId = filmId;
        this.title = title;
        this.inventoryId = inventoryId;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public Integer getRentalId() { return rentalId; }
    public String getUsername() { return username; }
    public Integer getFilmId() { return filmId; }
    public String getTitle() { return title; }
    public Integer getInventoryId() { return inventoryId; }
    public LocalDateTime getRentalDate() { return rentalDate; }
    public LocalDateTime getReturnDate() { return returnDate; }
    public String getStatus() { return status; }
}