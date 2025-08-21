package com.jeff.devsu.cuentamovimientosservice.cuenta.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "cuentas")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Cuenta {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El número de cuenta es obligatorio")
  @Column(name = "numero_cuenta", unique = true, nullable = false)
  private String numeroCuenta;

  @NotBlank(message = "El tipo de cuenta es obligatorio")
  @Column(name = "tipo_cuenta", nullable = false)
  private String tipoCuenta;

  @NotNull(message = "El saldo inicial es obligatorio")
  @DecimalMin(value = "0.0", message = "El saldo inicial no puede ser negativo")
  @Column(name = "saldo_inicial", nullable = false, precision = 19, scale = 2)
  private BigDecimal saldoInicial;

  @NotNull(message = "El estado es obligatorio")
  @Column(name = "estado", nullable = false)
  private Boolean estado;

  @NotNull(message = "El ID del cliente es obligatorio")
  @Column(name = "cliente_id", nullable = false)
  private Long clienteId;

}
