package com.cob.controller;

import com.cob.entity.OrderEntity;
import com.cob.entity.PaymentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping(path = "/order")
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping(path = "/getPaymentDetails/{orderId}")
    public ResponseEntity<PaymentEntity> getOrders(@PathVariable String orderId){

        PaymentEntity paymentEntity = restTemplate.getForObject("http://PAYMENT-SERVICE:8081/payment/getPayment/" + orderId, PaymentEntity.class);

        return ResponseEntity.ok(paymentEntity);
    }

}
