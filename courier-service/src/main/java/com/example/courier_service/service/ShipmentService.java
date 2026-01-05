package com.example.courier_service.service;

import com.example.courier_service.dto.PackageDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShipmentService implements ShipmentPicker{

    @Override
    public List<PackageDTO> pickPackagesForShipment(List<PackageDTO> packages, double maxCarriableWeight) {
        List<PackageDTO> bestShipment = new ArrayList<>();
        double bestWeight = 0;
        double bestMaxDistance = Double.MAX_VALUE; // tie-breaker

        int n = packages.size();

        for (int mask = 1; mask < (1 << n); mask++) {
            List<PackageDTO> currentShipment = new ArrayList<>();
            double currentWeight = 0;
            double currentMaxDistance = 0;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    PackageDTO pkg = packages.get(i);
                    currentShipment.add(pkg);
                    currentWeight += pkg.weight();
                    currentMaxDistance = Math.max(currentMaxDistance, pkg.distance());
                }
            }
            if (currentWeight <= maxCarriableWeight) {
                if (currentWeight > bestWeight) {
                    bestWeight = currentWeight;
                    bestShipment = currentShipment;
                    bestMaxDistance = currentMaxDistance;
                } else if (currentWeight == bestWeight && currentMaxDistance < bestMaxDistance) {
                    bestShipment = currentShipment;
                    bestMaxDistance = currentMaxDistance;
                }
            }
        }
        return bestShipment;
    }

}
