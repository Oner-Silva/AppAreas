package com.example.appareas.modelo;

public class Rectangulo extends FiguraG {
    public Rectangulo(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public double calcularArea() {
        return ancho * altura;
    }
}