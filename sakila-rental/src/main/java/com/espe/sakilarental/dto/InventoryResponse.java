package com.espe.sakilarental.dto;

public class InventoryResponse {

    private Integer filmId;
    private String title;
    private long totalStock;
    private long rentedStock;
    private long availableStock;
    private int addedCopies;

    public InventoryResponse(Integer filmId, String title, long totalStock,
                              long rentedStock, long availableStock, int addedCopies) {
        this.filmId = filmId;
        this.title = title;
        this.totalStock = totalStock;
        this.rentedStock = rentedStock;
        this.availableStock = availableStock;
        this.addedCopies = addedCopies;
    }

    public Integer getFilmId() { return filmId; }
    public String getTitle() { return title; }
    public long getTotalStock() { return totalStock; }
    public long getRentedStock() { return rentedStock; }
    public long getAvailableStock() { return availableStock; }
    public int getAddedCopies() { return addedCopies; }
}