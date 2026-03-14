package com.docuMindAI.Project.Service;

import com.docuMindAI.Project.DTO.*;
import com.docuMindAI.Project.Model.Admin;
import com.docuMindAI.Project.Model.Company;
import com.docuMindAI.Project.Model.Type.RoleType;
import com.docuMindAI.Project.Model.User;
import com.docuMindAI.Project.Repository.AdminRepository;
import com.docuMindAI.Project.Repository.CompanyRepository;
import com.docuMindAI.Project.Repository.UserRepository;
import com.docuMindAI.Project.Security.AuthUtil;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.Random;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final CompanyRepository companyRepository;
    private final ObjectMapper objectMapper;

    // Login Method
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateToken(user);

        return new LoginResponseDto(token, user.getId());
    }


    // SignUp method for admin

    public SignupResponseDto signup(SignupRequestDto signupRequestDto) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if (user != null) throw new IllegalArgumentException("User Already Exists");

        user = userRepository.save(User.builder()
                .username(signupRequestDto.getUsername())
                .roles(Set.of(RoleType.ADMIN))
                .email(signupRequestDto.getEmail())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .build()
        );
        Admin admin = new Admin();
        admin.setUser(user);
        admin.setFirstName(signupRequestDto.getFirstName());
        admin.setLastName(signupRequestDto.getLastName());
        admin.setEmail(signupRequestDto.getEmail());
        adminRepository.save(admin);

        return new SignupResponseDto(user.getId(),user.getUsername());
    }


    // register company
    public RegisterCompanyResponse registerCompany(RegisterCompanyRequest request) {
        Company company = companyRepository.findBycompanyNameIgnoreCase(request.getCompanyName());

        if(company != null) throw new IllegalArgumentException("Company Already Exists");

        String companyCode = companyCode(request.getCompanyName());

        company = objectMapper.convertValue(request,Company.class);
        company.setCompanyCode(companyCode);
        companyRepository.save(company);

        User user = userRepository.findByUsername(request.getUsername()).orElse(null);
        if (user != null) throw new IllegalArgumentException("User Already Exists");

        user = userRepository.save(User.builder()
                .username(request.getUsername())
                .roles(Set.of(RoleType.ADMIN))
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build()
        );
        Admin admin = new Admin();
        admin.setUser(user);
        admin.setFirstName(request.getFirstName());
        admin.setLastName(request.getLastName());
        admin.setEmail(request.getEmail());
        admin.setCompany(company);
        adminRepository.save(admin);
        return new RegisterCompanyResponse(request.getCompanyName(),companyCode,user.getUsername(),user.getId());
    }


    // to generate company code
    public String companyCode(String companyName) {

            String prefix = companyName
                    .replaceAll("[^a-zA-Z]", "")
                    .substring(0, Math.min(5, companyName.length()))
                    .toUpperCase();

            int randomNumber = new Random().nextInt(9000) + 1000;

            return prefix + "-" + randomNumber;
    }
}
