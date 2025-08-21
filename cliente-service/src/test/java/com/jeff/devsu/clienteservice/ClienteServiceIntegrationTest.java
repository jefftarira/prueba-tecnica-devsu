package com.jeff.devsu.clienteservice;

import com.jeff.devsu.clienteservice.cliente.dto.ClienteDto;
import com.jeff.devsu.clienteservice.cliente.dto.ClienteRequest;
import com.jeff.devsu.clienteservice.cliente.entity.Cliente;
import com.jeff.devsu.clienteservice.cliente.repository.ClienteRepository;
import com.jeff.devsu.clienteservice.cliente.service.ClienteService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
@Transactional
@DisplayName("Pruebas de Integración - ClienteService")
public class ClienteServiceIntegrationTest {

  @Container
  static PostgreSQLContainer<?> postgreSQLContainer = new PostgreSQLContainer<>("postgres:17.6")
          .withDatabaseName("test_cuenta_db")
          .withUsername("postgres")
          .withPassword("postgres");

  @Autowired
  private ClienteService clienteService;

  @Autowired
  private ClienteRepository clienteRepository;
  private ClienteRequest clienteRequestValido;

  @DynamicPropertySource
  static void configureProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgreSQLContainer::getJdbcUrl);
    registry.add("spring.datasource.username", postgreSQLContainer::getUsername);
    registry.add("spring.datasource.password", postgreSQLContainer::getPassword);
  }

  @BeforeEach
  void setUp() {
    clienteRequestValido = new ClienteRequest(
            "Jose Lema",
            "Masculino",
            35,
            "09876543210",
            "Otavalo sn y principal",
            "098254785",
            "1234",
            true
    );
  }

  @Test
  @DisplayName("Debe crear cliente exitosamente con datos válidos")
  void testCrearCliente_IntegracionCompleta_DebeCrearExitosamente() {
    ClienteDto clienteCreado = clienteService.crearCliente(clienteRequestValido);
    assertThat(clienteCreado).isNotNull();
    assertThat(clienteCreado.id()).isNotNull();
    assertThat(clienteCreado.nombre()).isEqualTo("Jose Lema");
    assertThat(clienteCreado.identificacion()).isEqualTo("09876543210");
    assertThat(clienteCreado.estado()).isTrue();


    Optional<Cliente> clienteEnBD = clienteRepository.findById(clienteCreado.id());
    assertThat(clienteEnBD).isPresent();
    assertThat(clienteEnBD.get().getNombre()).isEqualTo("Jose Lema");
    assertThat(clienteEnBD.get().getIdentificacion()).isEqualTo("09876543210");
  }

}
