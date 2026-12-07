package com.example.baitap3.UserService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResDTO {
    private Long id;
    private String username;
    private String email;
    private String fullName;
}
