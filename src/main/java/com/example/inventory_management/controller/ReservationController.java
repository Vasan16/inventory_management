package com.example.inventory_management.controller;

import com.example.inventory_management.Dto.ConfirmReservationRequestDTO;
import com.example.inventory_management.Dto.ProductDTO;
import com.example.inventory_management.Dto.ReservationDTO;
import com.example.inventory_management.service.ProductService;
import com.example.inventory_management.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {this.reservationService = reservationService;}

    @GetMapping("/reservation")
    public ResponseEntity<List<ReservationDTO>> getReservations(){
        List<ReservationDTO> allReservations = reservationService.listAllReservation();
        return new ResponseEntity<>(allReservations, HttpStatus.OK);
    }

    @PostMapping("/reservation")
    public ResponseEntity<ReservationDTO> saveReservation(@RequestBody ReservationDTO reservationDTO){
        ReservationDTO reservationAdded = reservationService.addReservation(reservationDTO);
        return new ResponseEntity<>(reservationAdded, HttpStatus.CREATED);
    }

    @PostMapping("/reservation/{id}")
    public ResponseEntity<ConfirmReservationRequestDTO> confimrReservation(@PathVariable Long id,
                                                          @RequestBody ConfirmReservationRequestDTO confirmReservationRequestDTO){
        ConfirmReservationRequestDTO reservationConfirmed =
                reservationService.confirmReservation(id, confirmReservationRequestDTO);
        return new ResponseEntity<>(reservationConfirmed, HttpStatus.OK);
    }
}
