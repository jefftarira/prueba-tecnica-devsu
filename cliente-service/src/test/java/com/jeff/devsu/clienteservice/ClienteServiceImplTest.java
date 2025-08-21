package com.jeff.devsu.clienteservice;

import com.jeff.devsu.clienteservice.cliente.dto.ClienteDto;
import com.jeff.devsu.clienteservice.cliente.dto.ClienteRequest;
import com.jeff.devsu.clienteservice.cliente.entity.Cliente;
import com.jeff.devsu.clienteservice.cliente.mapper.ClienteMapper;
import com.jeff.devsu.clienteservice.cliente.repository.ClienteRepository;
import com.jeff.devsu.clienteservice.cliente.service.ClienteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ClienteServiceImpl Tests")
public class ClienteServiceImplTest {

  @Mock
  private ClienteRepository clienteRepository;

  @Mock
  private ClienteMapper clienteMapper;

  @InjectMocks
  private ClienteServiceImpl clienteService;

  private Cliente cliente;
  private ClienteDto clienteDto;
  private ClienteRequest clienteRequest;

  @BeforeEach
  void setUp() {
    // Configurar datos de prueba
    cliente = Cliente.builder()
            .id(1L)
            .clienteId("12345678")
            .nombre("Jose Lema")
            .genero("Masculino")
            .edad(35)
            .identificacion("12345678")
            .direccion("Otavalo sn y principal")
            .telefono("098254785")
            .contrasena("1234")
            .estado(true)
            .build();

    clienteDto = ClienteDto.builder()
            .id(1L)
            .clienteId("12345678")
            .nombre("Jose Lema")
            .genero("Masculino")
            .edad(35)
            .identificacion("12345678")
            .direccion("Otavalo sn y principal")
            .telefono("098254785")
            .estado(true)
            .build();

    clienteRequest = new ClienteRequest(
            "Jose Lema",
            "Masculino",
            35,
            "12345678",
            "Otavalo sn y principal",
            "098254785",
            "1234",
            true
    );
  }


  @Test
  @DisplayName("Debe retornar cliente cuando getClienteById es llamado con ID válido")
  void testGetClienteById_ConIdValido_DebeRetornarCliente() {
    Long clienteId = 1L;
    when(clienteRepository.findById(clienteId)).thenReturn(Optional.of(cliente));
    when(clienteMapper.toDto(cliente)).thenReturn(clienteDto);

    ClienteDto resultado = clienteService.getClienteById(clienteId);

    assertThat(resultado).isNotNull();
    assertThat(resultado.id()).isEqualTo(1L);
    assertThat(resultado.nombre()).isEqualTo("Jose Lema");

    verify(clienteRepository).findById(clienteId);
    verify(clienteMapper).toDto(cliente);
  }

  @Test
  @DisplayName("Debe lanzar excepción cuando getClienteById es llamado con ID inexistente")
  void testGetClienteById_ConIdInexistente_DebeLanzarExcepcion() {
    Long clienteId = 999L;
    when(clienteRepository.findById(clienteId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> clienteService.getClienteById(clienteId))
            .isInstanceOf(IllegalStateException.class)
            .hasMessageContaining("No se encontro cliente con el ID :" + clienteId);

    verify(clienteRepository).findById(clienteId);
    verify(clienteMapper, never()).toDto(any(Cliente.class));
  }


  @Test
  @DisplayName("Debe crear cliente exitosamente cuando los datos son válidos")
  void testCrearCliente_ConDatosValidos_DebeCrearCliente() {
    when(clienteRepository.existsByIdentificacion(clienteRequest.identificacion())).thenReturn(false);
    when(clienteMapper.toEntity(clienteRequest)).thenReturn(cliente);
    when(clienteRepository.save(cliente)).thenReturn(cliente);
    when(clienteMapper.toDto(cliente)).thenReturn(clienteDto);

    ClienteDto resultado = clienteService.crearCliente(clienteRequest);

    assertThat(resultado).isNotNull();
    assertThat(resultado.nombre()).isEqualTo("Jose Lema");
    assertThat(resultado.identificacion()).isEqualTo("12345678");

    verify(clienteRepository).existsByIdentificacion(clienteRequest.identificacion());
    verify(clienteMapper).toEntity(clienteRequest);
    verify(clienteRepository).save(cliente);
    verify(clienteMapper).toDto(cliente);
  }

}
