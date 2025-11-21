package com.flightapp.webflux.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("ticket")
public class Ticket {

    @Id
    private Long id;

    private String pnr;
    private Long flightId;
    private String passengerName;
    private String passengerEmail;
    private String gender;
    private int age;
    private LocalDateTime bookingDateTime;
    private String seatNo;
    private double price;

    public Ticket() {}

    public Ticket(Long id, String pnr, Long flightId, String passengerName, String passengerEmail,
                  String gender, int age, LocalDateTime bookingDateTime, String seatNo, double price) {
        this.id = id;
        this.pnr = pnr;
        this.flightId = flightId;
        this.passengerName = passengerName;
        this.passengerEmail = passengerEmail;
        this.gender = gender;
        this.age = age;
        this.bookingDateTime = bookingDateTime;
        this.seatNo = seatNo;
        this.price = price;
    }

    // getters & setters (generate or use Lombok)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPnr() { return pnr; }
    public void setPnr(String pnr) { this.pnr = pnr; }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getPassengerEmail() { return passengerEmail; }
    public void setPassengerEmail(String passengerEmail) { this.passengerEmail = passengerEmail; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public LocalDateTime getBookingDateTime() { return bookingDateTime; }
    public void setBookingDateTime(LocalDateTime bookingDateTime) { this.bookingDateTime = bookingDateTime; }

    public String getSeatNo() { return seatNo; }
    public void setSeatNo(String seatNo) { this.seatNo = seatNo; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}


