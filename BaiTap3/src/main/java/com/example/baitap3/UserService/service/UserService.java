package com.example.baitap3.UserService.service;

import com.example.baitap3.UserService.dto.UserResDTO;
import com.example.baitap3.UserService.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<UserResDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> UserResDTO.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .fullName(user.getFullName())
                        .build())
                .toList();
    }
}
