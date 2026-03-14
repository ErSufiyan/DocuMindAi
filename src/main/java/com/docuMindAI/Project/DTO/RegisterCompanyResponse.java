package com.docuMindAI.Project.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterCompanyResponse {

    private String companyName;
    private String companyCode;
    private String username;
    private Long userId;
}
