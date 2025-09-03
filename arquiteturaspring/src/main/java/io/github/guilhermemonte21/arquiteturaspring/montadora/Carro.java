package io.github.guilhermemonte21.arquiteturaspring.montadora;

import java.awt.*;

public class Carro {
    private String Modelo;
    private Color cor;
    private Motor motor;
    private Montadora montadora;

    public Carro(Motor motor) {
        this.motor = motor;
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor) {
        this.cor = cor;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String modelo) {
        Modelo = modelo;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }

    public CarroStatus darIgnição(Chave chave) {
        if (chave.getMontadora() != this.montadora) {
            return new CarroStatus("Não é possivel iniciar o carro com essa chave");
        }
        return new CarroStatus("Carro ligado");
    }
}
