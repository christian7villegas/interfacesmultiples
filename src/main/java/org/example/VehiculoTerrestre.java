package org.example;

/*
 *	Autor: Christian Villegas
 *	Fecha: 26/10/2025
 *	Versión: 1.0
 *	Descripción: Clase VehiculoTerrestre que hereda de Vehiculo e implementa Motor.
 *	Añade atributos como cantidad de llantas y uso del vehículo (militar o civil).
 */

public class VehiculoTerrestre extends Vehiculo implements Motor {

    private int cantidadLlantas;
    private String uso; // "militar" o "civil"

    public VehiculoTerrestre(int velocidadActual, int velocidadMaxima, int cantidadLlantas, String uso) {
        super(velocidadActual, velocidadMaxima);
        this.cantidadLlantas = cantidadLlantas;
        this.uso = uso;
    }

    @Override
    public void acelerar(int velocidad) {
        int nuevaVelocidad = velocidadActual + velocidad;
        if (nuevaVelocidad > velocidadMaxima) {
            System.out.println("No se puede superar la velocidad máxima.");
        } else {
            velocidadActual = nuevaVelocidad;
            System.out.println("Vehículo acelerado a: " + velocidadActual + " km/h");
        }
    }

    @Override
    public void frenar(int velocidad) {
        int nuevaVelocidad = velocidadActual - velocidad;
        if (nuevaVelocidad < 0) {
            System.out.println("La velocidad no puede ser negativa.");
        } else {
            velocidadActual = nuevaVelocidad;
            System.out.println("Vehículo frenado a: " + velocidadActual + " km/h");
        }
    }

    @Override
    public int calcularRevolucionesMotor(int fuerza, int radio) {
        return fuerza * radio;
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Cantidad de llantas: " + cantidadLlantas);
        System.out.println("Uso del vehículo: " + uso);
    }
}


