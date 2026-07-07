package com.espe.sakilarental.repository;

import com.espe.sakilarental.entity.FilmCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FilmCategoryRepository extends JpaRepository<FilmCategory, Integer> {

    Optional<FilmCategory> findByFilm_FilmId(Integer filmId);

    List<FilmCategory> findByCategory_CategoryId(Integer categoryId);

    boolean existsByCategory_CategoryId(Integer categoryId);

    void deleteByFilm_FilmId(Integer filmId);
}