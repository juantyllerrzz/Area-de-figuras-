package com.poo.Abstraccion;

public class circulo extends Figura {

    private double radio;

    public circulo(String Nombre, double radio) {
        super(Nombre);
        this.radio = radio;
    }

    @Override 
    public double CalcularArea(){
        return Math.PI * Math.pow(radio, 2);


    }

}
