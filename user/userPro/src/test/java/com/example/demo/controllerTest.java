package com.example.demo;

import com.example.demo.Controller.UserController;
import com.example.demo.Entity.userDet;
import com.example.demo.Services.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(UserController.class)
public class controllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void testGetUserById_ReturnsUser() throws Exception {
        userDet user = new userDet(1L, "user01", "pass01", "user01@example.com", "true");
        when(userService.getById(1L)).thenReturn(user);

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("user01"))
                .andExpect(jsonPath("$.email").value("user01@example.com"));
    }
    @Test
    void testCreateUser_ReturnsCreatedUser() throws Exception {
        userDet user = new userDet(1L, "user01", "pass01", "user01@example.com", "true");
        when(userService.save(user)).thenReturn(user);

        String userJson = """
            {
              "id": 1,
              "username": "user01",
              "password": "pass01",
              "email": "user01@example.com",
              "name": "true"
            }
            """;

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("user01@example.com"));
    }
}

