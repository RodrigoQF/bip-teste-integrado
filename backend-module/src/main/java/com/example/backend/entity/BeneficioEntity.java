package com.example.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Entity
@Table(name = "BENEFICIO")
@Data
public class BeneficioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLIENTE_ID", nullable = false)
    @JsonIgnore
    private ClienteEntity cliente;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 255)
    private String descricao;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    @Column(nullable = false)
    private Boolean ativo = true;

    @Version
    private Long version;

    // Constructors
    public BeneficioEntity() {}

    public BeneficioEntity(ClienteEntity cliente, String nome, String descricao, BigDecimal valor) {
        this.cliente = cliente;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
    }

}