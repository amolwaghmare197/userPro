package com.example.demo.Repository;

import com.example.demo.Entity.userDet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<userDet, Long> {
}


