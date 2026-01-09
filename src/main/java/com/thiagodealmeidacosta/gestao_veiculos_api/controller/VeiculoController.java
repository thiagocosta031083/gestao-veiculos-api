package com.thiagodealmeidacosta.gestao_veiculos_api.controller;

import com.thiagodealmeidacosta.gestao_veiculos_api.domain.Veiculo;
import com.thiagodealmeidacosta.gestao_veiculos_api.dto.VeiculoDTO;
import com.thiagodealmeidacosta.gestao_veiculos_api.exception.BusinessException;
import com.thiagodealmeidacosta.gestao_veiculos_api.service.VeiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller REST responsável pelos endpoints de Veículos.
 *
 * @author Thiago de Almeida Costa
 */
@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    /**
     * Criar um novo veículo.
     */
    @PostMapping
    public ResponseEntity<VeiculoDTO> criar(@RequestBody VeiculoDTO dto) throws BusinessException {

        Veiculo veiculo = dto.toEntity();
        Veiculo salvo = veiculoService.salvar(veiculo);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(VeiculoDTO.fromEntity(salvo));
    }

    /**
     * Listar todos os veículos.
     */
    @GetMapping
    public ResponseEntity<List<VeiculoDTO>> listar() {

        List<VeiculoDTO> lista = veiculoService.listar()
                .stream()
                .map(VeiculoDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(lista);
    }

    /**
     * Buscar veículo por ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<VeiculoDTO> buscarPorId(@PathVariable Long id) throws BusinessException {

        Veiculo veiculo = veiculoService.buscarPorId(id);
        return ResponseEntity.ok(VeiculoDTO.fromEntity(veiculo));
    }
}