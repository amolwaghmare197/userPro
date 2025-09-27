package com.example.demo.Services;

import com.example.demo.Entity.userDet;
import com.example.demo.Model.Hotel;
import com.example.demo.Repository.UserRepository;
import com.example.demo.ExtService.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    @Autowired
    private HotelService hotelServiceClient;

    public List<userDet> getAll() {
        return repository.findAll();
    }

    public userDet getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public userDet save(userDet user) {
        return repository.save(user);
    }

    public List<Hotel> getAllHotelByFeign(){
        return hotelServiceClient.getAllHotels();
    }
}
