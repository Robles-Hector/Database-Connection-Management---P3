package com.espe.sakilarental.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "film_category")
public class FilmCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "film_category_id")
    private Integer filmCategoryId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "film_id", nullable = false, unique = true)
    private Film film;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "last_update", nullable = false)
    private LocalDateTime lastUpdate;

    @PrePersist
    @PreUpdate
    protected void touch() {
        this.lastUpdate = LocalDateTime.now();
    }

    public FilmCategory() {}

    public Integer getFilmCategoryId() { return filmCategoryId; }
    public void setFilmCategoryId(Integer filmCategoryId) { this.filmCategoryId = filmCategoryId; }

    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public LocalDateTime getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(LocalDateTime lastUpdate) { this.lastUpdate = lastUpdate; }
}