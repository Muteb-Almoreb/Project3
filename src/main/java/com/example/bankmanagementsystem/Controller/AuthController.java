package com.example.bankmanagementsystem.Controller;

import com.example.bankmanagementsystem.API.ApiResponse;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.Employee;
import com.example.bankmanagementsystem.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {



    private final AuthService authService;



    @PostMapping("/register/customer")
    public ResponseEntity<?> registerCustomer(@RequestBody @Valid Customer customer){
        authService.registerCustomer(customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer registered"));
    }


    @PostMapping("/register/employee")
    public ResponseEntity<?> registerEmployee(@RequestBody @Valid Employee employee){
        authService.registerEmployee(employee);
        return ResponseEntity.status(200).body(new ApiResponse("Employee registered"));
    }
}
