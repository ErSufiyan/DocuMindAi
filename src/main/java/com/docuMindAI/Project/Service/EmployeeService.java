package com.docuMindAI.Project.Service;

import com.docuMindAI.Project.DTO.AddEmployeeRequest;
import com.docuMindAI.Project.DTO.AddEmployeeResponse;
import com.docuMindAI.Project.Model.Employee;
import com.docuMindAI.Project.Model.User;
import com.docuMindAI.Project.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;


    public AddEmployeeResponse addEmployee(AddEmployeeRequest employee) {

        Employee emp = employeeRepository.findByEmail(employee.getEmail()).orElse(null);
        if(emp != null) throw new IllegalArgumentException("Employee already exists");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = (User) authentication.getPrincipal();


        emp = employeeRepository.save (Employee.builder()
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .phoneNumber(employee.getMobileNumber())
                .department(employee.getDepartment())
                .designation(employee.getDestination())
                .user(user)
                .build()
        );


        return new AddEmployeeResponse(emp.getId(), emp.getFirstName());
    }
}
