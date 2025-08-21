package com.jeff.devsu.cuentamovimientosservice.movimiento.entity;

import com.jeff.devsu.cuentamovimientosservice.cuenta.entity.Cuenta;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimientos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Movimiento {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotNull(message = "La fecha es obligatoria")
  @Column(name = "fecha", nullable = false)
  private LocalDateTime fecha;

  @NotNull(message = "El tipo de movimiento es obligatorio")
  @Column(name = "tipo_movimiento", nullable = false)
  private String tipoMovimiento;

  @NotNull(message = "El valor es obligatorio")
  @Column(name = "valor", nullable = false, precision = 19, scale = 2)
  private BigDecimal valor;

  @NotNull(message = "El saldo es obligatorio")
  @Column(name = "saldo", nullable = false, precision = 19, scale = 2)
  private BigDecimal saldo;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "cuenta_id", nullable = false)
  private Cuenta cuenta;

}
