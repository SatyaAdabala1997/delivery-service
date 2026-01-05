package com.example.courier_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record OfferRequest(

        @NotBlank(message = "Offer code must not be blank")
        String offer_code,

        @NotNull(message = "Discount percentage is required")
        @PositiveOrZero(message = "Discount percentage must be 0 or greater")
        double discount_percentage,

        @NotNull(message = "Minimum distance is required")
        @PositiveOrZero(message = "Minimum distance must be 0 or greater")
        Double min_distance,

        @NotNull(message = "Maximum distance is required")
        @PositiveOrZero(message = "Maximum distance must be 0 or greater")
        Double max_distance,

        @NotNull(message = "Minimum weight is required")
        @PositiveOrZero(message = "Minimum weight must be 0 or greater")
        Double min_weight,

        @NotNull(message = "Maximum weight is required")
        @PositiveOrZero(message = "Maximum weight must be 0 or greater")
        Double max_weight
) {
}
