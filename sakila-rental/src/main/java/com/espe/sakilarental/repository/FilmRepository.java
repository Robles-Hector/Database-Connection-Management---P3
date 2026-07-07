package com.espe.sakilarental.repository;

import com.espe.sakilarental.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Integer> {

    List<Film> findByTitleContainingIgnoreCase(String title);

}