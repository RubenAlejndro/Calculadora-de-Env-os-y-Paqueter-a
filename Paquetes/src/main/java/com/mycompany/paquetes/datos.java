
package com.mycompany.paquetes;

public class datos {

    private double peso;
    private double largo;
    private double ancho;
    private double alto;
    private double distancia;

    public datos() {}

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero");
        }
        this.peso = peso;
    }

    public void setLargo(double largo) {
        if (largo <= 0) {
            throw new IllegalArgumentException("El largo debe ser mayor que cero");
        }
        this.largo = largo;
    }

    public void setAncho(double ancho) {
        if (ancho <= 0) {
            throw new IllegalArgumentException("El ancho debe ser mayor que cero");
        }
        this.ancho = ancho;
    }

    public void setAlto(double alto) {
        if (alto <= 0) {
            throw new IllegalArgumentException("El alto debe ser mayor que cero");
        }
        this.alto = alto;
    }

    public void setDistancia(double distancia) {
        if (distancia <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor que cero");
        }
        this.distancia = distancia;
    }

    public double getPeso() {
        return peso;
    }

    public double getLargo() {
        return largo;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }

    public double getDistancia() {
        return distancia;
    }
}
