package com.jeff.devsu.cuentamovimientosservice.movimiento.repository;

import com.jeff.devsu.cuentamovimientosservice.movimiento.entity.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {


  @Query(value = """
          SELECT m.saldo
                 FROM movimientos m
                 WHERE m.cuenta_id = :accountId
                 ORDER BY m.fecha DESC
                 LIMIT 1
          """, nativeQuery = true)
  BigDecimal getLastBalanceByAccountId(Long accountId);

  @Query("""
          SELECT m FROM Movimiento m
                   JOIN m.cuenta c
                   WHERE c.clienteId = :clienteId
                   AND m.fecha BETWEEN :fechaInicio AND :fechaFin
                   ORDER BY m.fecha
          """)
  List<Movimiento> findMovimientosByClienteAndFechas(Long clienteId, LocalDateTime fechaInicio, LocalDateTime fechaFin);
}
