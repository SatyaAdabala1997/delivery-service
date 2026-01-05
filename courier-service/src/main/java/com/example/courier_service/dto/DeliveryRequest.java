package com.example.courier_service.dto;

import com.example.courier_service.util.Constants;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * Request DTO for cost estimation
 */
public record DeliveryRequest(
        @NotNull(message = Constants.MSG_BASE_DELIVERY_COST_REQUIRED)
        @Min(value = 0, message = Constants.MSG_BASE_COST_NEGATIVE)
        Double base_delivery_cost,

        @NotNull(message = Constants.MSG_PACKAGES_NO_REQUIRED)
        @Min(value = 1, message =Constants.MSG_PACKAGE_MIN_COUNT)
        Integer no_of_packages,

        @NotNull(message = Constants.MSG_PACKAGES_LIST_REQUIRED)
        @Size(min = 1, message = Constants.MSG_PACKAGES_REQUIRED)
        @Valid
        List<PackageDTO> packages
) {}

