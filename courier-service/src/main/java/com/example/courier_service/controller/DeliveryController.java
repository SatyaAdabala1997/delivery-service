package com.example.courier_service.controller;

import com.example.courier_service.dto.DeliveryRequest;
import com.example.courier_service.dto.DeliveryTimeRequest;
import com.example.courier_service.dto.PackageEstimate;
import com.example.courier_service.service.DeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;


import java.util.List;

@RestController("/api")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping("/delivery/estimate-cost")
    public ResponseEntity<List<PackageEstimate>> estimateDeliveryCost(
            @Valid @RequestBody DeliveryRequest request) {
        return ResponseEntity.ok(deliveryService.calculateDeliveryCost(request));
    }

    @PostMapping("/delivery/estimate-time")
    public ResponseEntity<List<PackageEstimate>> estimateDeliveryTime(
            @Valid @RequestBody DeliveryTimeRequest request) {
        return ResponseEntity.ok(deliveryService.calculateShipmentTime(request));
    }
}
