package com.jeff.devsu.cuentamovimientosservice.movimiento.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record MovimientoRequest(
        @NotNull(message = "Valor es obligatorio")
        @Digits(integer = 10, fraction = 2, message = "Solo se permiten 2 decimales")
        BigDecimal valor,

        @NotNull(message = "Cuenta id es obligatorio")
        Long cuentaId) {
}
