package com.example.bankmanagementsystem.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferDTO {

    @NotNull
    private Integer fromAccountId;

    @NotNull
    private Integer toAccountId;

    @NotNull
    @Min(1) private Double amount;
}
