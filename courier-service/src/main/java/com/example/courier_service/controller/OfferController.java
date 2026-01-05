package com.example.courier_service.controller;

import com.example.courier_service.dto.OfferRequest;
import com.example.courier_service.entity.OfferCriteria;
import com.example.courier_service.service.OfferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/offer")
public class OfferController {

    private final OfferService offerService;

    public OfferController(OfferService offerService) {
        this.offerService = offerService;
    }

    @PostMapping("/add")
    public ResponseEntity<OfferCriteria> addOffer(
            @Valid @RequestBody OfferRequest request) {
        OfferCriteria savedOffer = offerService.addOffer(request);
        return ResponseEntity.ok(savedOffer);
    }

    @PutMapping("/update")
    public ResponseEntity<OfferCriteria> updateOffer(
            @Valid @RequestBody OfferRequest request) {
        OfferCriteria savedOffer = offerService.updateOffer(request);
        return ResponseEntity.ok(savedOffer);
    }
}
