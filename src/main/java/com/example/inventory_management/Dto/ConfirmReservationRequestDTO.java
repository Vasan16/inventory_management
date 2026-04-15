package com.example.inventory_management.Dto;

import com.example.inventory_management.Entity.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConfirmReservationRequestDTO {

    private Long reservationId;

    private Status status;

    private LocalDateTime createdAt;
}
