package com.bank.digital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequestDTO {
    @NotBlank(message = "sku khong duoc de trong")
    private String sku;

    @NotNull(message = "quantity khong duoc de trong")
    @Positive(message = "quantity phai lon hon 0")
    private Integer quantity;
}
