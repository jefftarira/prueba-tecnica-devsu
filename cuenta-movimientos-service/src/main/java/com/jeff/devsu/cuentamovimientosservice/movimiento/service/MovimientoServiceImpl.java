package com.jeff.devsu.cuentamovimientosservice.movimiento.service;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.CuentaDto;
import com.jeff.devsu.cuentamovimientosservice.cuenta.entity.Cuenta;
import com.jeff.devsu.cuentamovimientosservice.cuenta.service.CuentaService;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.MovimientoDto;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.MovimientoRequest;
import com.jeff.devsu.cuentamovimientosservice.movimiento.dto.ReporteMovimientoDto;
import com.jeff.devsu.cuentamovimientosservice.movimiento.entity.Movimiento;
import com.jeff.devsu.cuentamovimientosservice.movimiento.mapper.MovimientoMapper;
import com.jeff.devsu.cuentamovimientosservice.movimiento.repository.MovimientoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovimientoServiceImpl implements MovimientoService {

  private final MovimientoRepository movimientoRepository;
  private final CuentaService cuentaService;
  private final MovimientoMapper movimientoMapper;

  public MovimientoDto obtenerMovimiento(Long movimientoId) {
    Movimiento movimiento = movimientoRepository.findById(movimientoId)
            .orElseThrow(() -> new IllegalStateException("No se encontro el movimiento con el id:" + movimientoId));
    CuentaDto cuenta = cuentaService.obtenerCuenta(movimiento.getCuenta().getId());

    return movimientoMapper.toDto(movimiento, cuenta);
  }

  @Transactional
  public MovimientoDto crearMovimiento(MovimientoRequest movimientoRequest) {
    Cuenta cuenta = cuentaService.findById(movimientoRequest.cuentaId());

    BigDecimal nuevoSaldoCuenta = calcularSaldoPorCuenta(cuenta, movimientoRequest.valor());
    if (nuevoSaldoCuenta.compareTo(BigDecimal.ZERO) < 0) throw new IllegalStateException("Saldo no disponible");

    Movimiento movimiento = new Movimiento();
    movimiento.setFecha(LocalDateTime.now());
    movimiento.setTipoMovimiento(cuenta.getTipoCuenta());
    movimiento.setValor(movimientoRequest.valor());
    movimiento.setSaldo(nuevoSaldoCuenta);
    movimiento.setCuenta(cuenta);

    Movimiento movimientoGuardado = movimientoRepository.save(movimiento);
    CuentaDto cuentaDto = cuentaService.obtenerCuenta(movimientoGuardado.getCuenta().getId());
    return movimientoMapper.toDto(movimientoRepository.save(movimiento), cuentaDto);
  }

  public List<ReporteMovimientoDto> generarReporteMovimientos(LocalDateTime fechaInicio, LocalDateTime fechaFin, Long clienteId) {
    List<Movimiento> movimientos = movimientoRepository.findMovimientosByClienteAndFechas(clienteId, fechaInicio, fechaFin);
    List<Long> cuentasId = movimientos.stream().map(mov -> mov.getCuenta().getId()).distinct().toList();

    Map<Long, CuentaDto> cuentasDtoMap = cuentasId.stream().map(cuentaService::obtenerCuenta)
            .collect(Collectors.toMap(CuentaDto::id, cuentaDto -> cuentaDto));

    return movimientos.stream()
            .map(mov -> movimientoMapper.toReportDto(mov, cuentasDtoMap.get(mov.getCuenta().getId())))
            .toList();
  }

  private BigDecimal calcularSaldoPorCuenta(Cuenta cuenta, BigDecimal valorMovimiento) {
    BigDecimal ultimoSaldo = movimientoRepository.getLastBalanceByAccountId(cuenta.getId());
    return ultimoSaldo != null ? ultimoSaldo.add(valorMovimiento) : cuenta.getSaldoInicial().add(valorMovimiento);
  }


}
