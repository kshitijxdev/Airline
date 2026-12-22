package com.shukla.mapper;

import com.shukla.model.Payment;
import com.shukla.payload.dto.PaymentDTO;

import java.time.ZoneId;

public class PaymentMapper {

    public static PaymentDTO toDto(Payment payment) {
        if (payment == null) return null;

        PaymentDTO dto = new PaymentDTO();
        dto.setId(payment.getId());
        dto.setGateway(payment.getProvider());
        dto.setAmount(payment.getAmount() != null ? payment.getAmount()
                .longValue() : null);
        dto.setStatus(payment.getStatus());
        dto.setUserId(payment.getUserId());
        dto.setBookindId(payment.getBookingId());

        if (payment.getPaidAt() != null) {
            dto.setCompletedAt(payment.getCreatedAt().atZone(ZoneId
                    .systemDefault()).toLocalDateTime());

        }

        if (payment.getCreatedAt() != null) {
            dto.setCreatedAt(payment.getCreatedAt().atZone(ZoneId
                    .systemDefault()).toLocalDateTime());

            dto.setInitiatedAt(payment.getCreatedAt().atZone(ZoneId
                    .systemDefault()).toLocalDateTime());

        }

        if (payment.getUpdatedAt() != null) {
            dto.setUpdatedAt(payment.getUpdatedAt().atZone(ZoneId
                    .systemDefault()).toLocalDateTime());
        }

        return dto;
    }

}
