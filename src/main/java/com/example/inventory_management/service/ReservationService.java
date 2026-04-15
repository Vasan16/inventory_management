package com.example.inventory_management.service;

import com.example.inventory_management.Dto.ConfirmReservationRequestDTO;
import com.example.inventory_management.Dto.ReservationDTO;
import com.example.inventory_management.Entity.Product;
import com.example.inventory_management.Entity.Reservation;
import com.example.inventory_management.mapper.ReservationMapper;
import com.example.inventory_management.repository.ProductRepo;
import com.example.inventory_management.repository.ReservationRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepo reservationRepo;

    private final ProductRepo productRepo;

    public ReservationService(ReservationRepo reservationRepo, ProductRepo productRepo) {
        this.reservationRepo = reservationRepo;
        this.productRepo = productRepo;
    }

    public List<ReservationDTO> listAllReservation() {
        List<Reservation> reservations = reservationRepo.findAll();

        List<ReservationDTO> reservationDTOList =
                reservations.stream().map(reservation -> ReservationMapper.reservationMapper.mapReservationToReservationDTO(reservation)).collect(Collectors.toList());

        return reservationDTOList;

    }

    public ReservationDTO addReservation(ReservationDTO reservationDTO){

        //Optional<Product> product = productRepo.findById(reservationDTO.getProductId());

        Product product = productRepo.findById(reservationDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getAvailableProducts() < reservationDTO.getQuantity()) {
            throw new RuntimeException("Product is out of stock");
        }

        product.setAvailableProducts(product.getAvailableProducts() - reservationDTO.getQuantity());

        Reservation reservation = new Reservation();

        reservation.setOrderId(System.currentTimeMillis());
        reservation.setQuantity(reservationDTO.getQuantity());
        reservation.setStatus(reservationDTO.getStatus());
        reservation.setProduct(product);


        Reservation savedReservation =
                reservationRepo.saveAndFlush((reservation));

        Product saveProduct = productRepo.saveAndFlush(product);

        return ReservationMapper.reservationMapper.mapReservationToReservationDTO(savedReservation);
    }

    public ConfirmReservationRequestDTO confirmReservation(Long id,
                                                           ConfirmReservationRequestDTO confirmReservationRequestDTO){
        Reservation reservation = reservationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));


        Product product =
                productRepo.findById(reservation.getProduct().getId()).orElseThrow(() -> new RuntimeException(
                        "Reservation not found"));

        if (reservation.getExpiresAt().plusMinutes(5).isBefore(LocalDateTime.now())) {
            product.setAvailableProducts(product.getAvailableProducts() + reservation.getQuantity());
            productRepo.saveAndFlush(product);
            reservationRepo.delete(reservation);
        }

        reservation.setStatus(confirmReservationRequestDTO.getStatus());

        System.out.println("Status: " + reservation.getStatus());

        Reservation savedReservation =
                reservationRepo.saveAndFlush((reservation));
        return ReservationMapper.reservationMapper.mapConfirmReservationToReservationDTO(savedReservation);
    }
}
