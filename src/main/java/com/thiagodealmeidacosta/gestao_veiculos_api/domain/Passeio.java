package com.thiagodealmeidacosta.gestao_veiculos_api.domain;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
public class Passeio extends Veiculo implements Calcular {

    private int qtdPassageiros;

    public Passeio() {
        super();
    }

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

    @Override
    public float calcVel(float velocMax) {
        return velocMax * 1000;
    }

    @Override
    public int calcular() {
        int total = 0;
        total += contarLetras(getPlaca());
        total += contarLetras(getMarca());
        total += contarLetras(getModelo());
        total += contarLetras(getCor());
        return total;
    }

    private int contarLetras(String s) {
        if (s == null) return 0;
        int count = 0;
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) count++;
        }
        return count;
    }
}