package com.poo.Abstraccion;

public abstract class Figura {

    protected String Nombre;

    public Figura(String Nombre){
        this.Nombre = Nombre;
    }

    public String getNombre() {
        return Nombre;
    }

    public abstract double CalcularArea();

    public void MostrarInformacion() {

        System.out.println("Nombre de la figura: " + Nombre);
        System.out.println("El area de la figura es: " + CalcularArea());

    }

}