package com.example.api_transferencia_atomica.repository;

import com.example.api_transferencia_atomica.model.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransferenciaRepository extends JpaRepository<Transferencia, UUID> {
}
