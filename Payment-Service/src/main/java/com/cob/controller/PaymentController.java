package com.cob.controller;

import com.cob.entity.PaymentEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/payment")
public class PaymentController {

    @GetMapping(path = "/getPayment/{orderId}")
    public PaymentEntity getPayment(@PathVariable String orderId) {
        PaymentEntity paymentEntity = new PaymentEntity("PAY123", "UPI", "PAYSUCCESS", orderId);
        return paymentEntity;
    }

}
