package com.example.courier_service.service;

import com.example.courier_service.dto.DeliveryRequest;
import com.example.courier_service.dto.DeliveryTimeRequest;
import com.example.courier_service.dto.PackageDTO;
import com.example.courier_service.dto.PackageEstimate;
import com.example.courier_service.exception.PackagesMismatchException;
import com.example.courier_service.util.Constants;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class DeliveryService {

    private final ShipmentPicker shipmentPicker;
    private final PackageCostCalculator packageCostCalculator;

    public DeliveryService(ShipmentPicker shipmentPicker,PackageCostCalculator packageCostCalculator) {
        this.shipmentPicker = shipmentPicker;
        this.packageCostCalculator = packageCostCalculator;
    }

    /**
     * Calculates the delivery cost for each package in the request.
     *
     * <p>This method validates that the number of packages provided in the request
     * matches the declared package count. For each package, it calculates the
     * delivery cost using the base delivery cost, package weight, distance, and
     * any applicable discount.</p>
     *
     * <p>If the package count does not match, a {@link PackagesMismatchException}
     * is thrown.</p>
     *
     * @param request the delivery request containing base delivery cost,
     *                total number of packages, and package details
     * @return a list of {@link PackageEstimate} objects containing the calculated
     *         discount and total delivery cost for each package
     * @throws PackagesMismatchException if the number of packages does not match
     *                                   the expected package count
     */
    public List<PackageEstimate> calculateDeliveryCost(DeliveryRequest request) {
        List<PackageEstimate> estimates = new ArrayList<>();
        if (request.packages().size() != request.no_of_packages()) {
            throw new PackagesMismatchException(Constants.MSG_PACKAGE_MISMATCH);
        }
        double baseDeliveryCost = request.base_delivery_cost();
        for (PackageDTO pkg : request.packages()) {
            estimates.add(packageCostCalculator.calculatePackageCost(baseDeliveryCost,pkg));
        }
        return estimates;
    }

    /**
     * Calculates the estimated delivery time for each package based on shipment grouping
     * and vehicle availability.
     *
     * <p>This method groups packages into optimal shipments such that the total shipment
     * weight does not exceed the maximum carriable weight of a vehicle. Each shipment is
     * assigned to the earliest available vehicle, and the delivery time for each package
     * is calculated using the vehicle's speed and the package distance.</p>
     *
     * <p>Vehicle availability is updated after each shipment using a round-trip time
     * calculation (forward and return journey). The process continues until all packages
     * are assigned and delivered.</p>
     *
     * <p>For each package, the delivery cost is calculated first and then combined with
     * the estimated delivery time to produce the final {@link PackageEstimate}.</p>
     *
     * @param request the delivery time request containing package details, vehicle count,
     *                maximum vehicle speed, maximum carriable weight, and base delivery cost
     * @return a list of {@link PackageEstimate} objects containing delivery cost,
     *         discount, and estimated delivery time for each package
     */
    public List<PackageEstimate> calculateShipmentTime(DeliveryTimeRequest request) {
        List<PackageEstimate> estimates = new ArrayList<>();
        List<PackageDTO> remainingPackages = new ArrayList<>(request.packages());
        int vehicleCount = request.no_of_vehicles();
        double maxCarriableWeight = request.max_carriable_weight();
        double maxSpeed = request.max_speed();
        double baseDeliveryCost = request.base_delivery_cost();

        // Track vehicle availability (time when vehicle will be free)
        double[] vehicleAvailableAt = new double[vehicleCount];

        while (!remainingPackages.isEmpty()) {
            // Pick the best shipment for remaining packages
            List<PackageDTO> shipment = shipmentPicker.pickPackagesForShipment(remainingPackages, maxCarriableWeight);

            // Assign shipment to earliest available vehicle
            int vehicleIndex = 0;
            for (int i = 1; i < vehicleCount; i++) {
                if (vehicleAvailableAt[i] < vehicleAvailableAt[vehicleIndex]) {
                    vehicleIndex = i;
                }
            }

            // Find the farthest distance in this shipment (for round-trip)
            double maxDistance = shipment.stream()
                    .mapToDouble(PackageDTO::distance)
                    .max()
                    .orElse(0);

            // Calculate estimates for each package
            for (PackageDTO pkg : shipment) {
                PackageEstimate packageEstimate = packageCostCalculator.calculatePackageCost(baseDeliveryCost,pkg);
                double estimatedTime = vehicleAvailableAt[vehicleIndex] + (pkg.distance() / maxSpeed);
                estimates.add(new PackageEstimate( packageEstimate.pkg_id(),packageEstimate.discount(),packageEstimate.total_cost(),estimatedTime));
            }

            // Update vehicle availability after round-trip
            vehicleAvailableAt[vehicleIndex] += 2 * (maxDistance / maxSpeed);

            // Remove shipped packages from remaining list
            remainingPackages.removeAll(shipment);
        }

        estimates.sort(Comparator.comparing(PackageEstimate::pkg_id));
        return estimates;
    }

}
