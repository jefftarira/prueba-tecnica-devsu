package com.jeff.devsu.cuentamovimientosservice.cuenta.service;

import com.jeff.devsu.cuentamovimientosservice.cuenta.dto.ClienteDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class ClienteServiceClient {

  private final WebClient.Builder webClientBuilder;

  @Value("${microservices.cliente.url}")
  private String clienteServiceUrl;


  public ClienteDto getCliente(Long clienteId) {
    try {

      String url = clienteServiceUrl + "/api/clientes/" + clienteId;
      ClienteDto clienteDto = webClientBuilder.build()
              .get()
              .uri(url)
              .retrieve()
              .bodyToMono(ClienteDto.class)
              .timeout(Duration.ofSeconds(5))
              .block();

      if (clienteDto == null)
        throw new IllegalStateException("No se encontró el cliente con el id " + clienteId);

      return clienteDto;
    } catch (Exception e) {
      throw new RuntimeException("Error al obtener datos del cliente : " + e.getMessage());
    }
  }

}
