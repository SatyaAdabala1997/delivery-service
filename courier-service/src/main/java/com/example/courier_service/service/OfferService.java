package com.example.courier_service.service;

import com.example.courier_service.dto.OfferRequest;
import com.example.courier_service.entity.OfferCriteria;
import com.example.courier_service.repository.OfferCriteriaRepository;
import org.springframework.stereotype.Service;

@Service
public class OfferService {

    private final OfferCriteriaRepository offerCriteriaRepository;

    public OfferService(OfferCriteriaRepository offerCriteriaRepository) {
        this.offerCriteriaRepository = offerCriteriaRepository;
    }

    public OfferCriteria addOffer(OfferRequest request) {
        // Check if offer code already exists
        if (offerCriteriaRepository.existsById(request.offer_code())) {
            throw new IllegalArgumentException("Offer code already exists: " + request.offer_code());
        }
        validateRanges(request);

        OfferCriteria offer = mapToNewEntity(request);
        return offerCriteriaRepository.save(offer);
    }

    public OfferCriteria updateOffer(OfferRequest request) {

        OfferCriteria existingOffer = offerCriteriaRepository.findById(request.offer_code())
                .orElseThrow(() ->
                        new IllegalArgumentException("Offer code not found: " + request.offer_code()));

        validateRanges(request);

        updateExistingEntity(existingOffer, request);
        return offerCriteriaRepository.save(existingOffer);
    }

    private void validateRanges(OfferRequest request) {

        if (request.min_distance() > request.max_distance()) {
            throw new IllegalArgumentException("Min distance cannot be greater than max distance");
        }

        if (request.min_weight() > request.max_weight()) {
            throw new IllegalArgumentException("Min weight cannot be greater than max weight");
        }
    }

    private OfferCriteria mapToNewEntity(OfferRequest request) {

        OfferCriteria offer = new OfferCriteria();
        offer.setOfferCode(request.offer_code());
        applyRequestToEntity(offer, request);
        return offer;
    }

    private void updateExistingEntity(OfferCriteria offer, OfferRequest request) {
        applyRequestToEntity(offer, request);
    }

    private void applyRequestToEntity(OfferCriteria offer, OfferRequest request) {

        offer.setDiscountPercentage(request.discount_percentage());
        offer.setMinDistance(request.min_distance().intValue());
        offer.setMaxDistance(request.max_distance().intValue());
        offer.setMinWeight(request.min_weight().intValue());
        offer.setMaxWeight(request.max_weight().intValue());
    }


}

