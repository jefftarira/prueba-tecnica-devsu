package com.jeff.devsu.cuentamovimientosservice.cuenta.dto;

import lombok.Builder;

@Builder
public record ClienteDto(Long id, String nombre) {
}
