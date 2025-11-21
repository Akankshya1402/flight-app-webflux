DROP TABLE IF EXISTS flight;
DROP TABLE IF EXISTS airline;

CREATE TABLE airline (
    id IDENTITY PRIMARY KEY,
    airline_name VARCHAR(255) NOT NULL,
    active BOOLEAN NOT NULL
);

CREATE TABLE flight (
  id IDENTITY PRIMARY KEY,
  flight_number VARCHAR(100),
  from_location VARCHAR(255),
  to_location VARCHAR(255),
  departure_time TIMESTAMP,
  arrival_time TIMESTAMP,
  price DOUBLE,
  total_seats INT,
  available_seats INT,
  airline_id BIGINT NOT NULL
);

-- ticket table
DROP TABLE IF EXISTS ticket;

CREATE TABLE ticket (
  id IDENTITY PRIMARY KEY,
  pnr VARCHAR(100) NOT NULL,
  flight_id BIGINT NOT NULL,
  passenger_name VARCHAR(255) NOT NULL,
  passenger_email VARCHAR(255),
  gender VARCHAR(20),
  age INT,
  booking_date_time TIMESTAMP,
  seat_no VARCHAR(50),
  price DOUBLE,
  CONSTRAINT fk_ticket_flight FOREIGN KEY (flight_id) REFERENCES flight(id)
);
