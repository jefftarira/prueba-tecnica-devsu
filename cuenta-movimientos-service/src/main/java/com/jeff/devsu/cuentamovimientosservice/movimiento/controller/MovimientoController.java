package com.jeff.devsu.cuentamovimientosservice.movimiento.controller;

import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.MovimientoDto;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.MovimientoRequest;
import com.jeff.devsu.cuentamovimientosservice.movimiento.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/movimientos")
public class MovimientoController {

  private final MovimientoService movimientoService;

  @GetMapping("/{movimientoId}")
  ResponseEntity<MovimientoDto> getMovimientoById(@PathVariable("movimientoId") Long movimientoId) {
    return ResponseEntity.ok(movimientoService.obtenerMovimiento(movimientoId));
  }

  @PostMapping
  ResponseEntity<?> crearMovimiento(@Valid @RequestBody MovimientoRequest movimientoRequest) {
    MovimientoDto movimientoDto = movimientoService.crearMovimiento(movimientoRequest);
    return ResponseEntity.ok(movimientoDto);
  }

  @GetMapping("/reporte")
  ResponseEntity<?> generarReporteMovimientos(@RequestParam("fechaInicio")
                                              @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
                                              @RequestParam("fechaFin")
                                              @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
                                              @RequestParam(value = "cliente") Long cliente) {
    LocalDateTime fechaInicioDateTime = fechaInicio.atStartOfDay();
    LocalDateTime fechaFinDateTime = fechaFin.atTime(LocalTime.MAX);
    return ResponseEntity.ok(movimientoService.generarReporteMovimientos(fechaInicioDateTime, fechaFinDateTime, cliente));
  }

}
