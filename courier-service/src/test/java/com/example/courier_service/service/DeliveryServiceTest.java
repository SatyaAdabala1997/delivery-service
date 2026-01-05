package com.example.courier_service.service;

import com.example.courier_service.dto.*;
import com.example.courier_service.exception.PackagesMismatchException;
import com.example.courier_service.util.Constants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeliveryServiceTest {

    private ShipmentPicker shipmentPicker;
    private PackageCostCalculator packageCostCalculator;
    private DeliveryService deliveryService;

    @BeforeEach
    void setUp() {
        shipmentPicker = mock(ShipmentPicker.class);
        packageCostCalculator = mock(PackageCostCalculator.class);
        deliveryService = new DeliveryService(shipmentPicker, packageCostCalculator);
    }

    @Test
    void testCalculateDeliveryCost_Success() {
        PackageDTO pkg1 = new PackageDTO("PKG1", 50.0, 30.0, "OFR001");
        PackageDTO pkg2 = new PackageDTO("PKG2", 75.0, 125.0, null);

        DeliveryRequest request = new DeliveryRequest(100.0, 2, Arrays.asList(pkg1, pkg2));

        // Mock package cost calculator
        when(packageCostCalculator.calculatePackageCost(100.0, pkg1))
                .thenReturn(new PackageEstimate("PKG1", 10.0, 750.0));
        when(packageCostCalculator.calculatePackageCost(100.0, pkg2))
                .thenReturn(new PackageEstimate("PKG2", 0.0, 1475.0));

        List<PackageEstimate> estimates = deliveryService.calculateDeliveryCost(request);

        assertEquals(2, estimates.size());
        assertEquals("PKG1", estimates.get(0).pkg_id());
        assertEquals(10.0, estimates.get(0).discount());
        assertEquals(750.0, estimates.get(0).total_cost());

        assertEquals("PKG2", estimates.get(1).pkg_id());
        assertEquals(0.0, estimates.get(1).discount());
        assertEquals(1475.0, estimates.get(1).total_cost());
    }

    @Test
    void testCalculateDeliveryCost_PackageMismatch() {
        PackageDTO pkg1 = new PackageDTO("PKG1", 50.0, 30.0, "OFR001");
        DeliveryRequest request = new DeliveryRequest(100.0, 2, List.of(pkg1));

        PackagesMismatchException exception = assertThrows(PackagesMismatchException.class,
                () -> deliveryService.calculateDeliveryCost(request));

        assertEquals(Constants.MSG_PACKAGE_MISMATCH, exception.getMessage());
    }

    @Test
    void testCalculateShipmentTime_Success() {
        PackageDTO pkg1 = new PackageDTO("PKG1", 50.0, 30.0, "OFR001");
        PackageDTO pkg2 = new PackageDTO("PKG2", 75.0, 125.0, null);

        DeliveryTimeRequest request = new DeliveryTimeRequest(
                100.0,
                2,
                Arrays.asList(pkg1, pkg2),
                2,
                70.0,
                200.0
        );

        // Mock shipment picker to return packages in one shipment
        when(shipmentPicker.pickPackagesForShipment(anyList(), eq(200.0)))
                .thenReturn(Arrays.asList(pkg1, pkg2))
                .thenReturn(List.of()); // next call returns empty

        // Mock package cost calculator
        when(packageCostCalculator.calculatePackageCost(100.0, pkg1))
                .thenReturn(new PackageEstimate("PKG1", 10.0, 750.0));
        when(packageCostCalculator.calculatePackageCost(100.0, pkg2))
                .thenReturn(new PackageEstimate("PKG2", 0.0, 1475.0));

        List<PackageEstimate> estimates = deliveryService.calculateShipmentTime(request);

        assertEquals(2, estimates.size());
        assertEquals("PKG1", estimates.get(0).pkg_id());
        assertEquals(10.0, estimates.get(0).discount());
        assertEquals(750.0, estimates.get(0).total_cost());
        assertTrue(estimates.get(0).estimated_delivery_time_in_hours() > 0);

        assertEquals("PKG2", estimates.get(1).pkg_id());
        assertEquals(0.0, estimates.get(1).discount());
        assertEquals(1475.0, estimates.get(1).total_cost());
        assertTrue(estimates.get(1).estimated_delivery_time_in_hours() > 0);

        // Verify mocks were called
        verify(shipmentPicker, atLeastOnce()).pickPackagesForShipment(anyList(), eq(200.0));
        verify(packageCostCalculator, times(1)).calculatePackageCost(100.0, pkg1);
        verify(packageCostCalculator, times(1)).calculatePackageCost(100.0, pkg2);
    }
}
