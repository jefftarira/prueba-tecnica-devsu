package com.jeff.devsu.cuentamovimientosservice.movimiento.mapper;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaDto;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.MovimientoDto;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.ReporteMovimientoDto;
import com.jeff.devsu.cuentamovimientosservice.movimiento.entity.Movimiento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MovimientoMapper {

  public MovimientoDto toDto(Movimiento movimiento, CuentaDto cuenta) {

    return MovimientoDto.builder()
            .id(movimiento.getId())
            .fecha(movimiento.getFecha())
            .tipoMovimiento(movimiento.getTipoMovimiento())
            .valor(movimiento.getValor())
            .saldo(movimiento.getSaldo())
            .cuenta(cuenta)
            .build();
  }

  public ReporteMovimientoDto toReportDto(Movimiento movimiento, CuentaDto cuenta) {
    return ReporteMovimientoDto.builder()
            .fecha(movimiento.getFecha())
            .cliente(cuenta.cliente().nombre())
            .numeroCuenta(cuenta.numeroCuenta())
            .tipoCuenta(cuenta.tipoCuenta())
            .saldoInicial(cuenta.saldoInicial())
            .estado(cuenta.estado())
            .movimiento(movimiento.getValor())
            .saldoDisponible(movimiento.getSaldo())
            .build();
  }

}
