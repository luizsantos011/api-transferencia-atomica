package com.example.api_transferencia_atomica.service;

import com.example.api_transferencia_atomica.model.Conta;
import com.example.api_transferencia_atomica.model.Transferencia;
import com.example.api_transferencia_atomica.repository.ContaRepository;
import com.example.api_transferencia_atomica.repository.TransferenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransferenciaService {
    private final ContaRepository contaRepository;
    private final TransferenciaRepository transferenciaRepository;

    @Transactional
    public void tranferir(Long contaOrigemId, Long contaDestinoId, BigDecimal valor) {
        Conta origem = contaRepository.findById(contaOrigemId).orElseThrow(() -> new IllegalArgumentException("Conta não encontrada"));
        Conta destino = contaRepository.findById(contaDestinoId).orElseThrow(() -> new IllegalArgumentException("Conta não encontrada"));
        if (valor.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("O valor deve ser maior que zero");
        if (valor.compareTo(origem.getSaldo()) > 0) throw new IllegalArgumentException("Saldo insuficiente");
        origem.setSaldo(origem.getSaldo().subtract(valor));
        destino.setSaldo(destino.getSaldo().add(valor));
        contaRepository.save(origem);
        contaRepository.save(destino);
        Transferencia transferencia = new Transferencia(contaOrigemId, contaDestinoId, valor);
        transferenciaRepository.save(transferencia);
    }
}
