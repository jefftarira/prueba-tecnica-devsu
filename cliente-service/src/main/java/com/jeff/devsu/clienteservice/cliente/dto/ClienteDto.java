package com.jeff.devsu.clienteservice.cliente.dto;

import lombok.Builder;

@Builder
public record ClienteDto(
        Long id,
        String clienteId,
        String nombre,
        String genero,
        Integer edad,
        String identificacion,
        String direccion,
        String telefono,
        Boolean estado
) {
}
