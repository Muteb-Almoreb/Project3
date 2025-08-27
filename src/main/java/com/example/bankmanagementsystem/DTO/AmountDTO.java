package com.example.bankmanagementsystem.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AmountDTO {

    @NotNull private Integer accountId;

    @NotNull
    @Min(1) private Double amount;
}
