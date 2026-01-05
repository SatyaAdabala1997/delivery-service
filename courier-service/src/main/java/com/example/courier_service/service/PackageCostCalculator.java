package com.example.courier_service.service;

import com.example.courier_service.dto.PackageDTO;
import com.example.courier_service.dto.PackageEstimate;

public interface PackageCostCalculator {
    public PackageEstimate calculatePackageCost(double baseDeliveryCost, PackageDTO pkg);
}
