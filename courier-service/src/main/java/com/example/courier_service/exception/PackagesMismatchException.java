package com.example.courier_service.exception;

/**
 * Thrown when the number of packages in the request does not match the 'no_of_packages' field
 */
public class PackagesMismatchException extends RuntimeException {

    public PackagesMismatchException(String message) {
        super(message);
    }

    public PackagesMismatchException(String message, Throwable cause) {
        super(message, cause);
    }
}

