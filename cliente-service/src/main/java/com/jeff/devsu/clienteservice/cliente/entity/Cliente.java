package com.jeff.devsu.clienteservice.cliente.entity;


import com.jeff.devsu.clienteservice.persona.entity.Persona;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "clientes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Cliente extends Persona {

  @Column(name = "cliente_id", updatable = false, nullable = false, unique = true)
  private String clienteId;

  @NotBlank(message = "La contraseña es obligatoria")
  @Column(name = "contrasena", nullable = false)
  private String contrasena;

  @NotNull(message = "El estado es obligatorio")
  @Column(name = "estado", nullable = false)
  private Boolean estado;

}
