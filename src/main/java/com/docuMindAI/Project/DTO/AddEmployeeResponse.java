package com.docuMindAI.Project.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
public class AddEmployeeResponse {

    Long employeeId;
    String name;

}
