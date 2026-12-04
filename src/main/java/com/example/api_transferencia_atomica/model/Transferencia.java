package com.example.api_transferencia_atomica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_transferencia")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Transferencia {
    @Id
    private UUID id;
    private Long contaOrigemId;
    private Long contaDestinoId;
    private BigDecimal valor;
    private OffsetDateTime dataHora;

    public Transferencia(Long contaOrigemId, Long contaDestinoId, BigDecimal valor) {
        this.contaOrigemId = contaOrigemId;
        this.contaDestinoId = contaDestinoId;
        this.valor = valor;
    }

    @PrePersist
    public void prePersist() {
        if (id == null) this.id = UUID.randomUUID();
        if (dataHora == null) this.dataHora = OffsetDateTime.now();
    }
}
