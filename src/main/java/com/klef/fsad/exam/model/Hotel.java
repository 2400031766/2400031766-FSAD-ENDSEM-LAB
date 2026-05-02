package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "hotel")
public class Hotel {

    @Id
    @Column(name = "hotel_id", nullable = false)
    private Integer hotelId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "established_date")
    private LocalDate date;

    @Column(name = "status")
    private String status;
    
    @Column(name = "location")
    private String location;

    // Default constructor
    public Hotel() {
    }

    // Parameterized constructor
    public Hotel(Integer hotelId, String name, LocalDate date, String status, String location) {
        this.hotelId = hotelId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
    }

    // Getters and Setters
    public Integer getHotelId() {
        return hotelId;
    }

    public void setHotelId(Integer hotelId) {
        this.hotelId = hotelId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
