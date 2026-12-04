
package com.mycompany.ejercicio_4;

public class Datos {

    private double distancia;
    private double rendimiento;
    private double precio;
    private double porcentaje;

    public Datos(double distancia, double rendimiento,
                 double precio, double porcentaje) {

        this.distancia = distancia;
        this.rendimiento = rendimiento;
        this.precio = precio;
        this.porcentaje = porcentaje;
    }

    public boolean validar() {

        return Double.isFinite(distancia)
                && Double.isFinite(rendimiento)
                && Double.isFinite(precio)
                && Double.isFinite(porcentaje)
                && distancia >= 0
                && rendimiento > 0
                && precio > 0
                && porcentaje >= 0;
    }

    public double calcularLitros() {
        return distancia / rendimiento;
    }

    public double calcularCosto() {
        return calcularLitros() * precio;
    }

    public double calcularGanancia() {
        return calcularCosto() * porcentaje / 100;
    }

    public double calcularTotal() {
        return calcularCosto() + calcularGanancia();
    }
}
