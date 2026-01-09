package com.thiagodealmeidacosta.gestao_veiculos_api.exception;

/**
 *
 * @author Thiago de Almeida Costa
 */
public class VeicExistException extends BusinessException {
    
    public VeicExistException(){
        super("Já existe um veículo com esta placa!");
    }    
}
