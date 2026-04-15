package com.example.inventory_management.mapper;

import com.example.inventory_management.Dto.ConfirmReservationRequestDTO;
import com.example.inventory_management.Dto.ReservationDTO;
import com.example.inventory_management.Entity.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    ReservationMapper reservationMapper = Mappers.getMapper(ReservationMapper.class);

    Reservation mapReservationDTOToReservation(ReservationDTO reservationDTO);
    ReservationDTO mapReservationToReservationDTO(Reservation reservation);
    ConfirmReservationRequestDTO mapConfirmReservationToReservationDTO(Reservation reservation);
}
