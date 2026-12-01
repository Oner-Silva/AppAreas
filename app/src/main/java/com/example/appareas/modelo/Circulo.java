package com.example.appareas.modelo;

public class Circulo extends FiguraG {
    public Circulo(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public double calcularArea() {
        if (ancho == altura) {
            double radio = ancho / 2.0;
            return Math.PI * Math.pow(radio, 2);
        } else {
            return -1;
        }
    }
}