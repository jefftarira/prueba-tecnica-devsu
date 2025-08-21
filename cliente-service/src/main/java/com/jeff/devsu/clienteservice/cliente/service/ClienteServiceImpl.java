package com.jeff.devsu.clienteservice.cliente.service;

import com.jeff.devsu.clienteservice.cliente.dto.ClienteDto;
import com.jeff.devsu.clienteservice.cliente.dto.ClienteRequest;
import com.jeff.devsu.clienteservice.cliente.entity.Cliente;
import com.jeff.devsu.clienteservice.cliente.mapper.ClienteMapper;
import com.jeff.devsu.clienteservice.cliente.repository.ClienteRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService {

  private final ClienteRepository clienteRepository;
  private final ClienteMapper clienteMapper;

  @Override
  public List<ClienteDto> findAll() {
    return clienteRepository.findAll().stream().map((clienteMapper::toDto)).toList();
  }

  @Override
  public ClienteDto getClienteById(Long clienteId) {
    return clienteMapper.toDto(findClienteById(clienteId));
  }

  @Override
  @Transactional
  public ClienteDto crearCliente(ClienteRequest clienteRequest) {
    if (clienteRepository.existsByIdentificacion(clienteRequest.identificacion()))
      throw new IllegalStateException("Ya existe un cliente con el identificacion: " + clienteRequest.identificacion());

    Cliente cliente = clienteMapper.toEntity(clienteRequest);
    return clienteMapper.toDto(clienteRepository.save(cliente));
  }

  @Override
  @Transactional
  public ClienteDto actualizarCliente(Long clienteId, ClienteRequest clienteRequest) {
    Cliente cliente = findClienteById(clienteId);
    Cliente clienteUpdate = clienteMapper.toEntity(clienteRequest);
    clienteUpdate.setId(cliente.getId());

    return clienteMapper.toDto(clienteRepository.save(clienteUpdate));
  }

  @Override
  @Transactional
  public void eliminarCliente(Long clienteId) {
    Cliente cliente = findClienteById(clienteId);
    clienteRepository.delete(cliente);
  }

  private Cliente findClienteById(Long clienteId) {
    Optional<Cliente> clienteOptional = clienteRepository.findById(clienteId);
    if (clienteOptional.isEmpty())
      throw new IllegalStateException("No se encontro cliente con el ID :" + clienteId);

    return clienteOptional.get();
  }

}
