package com.docuMindAI.Project.Controller;

import com.docuMindAI.Project.DTO.AddEmployeeRequest;
import com.docuMindAI.Project.DTO.AddEmployeeResponse;
import com.docuMindAI.Project.Model.Employee;
import com.docuMindAI.Project.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminConroller {

    private final EmployeeService employeeService;


    @PostMapping("/addEmployee")
    ResponseEntity<AddEmployeeResponse> addEmployee(@RequestBody AddEmployeeRequest employee){
        return ResponseEntity.ok(employeeService.addEmployee(employee));
    }

}
