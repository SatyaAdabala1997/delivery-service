package com.example.courier_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

public record PackageEstimate(
        String pkg_id,
        double discount,
        double total_cost,
        @JsonInclude(JsonInclude.Include.NON_DEFAULT)
        double estimated_delivery_time_in_hours
) {
    public PackageEstimate(String pkg_id, double discount, double total_cost) {
        this(pkg_id, discount, total_cost, 0.0);
    }
}

