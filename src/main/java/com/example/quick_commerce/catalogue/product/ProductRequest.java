package com.example.quick_commerce.catalogue.product;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Optional;

public record ProductRequest(
        @NotNull @NotBlank @Size(max = 200)
        String name,

        @NotNull @Min(0) @Digits(integer = 8, fraction = 2)
        BigDecimal price,

        @NotNull @Min(0)
        Integer stock,

        @NotNull
        Long categoryId
) {}
