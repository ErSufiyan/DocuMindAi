package com.docuMindAI.Project.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequestDto {

    // User fields
    private String username;
    private String email;
    private String password;

    // Admin profile fields
    private String firstName;
    private String lastName;
    private String phoneNumber;

    private String companyName;
    private String companyAddress;
}