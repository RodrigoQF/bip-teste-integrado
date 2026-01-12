package com.example.backend.service;

import com.example.backend.entity.ClienteEntity;
import com.example.backend.exception.BusinessException;
import com.example.backend.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public ClienteEntity cadastrarCliente(ClienteEntity cliente) {
        Optional<ClienteEntity> existingCliente = clienteRepository.findByCpf(cliente.getCpf());
        if (existingCliente.isPresent()) {
            throw new BusinessException("Cliente já cadastrado");
        }

        return clienteRepository.save(cliente);
    }

    public Optional<ClienteEntity> loginCliente(String cpf) {
        return clienteRepository.findByCpf(cpf);
    }
}