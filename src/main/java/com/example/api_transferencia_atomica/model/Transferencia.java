package com.example.api_transferencia_atomica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_transferencia")
@AllArgsConstructor
@NoArgsConstructor
public class Transferencia {
    @Id
    private UUID id;
    private Long contaOrigemId;
    private Long contaDestinoId;
    private BigDecimal valor;
    private OffsetDateTime dataHora;


}
