package com.example.baitap3_update.User_Service.service;

import com.example.baitap3_update.User_Service.dto.UserResDTO;
import com.example.baitap3_update.User_Service.entity.User;
import com.example.baitap3_update.User_Service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private UserResDTO toDTO(User user) {

        return UserResDTO.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .build();
    }
    public List<UserResDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }
    public UserResDTO getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Không tìm thấy người dùng có ID: " + id
                ));

        return toDTO(user);
    }
    public UserResDTO createUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email đã tồn tại!"
            );
        }
        User savedUser = userRepository.save(user);

        return toDTO(savedUser);
    }
}
