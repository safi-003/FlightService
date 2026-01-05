package com.example.FlightService.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "Payment-Service")
public interface PaymentService {

    @PostMapping("payments/create-order")
    public ResponseEntity<String> createOrder(@RequestParam long amount);

}
