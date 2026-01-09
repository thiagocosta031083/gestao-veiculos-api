
package com.thiagodealmeidacosta.gestao_veiculos_api.exception;

/**
 *
 * @author Thiago de Almeida Costa
 */
public class VelocException extends BusinessException {
    
    public VelocException() {
        super("A velocidade máxima está fora dos limites brasileiros.");
    }
}
