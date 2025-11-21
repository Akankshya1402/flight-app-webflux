package com.flightapp.webflux.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("flight")
public class Flight {

    @Id
    private Long id;

    @Column("flight_number")
    private String flightNumber;

    @Column("from_location")
    private String fromLocation;

    @Column("to_location")
    private String toLocation;

    @Column("departure_time")
    private LocalDateTime departureTime;

    @Column("arrival_time")
    private LocalDateTime arrivalTime;

    private double price;

    @Column("total_seats")
    private int totalSeats;

    @Column("available_seats")
    private int availableSeats;

    @Column("airline_id")
    private Long airlineId;

    public Flight() {}

    public Flight(Long id, String flightNumber, String fromLocation, String toLocation,
                  LocalDateTime departureTime, LocalDateTime arrivalTime,
                  double price, int totalSeats, int availableSeats, Long airlineId) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.airlineId = airlineId;
    }

    // Getters + Setters 🟩🟩🟩

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getFromLocation() { return fromLocation; }
    public void setFromLocation(String fromLocation) { this.fromLocation = fromLocation; }

    public String getToLocation() { return toLocation; }
    public void setToLocation(String toLocation) { this.toLocation = toLocation; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public Long getAirlineId() { return airlineId; }
    public void setAirlineId(Long airlineId) { this.airlineId = airlineId; }
}
