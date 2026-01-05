package com.example.courier_service.util;

public interface Constants {

    // Validation messages
    String MSG_BASE_DELIVERY_COST_REQUIRED = "Base delivery cost is required";
    String MSG_BASE_COST_NEGATIVE = "Base delivery cost cannot be negative";
    String MSG_PACKAGES_REQUIRED = "Packages list cannot be empty";
    String MSG_PACKAGE_WEIGHT_NEGATIVE = "Invalid package weight";
    String MSG_PACKAGE_DISTANCE_NEGATIVE = "Invalid distance";
    String MSG_PACKAGE_ID_REQUIRED = "Package ID is required";
    String MSG_PACKAGES_NO_REQUIRED= "Number of packages is required";
    String MSG_PACKAGE_MIN_COUNT= "There must be at least 1 package";
    String MSG_PACKAGES_LIST_REQUIRED="Packages list cannot be null";
    String MSG_PACKAGE_WEIGHT_REQUIRED="Package weight is required";
    String MSG_PACKAGE_DISTANCE_REQUIRED= "Package distance is required";
    String MSG_NO_OF_PACKAGES_REQUIRED = "Number of packages is required";
    String MSG_NO_OF_PACKAGES_MIN = "Number of packages must be at least 1";
    String MSG_PACKAGE_LIST_EMPTY = "Package list must contain at least one package";
    String MSG_NO_OF_VEHICLES_REQUIRED = "Number of vehicles is required";
    String MSG_NO_OF_VEHICLES_MIN = "Number of vehicles must be at least 1";
    String MSG_MAX_SPEED_REQUIRED = "Maximum speed is required";
    String MSG_MAX_SPEED_MIN = "Maximum speed must be at least 1";
    String MSG_MAX_CARRIABLE_WEIGHT_REQUIRED = "Maximum carriable weight is required";
    String MSG_MAX_CARRIABLE_WEIGHT_MIN = "Maximum carriable weight must be at least 1";

    // Error codes
    String ERROR_PACKAGES_MISMATCH = "packages_mismatch";
    String ERROR_INTERNAL = "internal_error";

    // Exception messages
    String MSG_PACKAGE_MISMATCH = "Please provide all packages information";


}
