package com.jeff.devsu.clienteservice.persona.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "personas")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Persona {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El nombre es obligatorio")
  @Column(name = "nombre", nullable = false)
  private String nombre;

  @NotBlank(message = "El género es obligatorio")
  @Column(name = "genero", nullable = false)
  private String genero;

  @NotNull(message = "La edad es obligatoria")
  @Column(name = "edad", nullable = false)
  private Integer edad;

  @Column(name = "identificacion", unique = true, nullable = false)
  private String identificacion;

  @NotBlank(message = "La dirección es obligatoria")
  @Column(name = "direccion", nullable = false)
  private String direccion;

  @NotBlank(message = "El teléfono es obligatorio")
  @Column(name = "telefono", nullable = false)
  private String telefono;

}
