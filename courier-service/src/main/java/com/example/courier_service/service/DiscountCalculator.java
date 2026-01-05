package com.example.courier_service.service;

import com.example.courier_service.dto.PackageDTO;
import com.example.courier_service.entity.OfferCriteria;

public interface DiscountCalculator {
    double calculateDiscount(PackageDTO pkg, double deliveryCost, OfferCriteria offer);
}
