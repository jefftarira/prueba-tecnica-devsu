package com.jeff.devsu.cuentamovimientosservice.cuenta.mapper;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.ClienteDto;
import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaDto;
import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaRequest;
import com.jeff.devsu.cuentamovimientosservice.cuenta.entity.Cuenta;
import org.springframework.stereotype.Component;

@Component
public class CuentaMapper {

  public Cuenta toEntity(CuentaRequest cuentaRequest) {
    return Cuenta.builder()
            .numeroCuenta(cuentaRequest.numeroCuenta().trim())
            .tipoCuenta(cuentaRequest.tipoCuenta().trim())
            .saldoInicial(cuentaRequest.saldoInicial())
            .estado(cuentaRequest.estado())
            .build();
  }

  public CuentaDto toDto(Cuenta cuenta) {
    ClienteDto cliente = ClienteDto.builder()
            .id(cuenta.getClienteId())
            .build();

    return CuentaDto.builder()
            .id(cuenta.getId())
            .numeroCuenta(cuenta.getNumeroCuenta())
            .tipoCuenta(cuenta.getTipoCuenta())
            .saldoInicial(cuenta.getSaldoInicial())
            .estado(cuenta.getEstado())
            .cliente(cliente)
            .build();
  }

  public CuentaDto toDto(Cuenta cuenta, ClienteDto clienteDto) {
    return CuentaDto.builder()
            .id(cuenta.getId())
            .numeroCuenta(cuenta.getNumeroCuenta())
            .tipoCuenta(cuenta.getTipoCuenta())
            .saldoInicial(cuenta.getSaldoInicial())
            .estado(cuenta.getEstado())
            .cliente(clienteDto)
            .build();
  }

}
