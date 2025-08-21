package com.jeff.devsu.cuentamovimientosservice.cuenta.service;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.ClienteDto;
import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaDto;
import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaRequest;
import com.jeff.devsu.cuentamovimientosservice.cuenta.entity.Cuenta;
import com.jeff.devsu.cuentamovimientosservice.cuenta.mapper.CuentaMapper;
import com.jeff.devsu.cuentamovimientosservice.cuenta.repository.CuentaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CuentaServiceImpl implements CuentaService {

  private final CuentaRepository cuentaRepository;
  private final CuentaMapper cuentaMapper;
  private final ClienteServiceClient clienteServiceClient;

  @Override
  public List<CuentaDto> obtenerCuentas() {
    return cuentaRepository.findAll().stream().map(cuentaMapper::toDto).toList();
  }

  @Override
  public CuentaDto obtenerCuenta(Long cuentaId) {
    Cuenta cuenta = findById(cuentaId);
    ClienteDto clienteDto = clienteServiceClient.getCliente(cuenta.getClienteId());

    return cuentaMapper.toDto(cuenta, clienteDto);
  }

  @Override
  @Transactional
  public CuentaDto crearCuenta(CuentaRequest cuentaRequest) {
    Cuenta cuenta = cuentaMapper.toEntity(cuentaRequest);
    ClienteDto clienteDto = clienteServiceClient.getCliente(cuentaRequest.clienteId());
    cuenta.setClienteId(clienteDto.id());

    Cuenta cuentaCreada = cuentaRepository.save(cuenta);
    return cuentaMapper.toDto(cuentaCreada);
  }

  @Override
  @Transactional
  public CuentaDto modificarCuenta(Long cuentaId, CuentaRequest cuentaRequest) {
    Cuenta cuenta = findById(cuentaId);
    ClienteDto clienteDto = clienteServiceClient.getCliente(cuentaRequest.clienteId());

    Cuenta cuentaModificar = cuentaMapper.toEntity(cuentaRequest);
    cuentaModificar.setId(cuenta.getId());
    cuentaModificar.setClienteId(clienteDto.id());

    Cuenta cuentaModificada = cuentaRepository.save(cuentaModificar);
    return cuentaMapper.toDto(cuentaModificada);
  }

  public Cuenta findById(Long cuentaId) {
    Optional<Cuenta> cuentaOptional = cuentaRepository.findById(cuentaId);
    if (cuentaOptional.isEmpty())
      throw new IllegalStateException("No se encontro el cuenta con el id:" + cuentaId);

    return cuentaOptional.get();
  }
}
