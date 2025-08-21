package com.jeff.devsu.clienteservice.cliente.controller;

import com.jeff.devsu.clienteservice.cliente.dto.ClienteDto;
import com.jeff.devsu.clienteservice.cliente.dto.ClienteRequest;
import com.jeff.devsu.clienteservice.cliente.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

  private final ClienteService clienteService;

  @GetMapping
  ResponseEntity<List<ClienteDto>> obtenerTodosLosCliente() {
    return ResponseEntity.ok(clienteService.findAll());
  }

  @GetMapping("/{clienteId}")
  ResponseEntity<ClienteDto> obtenerClientePorId(@PathVariable Long clienteId) {
    ClienteDto clienteDto = clienteService.getClienteById(clienteId);

    return ResponseEntity.ok(clienteDto);
  }

  @PostMapping
  ResponseEntity<ClienteDto> crearCliente(@Valid @RequestBody ClienteRequest clienteRequest) {
    ClienteDto clienteCreado = clienteService.crearCliente(clienteRequest);

    return ResponseEntity.status(HttpStatus.CREATED).body(clienteCreado);
  }

  @PutMapping("/{clienteId}")
  ResponseEntity<ClienteDto> actualizarCliente(@PathVariable Long clienteId,
                                               @Valid @RequestBody ClienteRequest clienteRequest) {
    ClienteDto clienteActualizado = clienteService.actualizarCliente(clienteId, clienteRequest);
    return ResponseEntity.ok(clienteActualizado);
  }


  @DeleteMapping("/{clienteId}")
  ResponseEntity<Void> eliminarCliente(@PathVariable Long clienteId) {
    clienteService.eliminarCliente(clienteId);

    return ResponseEntity.ok().build();
  }

}
