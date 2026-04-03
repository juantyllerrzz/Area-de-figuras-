package com.poo.Abstraccion;

public class Rectangulo extends Figura{

    private double Base;
    private double Altura;


    public Rectangulo(String Nombre,double Base, double Altura){
        super(Nombre);
        this.Altura = Altura;
        this.Base = Base;
    } 

     @Override 
    public  double CalcularArea() {
        return Base * Altura; 
    }
    
}
