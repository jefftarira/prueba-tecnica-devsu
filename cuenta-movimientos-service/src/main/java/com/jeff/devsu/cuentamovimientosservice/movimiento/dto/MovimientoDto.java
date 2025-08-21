package com.jeff.devsu.cuentamovimientosservice.movimiento.dto;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaDto;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record MovimientoDto(
        Long id,
        LocalDateTime fecha,
        String tipoMovimiento,
        BigDecimal valor,
        BigDecimal saldo,
        CuentaDto cuenta
) {
}
