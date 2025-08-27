package com.example.bankmanagementsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Account {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "accountNumber required")
    @Pattern(regexp = "^\\d{4}-\\d{4}-\\d{4}-\\d{4}$", message = "account number must be like 1234-5678-9012-3456")
    @Column(columnDefinition = "varchar(19) not null unique")
    private String accountNumber;


    @Min(value = 0, message = "balance must be >= 0")
    @Column(columnDefinition = "double not null")
    private Double balance = 0.0;


    @Column(columnDefinition = "boolean not null")
    private Boolean isActive = false;


    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
}
