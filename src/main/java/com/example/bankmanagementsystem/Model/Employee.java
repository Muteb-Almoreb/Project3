package com.example.bankmanagementsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "position must not be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String position;


    @NotNull(message = "salary required")
    @Min(value = 0, message = "salary must be >= 0")
    @Column(columnDefinition = "double not null")
    private Double salary;


    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

}
