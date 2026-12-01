package com.example.appareas.modelo;

public class FiguraG {
    protected double altura;
    protected double ancho;

    public FiguraG(double ancho, double altura) {
        this.ancho = ancho;
        this.altura = altura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public double calcularArea() {
        return 0.0;
    }
}