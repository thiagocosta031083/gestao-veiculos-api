package com.thiagodealmeidacosta.gestao_veiculos_api.domain;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
public class Carga extends Veiculo implements Calcular {

    private int cargaMax;
    private int tara;

    public Carga() {
        super();
    }

    public int getCargaMax() {
        return cargaMax;
    }

    public void setCargaMax(int cargaMax) {
        this.cargaMax = cargaMax;
    }

    public int getTara() {
        return tara;
    }

    public void setTara(int tara) {
        this.tara = tara;
    }

    @Override
    public float calcVel(float velocMax) {
        return velocMax * 100000;
    }

    @Override
    public int calcular() {
        int soma = 0;
        soma += (int) getVelocMax();
        soma += getQtdRodas();

        if (getMotor() != null) {
            soma += getMotor().getQtdPist();
            soma += getMotor().getPotencia();
        }

        soma += cargaMax;
        soma += tara;

        return soma;
    }
}
