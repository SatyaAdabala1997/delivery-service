package com.example.courier_service.service;

import com.example.courier_service.dto.PackageDTO;
import com.example.courier_service.dto.PackageEstimate;
import com.example.courier_service.entity.OfferCriteria;
import com.example.courier_service.repository.OfferCriteriaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CostService implements PackageCostCalculator{

    private final OfferCriteriaRepository offerCriteriaRepository;
    private final DiscountCalculator discountCalculator;;

    public CostService(OfferCriteriaRepository offerCriteriaRepository,
                           DiscountCalculator discountCalculator) {
        this.offerCriteriaRepository = offerCriteriaRepository;
        this.discountCalculator = discountCalculator;
    }

    @Override
    public PackageEstimate calculatePackageCost(double baseDeliveryCost,PackageDTO pkg){
        double deliveryCost = baseDeliveryCost + (pkg.weight() * 10) + (pkg.distance() * 5);
        Optional<OfferCriteria> offerOpt = offerCriteriaRepository.findByOfferCode(pkg.offer_code());
        double discount = 0;
        if (offerOpt.isPresent()) {
            discount = discountCalculator.calculateDiscount(pkg, deliveryCost, offerOpt.get());
        }
        return new PackageEstimate(pkg.pkg_id(), discount, deliveryCost - discount);
    }

}
