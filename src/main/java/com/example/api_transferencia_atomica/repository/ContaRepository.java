package com.example.api_transferencia_atomica.repository;

import com.example.api_transferencia_atomica.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}
