package com.example.backend.controller;

import com.example.backend.entity.BeneficioEntity;
import com.example.backend.service.BeneficioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/beneficio")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Benefício", description = "API para gerenciamento de benefícios")
public class BeneficioController {

    @Autowired
    private BeneficioService beneficioService;

    @GetMapping("/consultar")
    @Operation(summary = "Consultar benefícios", description = "Consulta todos os benefícios de um cliente pelo CPF")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Benefícios encontrados"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<List<BeneficioEntity>> consultar(@RequestParam String cpf) {
        List<BeneficioEntity> beneficios = beneficioService.consultarBeneficios(cpf);
        return ResponseEntity.ok(beneficios);
    }

    @PostMapping("/adicionar")
    @Operation(summary = "Adicionar benefício", description = "Adiciona um novo benefício para um cliente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Benefício adicionado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<List<BeneficioEntity>> adicionar(@RequestParam String cpf, @RequestBody BeneficioEntity beneficio) {
        List<BeneficioEntity> beneficios = beneficioService.adicionarBeneficio(cpf, beneficio);
        return ResponseEntity.ok(beneficios);
    }

    @PostMapping("/atualizar")
    @Operation(summary = "Transferir valor entre benefícios", description = "Transfere um valor de um benefício para outro do mesmo cliente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Transferência realizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou saldo insuficiente"),
        @ApiResponse(responseCode = "404", description = "Cliente ou benefício não encontrado")
    })
    public ResponseEntity<List<BeneficioEntity>> transferir(@RequestParam String cpf, @RequestParam Long fromId, @RequestParam Long toId, @RequestParam BigDecimal amount) {
        List<BeneficioEntity> beneficios = beneficioService.transfer(cpf, fromId, toId, amount);
        return ResponseEntity.ok(beneficios);
    }

    @PostMapping("/deletar")
    @Operation(summary = "Deletar benefício", description = "Remove um benefício de um cliente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Benefício deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Cliente ou benefício não encontrado")
    })
    public ResponseEntity<List<BeneficioEntity>> deletar(@RequestParam String cpf, @RequestParam Long id) {
        List<BeneficioEntity> beneficiosRestantes = beneficioService.deletarBeneficio(cpf, id);
        return ResponseEntity.ok(beneficiosRestantes);
    }
}