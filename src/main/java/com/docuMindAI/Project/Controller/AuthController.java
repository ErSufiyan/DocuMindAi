package com.docuMindAI.Project.Controller;


import com.docuMindAI.Project.DTO.*;
import com.docuMindAI.Project.GlobalHandlers.ApiResponse;
import com.docuMindAI.Project.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    ResponseEntity<SignupResponseDto> userSignup(@RequestBody SignupRequestDto signupRequestDto) {
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }

    @PostMapping("/login")
    ResponseEntity<LoginResponseDto> userLogin(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/register-company")
    ResponseEntity <ApiResponse<RegisterCompanyResponse>> registerCompany(@RequestBody @Valid RegisterCompanyRequest registerCompanyRequest) {
        RegisterCompanyResponse response = authService.registerCompany(registerCompanyRequest);
        return ResponseEntity.ok(new ApiResponse<>("success","Company Registered Sucessfully", response));
    }
}
