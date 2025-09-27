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

    // References to Rating and Hotel indirectly
    @Transient
    private List<Hotel> hotels = new ArrayList<>();  // fetched from Rating service


    public userDet(Long id, String email, String name) {
        this.id = id;
        this.email = email;
        this.name = name;
    }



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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "userDet{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public userDet() {
    }
}
