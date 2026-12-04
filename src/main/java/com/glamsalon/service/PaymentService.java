package com.glamsalon.service;

import com.glamsalon.dto.PaymentDto;
import com.glamsalon.entity.Payment;
import com.glamsalon.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository repository;

    public PaymentDto makePayment(PaymentDto dto) {
        Payment p = new Payment();
        p.setBookingId(dto.getBookingId());
        p.setAmount(dto.getAmount());
        p.setPaymentMethod(dto.getPaymentMethod());
        p.setPaymentStatus("SUCCESS");
        p.setPaymentDate(LocalDateTime.now());
        Payment saved = repository.save(p);
        dto.setId(saved.getId());
        dto.setPaymentStatus("SUCCESS");
        dto.setPaymentDate(saved.getPaymentDate());
        return dto;
    }
}