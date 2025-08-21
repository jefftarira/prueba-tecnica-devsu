package com.jeff.devsu.clienteservice.cliente.mapper;

import com.jeff.devsu.clienteservice.cliente.dto.ClienteDto;
import com.jeff.devsu.clienteservice.cliente.dto.ClienteRequest;
import com.jeff.devsu.clienteservice.cliente.entity.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

  public Cliente toEntity(ClienteRequest clienteRequest) {
    return Cliente.builder()
            .clienteId(clienteRequest.identificacion().trim())
            .nombre(clienteRequest.nombre().trim())
            .genero(clienteRequest.genero().trim())
            .edad(clienteRequest.edad())
            .identificacion(clienteRequest.identificacion().trim())
            .direccion(clienteRequest.direccion().trim())
            .telefono(clienteRequest.telefono().trim())
            .contrasena(clienteRequest.contrasena().trim())
            .estado(clienteRequest.estado())
            .build();
  }

  public ClienteDto toDto(Cliente cliente) {
    return ClienteDto.builder()
            .id(cliente.getId())
            .clienteId(cliente.getClienteId())
            .nombre(cliente.getNombre())
            .genero(cliente.getGenero())
            .edad(cliente.getEdad())
            .identificacion(cliente.getIdentificacion())
            .direccion(cliente.getDireccion())
            .telefono(cliente.getTelefono())
            .estado(cliente.getEstado())
            .build();
  }

}
