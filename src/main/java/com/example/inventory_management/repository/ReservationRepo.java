package com.example.inventory_management.repository;

import com.example.inventory_management.Entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepo extends JpaRepository<Reservation, Long> {


}
