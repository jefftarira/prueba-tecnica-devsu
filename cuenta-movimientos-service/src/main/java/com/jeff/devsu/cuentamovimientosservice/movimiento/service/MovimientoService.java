package com.jeff.devsu.cuentamovimientosservice.movimiento.service;

import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.MovimientoDto;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.MovimientoRequest;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.ReporteMovimientoDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public interface MovimientoService {

  MovimientoDto obtenerMovimiento(Long movimientoId);

  MovimientoDto crearMovimiento(MovimientoRequest movimientoRequest);

  List<ReporteMovimientoDto> generarReporteMovimientos(LocalDateTime fechaInicio, LocalDateTime fechaFin, Long clienteId);

}
