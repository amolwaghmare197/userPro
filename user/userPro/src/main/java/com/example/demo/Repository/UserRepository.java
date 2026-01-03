package com.example.demo.Repository;

import com.example.demo.Entity.userDet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<userDet, Long> {

    boolean existsByEmail(String email);

    Optional<userDet> findByEmail(String email);
}


