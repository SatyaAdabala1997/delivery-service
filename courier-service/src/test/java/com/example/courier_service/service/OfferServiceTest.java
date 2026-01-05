package com.example.courier_service.service;

import com.example.courier_service.dto.OfferRequest;
import com.example.courier_service.entity.OfferCriteria;
import com.example.courier_service.repository.OfferCriteriaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OfferServiceTest {

    private OfferCriteriaRepository offerCriteriaRepository;
    private OfferService offerService;

    @BeforeEach
    void setUp() {
        offerCriteriaRepository = mock(OfferCriteriaRepository.class);
        offerService = new OfferService(offerCriteriaRepository);
    }

    @Test
    void testAddOffer_Success() {
        OfferRequest request = new OfferRequest("OFR005", 10.0, 0.0, 200.0, 50.0, 200.0);

        when(offerCriteriaRepository.existsById("OFR005")).thenReturn(false);
        when(offerCriteriaRepository.save(any(OfferCriteria.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OfferCriteria result = offerService.addOffer(request);

        assertEquals("OFR005", result.getOfferCode());
        assertEquals(10.0, result.getDiscountPercentage());
        assertEquals(0, result.getMinDistance());
        assertEquals(200, result.getMaxDistance());
        assertEquals(50, result.getMinWeight());
        assertEquals(200, result.getMaxWeight());

        verify(offerCriteriaRepository).existsById("OFR005");
        verify(offerCriteriaRepository).save(any(OfferCriteria.class));
    }

    @Test
    void testAddOffer_OfferCodeExists() {
        OfferRequest request = new OfferRequest("OFR001", 10.0, 0.0, 200.0, 50.0, 200.0);

        when(offerCriteriaRepository.existsById("OFR001")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> offerService.addOffer(request));

        assertEquals("Offer code already exists: OFR001", exception.getMessage());
        verify(offerCriteriaRepository).existsById("OFR001");
        verify(offerCriteriaRepository, never()).save(any());
    }

    @Test
    void testAddOffer_InvalidDistanceRange() {
        OfferRequest request = new OfferRequest("OFR006", 10.0, 300.0, 200.0, 50.0, 200.0);

        when(offerCriteriaRepository.existsById("OFR006")).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> offerService.addOffer(request));

        assertEquals("Min distance cannot be greater than max distance", exception.getMessage());
        verify(offerCriteriaRepository).existsById("OFR006");
        verify(offerCriteriaRepository, never()).save(any());
    }

    @Test
    void testAddOffer_InvalidWeightRange() {
        OfferRequest request = new OfferRequest("OFR007", 10.0, 0.0, 200.0, 300.0, 200.0);

        when(offerCriteriaRepository.existsById("OFR007")).thenReturn(false);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> offerService.addOffer(request));

        assertEquals("Min weight cannot be greater than max weight", exception.getMessage());
        verify(offerCriteriaRepository).existsById("OFR007");
        verify(offerCriteriaRepository, never()).save(any());
    }

    @Test
    void testUpdateOffer_Success() {
        OfferRequest request = new OfferRequest("OFR001", 15.0, 0.0, 250.0, 70.0, 220.0);

        OfferCriteria existingOffer = new OfferCriteria();
        existingOffer.setOfferCode("OFR001");
        existingOffer.setDiscountPercentage(10.0);
        existingOffer.setMinDistance(0);
        existingOffer.setMaxDistance(200);
        existingOffer.setMinWeight(50);
        existingOffer.setMaxWeight(200);

        when(offerCriteriaRepository.findById("OFR001")).thenReturn(Optional.of(existingOffer));
        when(offerCriteriaRepository.save(any(OfferCriteria.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OfferCriteria result = offerService.updateOffer(request);

        assertEquals("OFR001", result.getOfferCode());
        assertEquals(15.0, result.getDiscountPercentage());
        assertEquals(0, result.getMinDistance());
        assertEquals(250, result.getMaxDistance());
        assertEquals(70, result.getMinWeight());
        assertEquals(220, result.getMaxWeight());

        verify(offerCriteriaRepository).findById("OFR001");
        verify(offerCriteriaRepository).save(existingOffer);
    }

    @Test
    void testUpdateOffer_NotFound() {
        OfferRequest request = new OfferRequest("OFR999", 10.0, 0.0, 200.0, 50.0, 200.0);

        when(offerCriteriaRepository.findById("OFR999")).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> offerService.updateOffer(request));

        assertEquals("Offer code not found: OFR999", exception.getMessage());
        verify(offerCriteriaRepository).findById("OFR999");
        verify(offerCriteriaRepository, never()).save(any());
    }
}
