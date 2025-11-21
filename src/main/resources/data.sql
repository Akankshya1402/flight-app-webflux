INSERT INTO airline (airline_name, active)
VALUES
('Indigo', TRUE),
('Air India', TRUE);

INSERT INTO flight (
    flight_number, from_location, to_location, departure_time,
    arrival_time, price, total_seats, available_seats, airline_id
) VALUES
('AI-201', 'DEL', 'BOM', '2025-11-30T10:00:00', '2025-11-30T12:00:00', 4500, 180, 160, 1),
('6E-333', 'BLR', 'DEL', '2025-11-30T13:00:00', '2025-11-30T15:30:00', 5000, 200, 180, 2);
-- sample tickets
INSERT INTO ticket (pnr, flight_id, passenger_name, passenger_email, gender, age, booking_date_time, seat_no, price)
VALUES 
('PNR-AAAA1111', 1, 'Alice Smith', 'alice@example.com', 'F', 28, '2025-11-20T10:00:00', '12A', 4500),
('PNR-BBBB2222', 2, 'Bob Jones', 'bob@example.com', 'M', 32, '2025-11-20T11:00:00', '18B', 5000);
