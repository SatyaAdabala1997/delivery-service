package com.example.courier_service.dto;

import com.example.courier_service.util.Constants;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record DeliveryTimeRequest(

        @NotNull(message = Constants.MSG_BASE_DELIVERY_COST_REQUIRED)
        @Min(value = 0, message = Constants.MSG_BASE_COST_NEGATIVE)
        Double base_delivery_cost,

        @NotNull(message = Constants.MSG_NO_OF_PACKAGES_REQUIRED)
        @Min(value = 1, message = Constants.MSG_NO_OF_PACKAGES_MIN)
        Integer no_of_packages,

        @NotNull(message = Constants.MSG_PACKAGES_REQUIRED)
        @Size(min = 1, message = Constants.MSG_PACKAGE_LIST_EMPTY)
        @Valid
        List<PackageDTO> packages,

        @NotNull(message = Constants.MSG_NO_OF_VEHICLES_REQUIRED)
        @Min(value = 1, message = Constants.MSG_NO_OF_VEHICLES_MIN)
        Integer no_of_vehicles,

        @NotNull(message = Constants.MSG_MAX_SPEED_REQUIRED)
        @Min(value = 1, message = Constants.MSG_MAX_SPEED_MIN)
        Double max_speed,

        @NotNull(message = Constants.MSG_MAX_CARRIABLE_WEIGHT_REQUIRED)
        @Min(value = 1, message = Constants.MSG_MAX_CARRIABLE_WEIGHT_MIN)
        Double max_carriable_weight

) {}
