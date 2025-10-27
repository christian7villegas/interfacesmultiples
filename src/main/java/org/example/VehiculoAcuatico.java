package org.example;

/*
 *	Autor: Christian Villegas
 *	Fecha: 26/10/2025
 *	Versión: 1.0
 *	Descripción: Clase VehiculoAcuatico que hereda de Vehiculo e implementa Motor y Vela.
 *	Añade atributos como tipo (superficie o submarino) y capacidad de pasajeros.
 */

public class VehiculoAcuatico extends Vehiculo implements Motor, Vela {

    private String tipo; // "superficie" o "submarino"
    private int capacidadPasajeros;

    public VehiculoAcuatico(int velocidadActual, int velocidadMaxima, String tipo, int capacidadPasajeros) {
        super(velocidadActual, velocidadMaxima);
        this.tipo = tipo;
        this.capacidadPasajeros = capacidadPasajeros;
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
    public void recomendarVelocidad(int velocidadViento) {
        if (velocidadViento > 80 || velocidadViento < 0) {
            velocidadActual = 0;
            System.out.println("Se recomienda no salir a navegar.");
            System.out.println("Velocidad actualizada a 0 km/h.");
        } else {
            System.out.println("Condiciones de viento aceptables para navegar.");
        }
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Capacidad de pasajeros: " + capacidadPasajeros);
        System.out.println("Tipo de vehículo acuático: " + tipo);
    }
}
