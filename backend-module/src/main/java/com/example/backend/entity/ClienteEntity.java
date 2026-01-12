package com.example.backend.entity;

import jakarta.persistence.*;
import java.util.List;
import lombok.Data;

@Entity
@Table(name = "CLIENTE")
@Data
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 14)
    private String cpf;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false)
    private Integer idade;

    @Column(nullable = false, length = 10)
    private String sexo;

    public ClienteEntity() {}

    public ClienteEntity(String cpf, String nome, Integer idade, String sexo) {
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

}