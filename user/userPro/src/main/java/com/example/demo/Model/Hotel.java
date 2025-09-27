package com.example.demo.Model;

import java.util.List;

public class Hotel {

    private Long id;
    private String name;
    private String location;

    public List<Rating> getAllRating() {
        return allRating;
    }

    public void setAllRating(List<Rating> allRating) {
        this.allRating = allRating;
    }

    private List<Rating> allRating;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Hotel(Long id, String name, String location , List<Rating> allRatings) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.allRating = allRatings;
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", allRatings='" + allRating + '\'' +
                '}';
    }
}
