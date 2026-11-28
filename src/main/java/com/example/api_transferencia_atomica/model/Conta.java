package com.example.api_transferencia_atomica.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "tb_conta")
@NoArgsConstructor
@Getter
@Setter
public class Conta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titular;
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal saldo;

    public Conta (String titular, BigDecimal saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }
}
