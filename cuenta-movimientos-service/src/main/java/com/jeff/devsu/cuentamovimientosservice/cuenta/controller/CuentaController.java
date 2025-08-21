package com.jeff.devsu.cuentamovimientosservice.cuenta.controller;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaDto;
import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaRequest;
import com.jeff.devsu.cuentamovimientosservice.cuenta.service.CuentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cuentas")
public class CuentaController {

  private final CuentaService cuentaService;

  @GetMapping
  ResponseEntity<List<CuentaDto>> getCuentas() {
    return ResponseEntity.ok(cuentaService.obtenerCuentas());
  }

  @GetMapping("/{cuentaId}")
  ResponseEntity<CuentaDto> getCuentaById(@PathVariable Long cuentaId) {
    CuentaDto cuentaDto = cuentaService.obtenerCuenta(cuentaId);
    return ResponseEntity.ok(cuentaDto);
  }

  @PostMapping
  ResponseEntity<CuentaDto> crearCuenta(@Valid @RequestBody CuentaRequest cuentaRequest) {
    CuentaDto cuentaDto = cuentaService.crearCuenta(cuentaRequest);
    return ResponseEntity.ok(cuentaDto);
  }

}
