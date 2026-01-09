
package com.thiagodealmeidacosta.gestao_veiculos_api.domain;

import javax.persistence.Embeddable;

/**
 *
 * @author Thiago Costa
 */
@Embeddable
public class Motor {
    private int qtdPist;
    private int potencia;
    
    public Motor (){

    }

    public int getQtdPist() {
        return qtdPist;
    }

    public int getPotencia() {
        return potencia;
    }

    public final void setQtdPist(int qtdPist) {
        this.qtdPist = qtdPist;
    }

    public final void setPotencia(int potencia) {
        this.potencia = potencia;
    }
}
