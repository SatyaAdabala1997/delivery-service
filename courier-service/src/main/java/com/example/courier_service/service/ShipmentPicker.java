package com.example.courier_service.service;

import com.example.courier_service.dto.PackageDTO;

import java.util.List;

public interface ShipmentPicker {
    public List<PackageDTO> pickPackagesForShipment(List<PackageDTO> packages, double maxCarriableWeight);
}
