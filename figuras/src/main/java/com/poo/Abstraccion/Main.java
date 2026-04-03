package com.poo.Abstraccion;

import com.poo.Abstraccion.Figura;
import com.poo.Abstraccion.circulo;
import com.poo.Abstraccion.Rectangulo;

public class Main {

    public static void main(String[] args) {
       Figura circulo = new circulo("Circulo", 5);
       Figura Rectangulo = new Rectangulo("Rectangulo", 4, 6);
        circulo.MostrarInformacion();
        Rectangulo.MostrarInformacion();

    }

}