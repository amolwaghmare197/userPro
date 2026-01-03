package com.example.demo;


import com.example.demo.Entity.userDet;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Services.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class test {

    @Mock
    private UserRepository userRepo;

    @InjectMocks
    private UserService userService;

    @Test
    public void testGetById_ReturnsUser() {
        // Arrange
        userDet expectedUser = new userDet(1L, "user01", "pass01", "user01@example.com", "true");
        when(userRepo.findById(1L)).thenReturn(Optional.of(expectedUser));

        // Act
        userDet actualUser = userService.getById(1L);

        // Assert
        assertNotNull(actualUser);
        assertEquals(expectedUser.getId(), actualUser.getId());
        //assertEquals(expectedUser.getUsername(), actualUser.getUsername());
    }

    @Test
    public void testGetById_ReturnsNoUser() {
        // Arrange
        //userDet expectedUser = new userDet(1L, "user01", "pass01", "user01@example.com", "true");
        when(userRepo.findById(99L)).thenReturn(Optional.empty());

        // Act
        userDet actualUser = userService.getById(99L);

        // Assert
        assertNull(actualUser);
        //assertEquals(expectedUser.getId(), actualUser.getId());
        //assertEquals(expectedUser.getUsername(), actualUser.getUsername());
    }

    @Test
    public void postTest(){

        userDet expectedUser = new userDet(1L, "user01", "pass01", "user01@example.com", "true");

        when(userRepo.save(expectedUser)).thenReturn(expectedUser);

        userDet actualUser = userService.save(expectedUser);

        assertEquals(actualUser.getEmail(),expectedUser.getEmail());
    }


}