package com.jeff.devsu.cuentamovimientosservice.cuenta.repository;

import com.jeff.devsu.cuentamovimientosservice.cuenta.entity.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {



}
