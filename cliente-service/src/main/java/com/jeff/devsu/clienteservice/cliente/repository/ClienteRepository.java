package com.jeff.devsu.clienteservice.cliente.repository;

import com.jeff.devsu.clienteservice.cliente.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

  boolean existsByIdentificacion(String identificacion);


}
