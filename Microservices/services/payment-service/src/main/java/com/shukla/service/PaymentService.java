package com.shukla.service;

import com.shukla.payload.dto.PaymentDTO;
import com.shukla.payload.request.PaymentInitiateRequest;
import com.shukla.payload.request.PaymentVerifyRequest;
import com.shukla.payload.response.PaymentInitiateResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface PaymentService {

    PaymentInitiateResponse initiatePyment(PaymentInitiateRequest request);

    PaymentDTO verifyPayment(PaymentVerifyRequest request);

    Page<PaymentDTO> getAllPayments(Pageable pageable);

    Map<Long, PaymentDTO> getPaymentsByBookingIds(List<Long> bookingIds);
}
