CREATE DATABASE courier_service;

USE courier_service;

CREATE TABLE offer_criteria (
    offer_code VARCHAR(20) PRIMARY KEY,
    discount_percentage DOUBLE NOT NULL,
    min_distance DOUBLE,
    max_distance DOUBLE,
    min_weight DOUBLE,
    max_weight DOUBLE
);


INSERT INTO offer_criteria (offer_code, discount_percentage, min_distance, max_distance, min_weight, max_weight)
VALUES
('OFR001', 10, 0, 200, 70, 200),
('OFR002', 7, 50, 150, 100, 250),
('OFR003', 5, 50, 250, 10, 150);
