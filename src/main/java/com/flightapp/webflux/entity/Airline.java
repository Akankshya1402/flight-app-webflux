package com.flightapp.webflux.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("airline")
public class Airline {

    @Id
    private Long id;
    private String airlineName;
    private boolean active;

    public Airline() {}

    public Airline(Long id, String airlineName, boolean active) {
        this.id = id;
        this.airlineName = airlineName;
        this.active = active;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}

