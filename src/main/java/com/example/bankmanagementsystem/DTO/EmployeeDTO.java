package com.example.bankmanagementsystem.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDTO {

    @Size(min=4,max=10)
    private String username;

    @Size(min=6)
    private String password;

    @Size(min=2,max=20)
    private String name;

    @Email
    private String email;

    @NotEmpty
    private String position;

    @Min(0)
    private Double salary;
}
