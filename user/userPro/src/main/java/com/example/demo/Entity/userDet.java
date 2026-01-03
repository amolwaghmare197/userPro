package com.example.demo.Entity;

import com.example.demo.Model.Hotel;
import com.example.demo.Model.Rating;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class userDet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String contactNumber;
    private String password;

    public userDet(Long id, String password, String contactNumber, String email, String name) {
        this.id = id;
        this.password = password;
        this.contactNumber = contactNumber;
        this.email = email;
        this.name = name;
    }

    // References to Rating and Hotel indirectly
    @Transient
    private List<Hotel> hotels = new ArrayList<>();  // fetched from Rating service


    public userDet(Long id, String name, String email, String contactNumber, String password, List<Hotel> hotels) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        this.password = password;
        this.hotels = hotels;
    }

    public userDet() {
    }

    @Override
    public String toString() {
        return "userDet{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                ", password='" + password + '\'' +
                ", hotels=" + hotels +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Hotel> getHotels() {
        return hotels;
    }

    public void setHotels(List<Hotel> hotels) {
        this.hotels = hotels;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
