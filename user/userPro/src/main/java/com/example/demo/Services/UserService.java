package com.example.demo.Services;

import com.example.demo.Entity.userDet;
import com.example.demo.Model.Hotel;
import com.example.demo.Model.RegisterRequest;
import com.example.demo.Repository.UserRepository;
import com.example.demo.ExtService.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    @Autowired
    private HotelService hotelServiceClient;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public List<userDet> getAll() {
        return repository.findAll();
    }

    public userDet getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Optional<userDet> getByEmail(String id) {
        return repository.findByEmail(id);
    }

    public userDet save(userDet user) {
        return repository.save(user);
    }

    public List<Hotel> getAllHotelByFeign(){
        return hotelServiceClient.getAllHotels();
    }

    public void registerUser(RegisterRequest rg){

        if (repository.existsByEmail(rg.getEmail())) {
            throw new RuntimeException("Email already in use");
        }

        userDet user = new userDet();
        user.setName(rg.getName());
        user.setEmail(rg.getEmail());
        user.setContactNumber(rg.getPhone());
        user.setPassword(passwordEncoder.encode(rg.getPassword()));

        repository.save(user);

    }
}
