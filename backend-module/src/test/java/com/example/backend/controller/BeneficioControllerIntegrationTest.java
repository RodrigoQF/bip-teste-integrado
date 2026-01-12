package com.example.backend.controller;

import com.example.backend.entity.BeneficioEntity;
import com.example.backend.entity.ClienteEntity;
import com.example.backend.repository.BeneficioRepository;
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

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class BeneficioControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private BeneficioRepository beneficioRepository;

    private ClienteEntity testCliente;
    private BeneficioEntity testBeneficio1;
    private BeneficioEntity testBeneficio2;

    @BeforeEach
    void setUp() {
        // Clean up
        beneficioRepository.deleteAll();
        clienteRepository.deleteAll();

        testCliente = new ClienteEntity("12345678901", "João Silva", 30, "M");
        testCliente = clienteRepository.save(testCliente);

        testBeneficio1 = new BeneficioEntity(testCliente, "Benefício 1", "Descrição 1", new BigDecimal("1000.00"));
        testBeneficio1 = beneficioRepository.save(testBeneficio1);

        testBeneficio2 = new BeneficioEntity(testCliente, "Benefício 2", "Descrição 2", new BigDecimal("500.00"));
        testBeneficio2 = beneficioRepository.save(testBeneficio2);
    }

    @Test
    void consultarBeneficios_DeveRetornarListaDeBeneficios() {
        // When
        ResponseEntity<BeneficioEntity[]> response = restTemplate.getForEntity(
            "http://localhost:" + port + "/beneficio/consultar?cpf=" + testCliente.getCpf(),
            BeneficioEntity[].class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().length).isEqualTo(2);
        assertThat(response.getBody()[0].getNome()).isEqualTo("Benefício 1");
        assertThat(response.getBody()[1].getNome()).isEqualTo("Benefício 2");
    }

    @Test
    void adicionarBeneficio_DeveAdicionarNovoBeneficio() {
        // Given
        BeneficioEntity novoBeneficio = new BeneficioEntity();
        novoBeneficio.setNome("Novo Benefício");
        novoBeneficio.setDescricao("Descrição do novo benefício");
        novoBeneficio.setValor(new BigDecimal("750.00"));

        // When
        ResponseEntity<BeneficioEntity[]> response = restTemplate.postForEntity(
            "http://localhost:" + port + "/beneficio/adicionar?cpf=" + testCliente.getCpf(),
            novoBeneficio,
            BeneficioEntity[].class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().length).isEqualTo(3); // Original 2 + 1 new

        boolean found = false;
        for (BeneficioEntity beneficio : response.getBody()) {
            if ("Novo Benefício".equals(beneficio.getNome())) {
                found = true;
                assertThat(beneficio.getDescricao()).isEqualTo("Descrição do novo benefício");
                assertThat(beneficio.getValor()).isEqualTo(new BigDecimal("750.00"));
                break;
            }
        }
        assertThat(found).isTrue();
    }

    @Test
    void transferir_DeveTransferirValorEntreBeneficios() {
        // When
        ResponseEntity<BeneficioEntity[]> response = restTemplate.postForEntity(
            "http://localhost:" + port + "/beneficio/atualizar?cpf=" + testCliente.getCpf() +
            "&fromId=" + testBeneficio1.getId() + "&toId=" + testBeneficio2.getId() + "&amount=200.00",
            null,
            BeneficioEntity[].class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().length).isEqualTo(2);

        BeneficioEntity beneficio1 = null;
        BeneficioEntity beneficio2 = null;
        for (BeneficioEntity beneficio : response.getBody()) {
            if (beneficio.getId().equals(testBeneficio1.getId())) {
                beneficio1 = beneficio;
            } else if (beneficio.getId().equals(testBeneficio2.getId())) {
                beneficio2 = beneficio;
            }
        }

        assertThat(beneficio1).isNotNull();
        assertThat(beneficio2).isNotNull();
        assertThat(beneficio1.getValor()).isEqualTo(new BigDecimal("800.00")); // 1000 - 200
        assertThat(beneficio2.getValor()).isEqualTo(new BigDecimal("700.00")); // 500 + 200
    }

    @Test
    void deletarBeneficio_DeveRemoverBeneficio() {
        // When
        ResponseEntity<BeneficioEntity[]> response = restTemplate.postForEntity(
            "http://localhost:" + port + "/beneficio/deletar?cpf=" + testCliente.getCpf() + "&id=" + testBeneficio1.getId(),
            null,
            BeneficioEntity[].class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().length).isEqualTo(1);
        assertThat(response.getBody()[0].getId()).isEqualTo(testBeneficio2.getId());
    }
}