package com.desafio_combustiveis.posto_combustivel.infrastructure.repositories;

import com.desafio_combustiveis.posto_combustivel.infrastructure.entities.Abastecimento;
import com.desafio_combustiveis.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Integer> {
}
