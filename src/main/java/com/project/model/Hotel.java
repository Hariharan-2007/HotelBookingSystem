package com.project.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hotels")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

 
    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private int totalRooms;

    @Column(nullable = false)
    private double rating;

    public Hotel() {
    }

    public Hotel(Long id, String name, String location, int totalRooms, double rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.totalRooms = totalRooms;
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}