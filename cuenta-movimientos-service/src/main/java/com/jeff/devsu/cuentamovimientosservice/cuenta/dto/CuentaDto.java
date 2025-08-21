package com.jeff.devsu.cuentamovimientosservice.cuenta.dto;


import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record CuentaDto(Long id,
                        String numeroCuenta,
                        String tipoCuenta,
                        BigDecimal saldoInicial,
                        Boolean estado,
                        ClienteDto cliente) {
}
