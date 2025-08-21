package com.jeff.devsu.cuentamovimientosservice.cuenta.service;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaDto;
import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaRequest;
import com.jeff.devsu.cuentamovimientosservice.cuenta.entity.Cuenta;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CuentaService {

  List<CuentaDto> obtenerCuentas();

  CuentaDto obtenerCuenta(Long id);

  Cuenta findById(Long id);

  CuentaDto crearCuenta(CuentaRequest cuenta);

  CuentaDto modificarCuenta(Long cuentaId, CuentaRequest cuenta);

}
