package com.espe.sakilarental.repository;

import com.espe.sakilarental.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Integer> {

    List<Rental> findByUser_UserIdAndReturnDateIsNull(Integer userId);

    List<Rental> findByUser_UserIdOrderByRentalDateDesc(Integer userId);

    List<Rental> findByReturnDateIsNull();

    List<Rental> findByReturnDateIsNotNull();

    Optional<Rental> findByRentalIdAndUser_UserId(Integer rentalId, Integer userId);

    boolean existsByInventory_InventoryIdAndReturnDateIsNull(Integer inventoryId);
}