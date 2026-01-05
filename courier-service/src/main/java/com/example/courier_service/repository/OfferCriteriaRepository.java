package com.example.courier_service.repository;

import com.example.courier_service.entity.OfferCriteria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OfferCriteriaRepository extends JpaRepository<OfferCriteria, String> {
    Optional<OfferCriteria> findByOfferCode(String offerCode);
}
