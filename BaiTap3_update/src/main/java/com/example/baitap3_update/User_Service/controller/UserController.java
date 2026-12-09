package com.example.baitap3_update.User_Service.controller;

import com.example.baitap3_update.User_Service.dto.UserResDTO;
import com.example.baitap3_update.User_Service.entity.User;
import com.example.baitap3_update.User_Service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @GetMapping
    public List<UserResDTO> getAllUsers() {

        return userService.getAllUsers();
    }
    @GetMapping("/{id}")
    public UserResDTO getUserById(
            @PathVariable Long id
    ) {

        return userService.getUserById(id);
    }
    @PostMapping
    public UserResDTO createUser(
            @RequestBody User user
    ) {

        return userService.createUser(user);
    }
}
