package com.jeff.devsu.clienteservice.cliente.service;

import com.jeff.devsu.clienteservice.cliente.dto.ClienteDto;
import com.jeff.devsu.clienteservice.cliente.dto.ClienteRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ClienteService {

  List<ClienteDto> findAll();

  ClienteDto getClienteById(Long id);

  ClienteDto crearCliente(ClienteRequest clienteRequest);

  @Transactional
  ClienteDto actualizarCliente(Long clienteId, ClienteRequest clienteRequest);

  @Transactional
  void eliminarCliente(Long clienteId);



}
