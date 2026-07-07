package com.espe.sakilarental.dto;

import java.math.BigDecimal;

public class FilmResponse {

    private Integer filmId;
    private String title;
    private String description;
    private Integer releaseYear;
    private Integer rentalDuration;
    private String category;
    private BigDecimal rentalRate;
    private long totalStock;
    private long rentedStock;
    private long availableStock;

    public FilmResponse(Integer filmId, String title, String description, Integer releaseYear,
                         Integer rentalDuration, String category, BigDecimal rentalRate,
                         long totalStock, long rentedStock, long availableStock) {
        this.filmId = filmId;
        this.title = title;
        this.description = description;
        this.releaseYear = releaseYear;
        this.rentalDuration = rentalDuration;
        this.category = category;
        this.rentalRate = rentalRate;
        this.totalStock = totalStock;
        this.rentedStock = rentedStock;
        this.availableStock = availableStock;
    }

    public Integer getFilmId() { return filmId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Integer getReleaseYear() { return releaseYear; }
    public Integer getRentalDuration() { return rentalDuration; }
    public String getCategory() { return category; }
    public BigDecimal getRentalRate() { return rentalRate; }
    public long getTotalStock() { return totalStock; }
    public long getRentedStock() { return rentedStock; }
    public long getAvailableStock() { return availableStock; }
}