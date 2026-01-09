package com.thiagodealmeidacosta.gestao_veiculos_api.repository;

import com.thiagodealmeidacosta.gestao_veiculos_api.domain.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    // Métodos customizados poderão ser adicionados futuramente
}