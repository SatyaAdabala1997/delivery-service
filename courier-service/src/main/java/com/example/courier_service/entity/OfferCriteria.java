package com.example.courier_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "offer_criteria")
public class OfferCriteria {

    @Id
    private String offerCode;
    private double discountPercentage;
    private int minDistance;
    private int maxDistance;
    private int minWeight;
    private int maxWeight;

    // Default no-arg constructor (required by JPA)
    public OfferCriteria() {}

    // All-args constructor
    public OfferCriteria(String offerCode, double discountPercentage, int minDistance,
                         int maxDistance, int minWeight, int maxWeight) {
        this.offerCode = offerCode;
        this.discountPercentage = discountPercentage;
        this.minDistance = minDistance;
        this.maxDistance = maxDistance;
        this.minWeight = minWeight;
        this.maxWeight = maxWeight;
    }

    // Getters and setters
    public String getOfferCode() { return offerCode; }
    public void setOfferCode(String offerCode) { this.offerCode = offerCode; }

    public double getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(double discountPercentage) { this.discountPercentage = discountPercentage; }

    public int getMinDistance() { return minDistance; }
    public void setMinDistance(int minDistance) { this.minDistance = minDistance; }

    public int getMaxDistance() { return maxDistance; }
    public void setMaxDistance(int maxDistance) { this.maxDistance = maxDistance; }

    public int getMinWeight() { return minWeight; }
    public void setMinWeight(int minWeight) { this.minWeight = minWeight; }

    public int getMaxWeight() { return maxWeight; }
    public void setMaxWeight(int maxWeight) { this.maxWeight = maxWeight; }
}
