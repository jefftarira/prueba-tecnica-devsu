package com.jeff.devsu.clienteservice.cliente.dto;

import jakarta.validation.constraints.*;

public record ClienteRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        String nombre,

        @NotBlank(message = "El género es obligatorio")
        @Pattern(regexp = "^(Masculino|Femenino|Otro)$", message = "El género debe ser: Masculino, Femenino u Otro")
        String genero,

        @NotNull(message = "La edad es obligatoria")
        @Min(value = 18, message = "La edad mínima es 18 años")
        @Max(value = 120, message = "La edad máxima es 120 años")
        Integer edad,

        @NotBlank(message = "La identificación es obligatoria")
        @Size(min = 8, max = 15, message = "La identificación debe tener entre 8 y 15 caracteres")
        String identificacion,

        @NotBlank(message = "La dirección es obligatoria")
        @Size(min = 5, max = 200, message = "La dirección debe tener entre 5 y 200 caracteres")
        String direccion,

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = "^[0-9]{8,15}$", message = "El teléfono debe contener solo números y tener entre 8 y 15 dígitos")
        String telefono,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, max = 20, message = "La contraseña debe tener entre 6 y 20 caracteres")
        String contrasena,

        @NotNull(message = "El estado es obligatorio")
        Boolean estado
) {
}
