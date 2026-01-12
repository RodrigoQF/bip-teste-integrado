package com.example.backend.controller;

import com.example.backend.entity.ClienteEntity;
import com.example.backend.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class ClienteControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private com.example.backend.repository.BeneficioRepository beneficioRepository;

    private ClienteEntity testCliente;

    @BeforeEach
    void setUp() {
        // Clean up - delete benefits first due to foreign key constraints
        beneficioRepository.deleteAll();
        clienteRepository.deleteAll();

        // Create test data
        testCliente = new ClienteEntity("12345678901", "João Silva", 30, "M");
        testCliente = clienteRepository.save(testCliente);
    }

    @Test
    void cadastrarCliente_DeveCadastrarNovoCliente() {
        clienteRepository.deleteAll(); 
        ClienteEntity novoCliente = new ClienteEntity("98765432100", "Maria Santos", 25, "F");

        // When
        ResponseEntity<ClienteEntity> response = restTemplate.postForEntity(
            "http://localhost:" + port + "/cliente/cadastrar",
            novoCliente,
            ClienteEntity.class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getCpf()).isEqualTo("98765432100");
        assertThat(response.getBody().getNome()).isEqualTo("Maria Santos");
        assertThat(response.getBody().getIdade()).isEqualTo(25);
        assertThat(response.getBody().getSexo()).isEqualTo("F");
    }

    @Test
    void loginCliente_DeveRetornarClienteExistente() {
        // When
        ResponseEntity<ClienteEntity> response = restTemplate.postForEntity(
            "http://localhost:" + port + "/cliente/login?cpf=" + testCliente.getCpf(),
            null,
            ClienteEntity.class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getCpf()).isEqualTo(testCliente.getCpf());
        assertThat(response.getBody().getNome()).isEqualTo(testCliente.getNome());
        assertThat(response.getBody().getIdade()).isEqualTo(testCliente.getIdade());
        assertThat(response.getBody().getSexo()).isEqualTo(testCliente.getSexo());
    }

    @Test
    void loginCliente_ClienteNaoEncontrado_DeveRetornar404() {
        // When
        ResponseEntity<ClienteEntity> response = restTemplate.postForEntity(
            "http://localhost:" + port + "/cliente/login?cpf=99999999999",
            null,
            ClienteEntity.class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}