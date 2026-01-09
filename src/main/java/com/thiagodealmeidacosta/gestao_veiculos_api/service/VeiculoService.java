package com.thiagodealmeidacosta.gestao_veiculos_api.service;

import com.thiagodealmeidacosta.gestao_veiculos_api.domain.Veiculo;
import com.thiagodealmeidacosta.gestao_veiculos_api.exception.BusinessException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service responsável pelas regras de negócio de Veículos.
 * Atualmente usa lista em memória.
 * Futuramente será integrado ao banco via JPA.
 *
 * @author Thiago de Almeida Costa
 */
@Service
public class VeiculoService {

    // Simulação de persistência (em memória)
    private final List<Veiculo> veiculos = new ArrayList<>();

    /**
     * Salva um veículo na lista.
     */
    public Veiculo salvar(Veiculo veiculo) {
        veiculos.add(veiculo);
        return veiculo;
    }

    /**
     * Lista todos os veículos cadastrados.
     */
    public List<Veiculo> listar() {
        return veiculos;
    }

    /**
     * Busca veículo pelo ID.
     */
    public Veiculo buscarPorId(Long id) throws BusinessException {
        Optional<Veiculo> encontrado = veiculos.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst();

        return encontrado.orElseThrow(() ->
                new BusinessException("Veículo não encontrado com ID: " + id)
        );
    }
}