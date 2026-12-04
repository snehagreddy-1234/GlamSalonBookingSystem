package com.glamsalon.controller;

import com.glamsalon.dto.PaymentDto;
import com.glamsalon.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public PaymentDto makePayment(@RequestBody PaymentDto dto) {
        return paymentService.makePayment(dto);
    }
}