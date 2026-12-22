package com.shukla.service.impl;

import com.shukla.enums.PaymentGateway;
import com.shukla.enums.PaymentStatus;
import com.shukla.mapper.PaymentMapper;
import com.shukla.model.Payment;
import com.shukla.payload.dto.PaymentDTO;
import com.shukla.payload.request.PaymentInitiateRequest;
import com.shukla.payload.request.PaymentVerifyRequest;
import com.shukla.payload.response.PaymentInitiateResponse;
import com.shukla.repository.PaymentRepository;
import com.shukla.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    @Override
    public PaymentInitiateResponse initiatePyment
            (PaymentInitiateRequest request) {
        paymentRepository.findByBookingId(request.getBookingId())
                .ifPresent(payment -> {
                    if(payment.getStatus()== PaymentStatus.SUCCESS){
                        throw new RuntimeException
                                ("Payment already completed " +
                                        "for this booking");
                    }
                });
        Payment payment = Payment.builder()
                .userId(request.getUserId())
                .bookingId(request.getBookingId())
                .amount(request.getAmount())
                .provider(request.getGateway())
                .status(PaymentStatus.PENDING)
                .transactionId(generateTransactionId())
                .build();

        payment = paymentRepository.save(payment);

        PaymentInitiateResponse response = PaymentInitiateResponse.builder()
                .paymentId(payment.getId())
                .gateway(request.getGateway())
                .transactionId(payment.getTransactionId())
                .amount(request.getAmount())
                .description(request.getDescription())
                .success(true)
                .message("Payment initiated successfully")
                .build();

        if(request.getGateway()== PaymentGateway.RAZORPAY){
//            todo: fetch user details using feign client

//            todo: create razorpay payment link using razorpay service

//            todo: set payment link to payment initiate response
        }
        return response;
    }

    @Override
    public PaymentDTO verifyPayment(PaymentVerifyRequest request) {
        return null;
    }

    @Override
    public Page<PaymentDTO> getAllPayments(Pageable pageable) {
        return paymentRepository.findAll(pageable)
                .map(PaymentMapper::toDto);
    }

    @Override
    public Map<Long, PaymentDTO> getPaymentsByBookingIds
            (List<Long> bookingIds) {
        return paymentRepository.findByBookingIdIn(bookingIds).stream()
                .collect(Collectors.toMap
                        (Payment::getId, PaymentMapper::toDto));
    }

    private String generateTransactionId() {
        return "TXN_"+System.currentTimeMillis()+" "+ UUID.randomUUID()
                .toString().substring(0,8).toUpperCase();
    }

}
