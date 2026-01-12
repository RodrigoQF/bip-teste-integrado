package com.example.backend.service;

import com.example.backend.entity.BeneficioEntity;
import com.example.backend.entity.ClienteEntity;
import com.example.backend.repository.BeneficioRepository;
import com.example.backend.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class BeneficioService {

    @Autowired
    private BeneficioRepository beneficioRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public List<BeneficioEntity> consultarBeneficios(String cpf) {
        ClienteEntity cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        return beneficioRepository.findByClienteId(cliente.getId());
    }

    public List<BeneficioEntity> adicionarBeneficio(String cpf, BeneficioEntity beneficio) {
        ClienteEntity cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        beneficio.setCliente(cliente);
        beneficioRepository.save(beneficio);
        return consultarBeneficios(cpf);
    }

    public List<BeneficioEntity> deletarBeneficio(String cpf, Long beneficioId) {
        ClienteEntity cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        BeneficioEntity beneficio = beneficioRepository.findById(beneficioId)
                .orElseThrow(() -> new RuntimeException("Benefício não encontrado"));
        if (!beneficio.getCliente().getId().equals(cliente.getId())) {
            throw new RuntimeException("Benefício não pertence ao cliente");
        }
        beneficioRepository.delete(beneficio);
        return consultarBeneficios(cpf);
    }

    public List<BeneficioEntity> transfer(String cpf, Long fromId, Long toId, BigDecimal amount) {
        ClienteEntity cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        BeneficioEntity from = beneficioRepository.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Benefício de origem não encontrado"));
        BeneficioEntity to = beneficioRepository.findById(toId)
                .orElseThrow(() -> new RuntimeException("Benefício de destino não encontrado"));

        if (!from.getCliente().getId().equals(cliente.getId()) || !to.getCliente().getId().equals(cliente.getId())) {
            throw new RuntimeException("Benefícios devem pertencer ao cliente");
        }

        if (from.getValor().compareTo(amount) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        from.setValor(from.getValor().subtract(amount));
        to.setValor(to.getValor().add(amount));

        beneficioRepository.save(from);
        beneficioRepository.save(to);
        return consultarBeneficios(cpf);
    }
}