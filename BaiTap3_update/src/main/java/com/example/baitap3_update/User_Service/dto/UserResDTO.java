package com.example.baitap3_update.User_Service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResDTO {
    private Long id;
    private String fullName;
    private String email;
}
