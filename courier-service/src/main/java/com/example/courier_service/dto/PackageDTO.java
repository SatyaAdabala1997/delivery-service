package com.example.courier_service.dto;

import com.example.courier_service.util.Constants;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Represents details of a single package
 */
public record PackageDTO(
        @NotBlank(message = Constants.MSG_PACKAGE_ID_REQUIRED)
        String pkg_id,

        @NotNull(message = Constants.MSG_PACKAGE_WEIGHT_REQUIRED)
        @Min(value = 1, message =Constants.MSG_PACKAGE_WEIGHT_NEGATIVE)
        Double weight,

        @NotNull(message = Constants.MSG_PACKAGE_DISTANCE_REQUIRED)
        @Min(value = 1, message =Constants.MSG_PACKAGE_DISTANCE_NEGATIVE)
        Double distance,

        String offer_code
) {}
