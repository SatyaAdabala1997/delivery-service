package com.example.courier_service.service;

import com.example.courier_service.dto.PackageDTO;
import com.example.courier_service.entity.OfferCriteria;
import org.springframework.stereotype.Service;

@Service
public class DiscountService implements DiscountCalculator{

    @Override
    public double calculateDiscount(PackageDTO pkg, double deliveryCost, OfferCriteria offer) {
        // Check if offer applies
        boolean isDistanceValid = pkg.distance() >= offer.getMinDistance() && pkg.distance() <= offer.getMaxDistance();
        boolean isWeightValid = pkg.weight() >= offer.getMinWeight() && pkg.weight() <= offer.getMaxWeight();

        if (isDistanceValid && isWeightValid) {
            return deliveryCost * (offer.getDiscountPercentage() / 100.0);
        }

        return 0;
    }

}
