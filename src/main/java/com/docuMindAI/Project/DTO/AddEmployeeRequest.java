package com.docuMindAI.Project.DTO;

import lombok.Data;

@Data
public class AddEmployeeRequest {

    private Long empId;
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String department;
    private String destination;
}
