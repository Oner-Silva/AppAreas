package com.example.appareas.modelo;

public class Cuadrado extends FiguraG {
    public Cuadrado(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public double calcularArea() {
        if (ancho == altura) {
            return ancho * altura;
        } else {
            return -1;
        }
    }
}