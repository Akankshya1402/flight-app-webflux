package com.flightapp.webflux.dto;

import java.time.LocalDate;

public class FlightSearchRequest {

    private String fromLocation;
    private String toLocation;
    private LocalDate date;

    public FlightSearchRequest() {}

    public FlightSearchRequest(String fromLocation, String toLocation, LocalDate date) {
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.date = date;
    }

    public String getFromLocation() { return fromLocation; }
    public void setFromLocation(String fromLocation) { this.fromLocation = fromLocation; }

    public String getToLocation() { return toLocation; }
    public void setToLocation(String toLocation) { this.toLocation = toLocation; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
