package com.jeff.devsu.cuentamovimientosservice.cuenta.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CuentaRequest(
        @NotBlank(message = "El número de cuenta es obligatorio")
        @Size(min = 6, max = 15, message = "El número de cuenta debe tener entre 6 y 15 caracteres")
        String numeroCuenta,

        @NotBlank(message = "El tipo de cuenta es obligatorio")
        @Pattern(regexp = "^(Ahorros|Corriente)$", message = "El tipo de cuenta debe ser: Ahorros, Corriente")
        String tipoCuenta,

        @NotNull(message = "El saldo inicial es obligatario")
        @DecimalMin(value = "0.00", message = "El saldo inicial debe ser mayor o igual a 0.00")
        BigDecimal saldoInicial,

        @NotNull(message = "El estado es obligatorio")
        Boolean estado,

        @NotNull(message = "El id del cliente es obligatorio")
        Long clienteId
) {

}
