package com.example.bankmanagementsystem.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerDTO {


    @Size(min=4,max=10)
    private String username;

    @Size(min=6)
    private String password;

    @Size(min=2,max=20)
    private String name;

    @Email
    private String email;

    @NotEmpty
    @Pattern(regexp = "^05\\d{8}$")
    private String phoneNumber;
}
