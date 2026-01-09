package com.thiagodealmeidacosta.gestao_veiculos_api.dto;

import com.thiagodealmeidacosta.gestao_veiculos_api.domain.Carga;
import com.thiagodealmeidacosta.gestao_veiculos_api.domain.Motor;
import com.thiagodealmeidacosta.gestao_veiculos_api.domain.Passeio;
import com.thiagodealmeidacosta.gestao_veiculos_api.domain.Veiculo;
import com.thiagodealmeidacosta.gestao_veiculos_api.exception.BusinessException;

public class VeiculoDTO {

    private Long id;

    // "PASSEIO" ou "CARGA"
    private String tipo;

    private String placa;
    private String marca;
    private String modelo;
    private int velocMax;

    // motor
    private int qtdPist;
    private int potencia;

    // passeio
    private Integer qtdPassageiros;

    // carga
    private Integer cargaMax;
    private Integer tara;

    public VeiculoDTO() {
    }

    /* ==========================
       DTO -> ENTIDADE
       ========================== */
    public Veiculo toEntity() {

        Veiculo veiculo;

        if ("PASSEIO".equalsIgnoreCase(this.tipo)) {
            Passeio passeio = new Passeio();
            passeio.setQtdPassageiros(this.qtdPassageiros);
            veiculo = passeio;

        } else if ("CARGA".equalsIgnoreCase(this.tipo)) {
            Carga carga = new Carga();
            carga.setCargaMax(this.cargaMax);
            carga.setTara(this.tara);
            veiculo = carga;

        } else {
            throw new IllegalArgumentException("Tipo de veículo inválido: " + tipo);
        }

        veiculo.setPlaca(this.placa);
        veiculo.setMarca(this.marca);
        veiculo.setModelo(this.modelo);
        veiculo.setVelocMax(this.velocMax);

        Motor motor = new Motor();
        motor.setQtdPist(this.qtdPist);
        motor.setPotencia(this.potencia);
        veiculo.setMotor(motor);

        return veiculo;
    }

    /* ==========================
       ENTIDADE -> DTO
       ========================== */
    public static VeiculoDTO fromEntity(Veiculo v) {

        VeiculoDTO dto = new VeiculoDTO();

        dto.setId(v.getId());
        dto.setPlaca(v.getPlaca());
        dto.setMarca(v.getMarca());
        dto.setModelo(v.getModelo());
        dto.setVelocMax(v.getVelocMax());

        if (v.getMotor() != null) {
            dto.setQtdPist(v.getMotor().getQtdPist());
            dto.setPotencia(v.getMotor().getPotencia());
        }

        if (v instanceof Passeio) {
            dto.setTipo("PASSEIO");
            dto.setQtdPassageiros(((Passeio) v).getQtdPassageiros());
        }

        if (v instanceof Carga) {
            dto.setTipo("CARGA");
            dto.setCargaMax(((Carga) v).getCargaMax());
            dto.setTara(((Carga) v).getTara());
        }

        return dto;
    }

    /* ==========================
       GETTERS & SETTERS
       ========================== */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVelocMax() {
        return velocMax;
    }

    public void setVelocMax(int velocMax) {
        this.velocMax = velocMax;
    }

    public int getQtdPist() {
        return qtdPist;
    }

    public void setQtdPist(int qtdPist) {
        this.qtdPist = qtdPist;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public Integer getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(Integer qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

    public Integer getCargaMax() {
        return cargaMax;
    }

    public void setCargaMax(Integer cargaMax) {
        this.cargaMax = cargaMax;
    }

    public Integer getTara() {
        return tara;
    }

    public void setTara(Integer tara) {
        this.tara = tara;
    }
}