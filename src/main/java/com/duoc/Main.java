package com.duoc;

import com.duoc.grafica.EjecucionVentanas;

public class Main {
    public static void main(String[]args) {

        /* PRIMERA PARTE - METODOS
        //CalcularSuma.sumar(1,2);
        CalcularSuma.animo();
        CalcularSuma calcular = new CalcularSuma();
        calcular.sumar(2,3);
        calcular.restar(3,1);
        calcular.multiplicar(5,5);
        int resultado = calcular.multiplicar(5,6);
        System.out.println("Multi: " + calcular.multiplicar(5,5));
        System.out.println("Multi: " + resultado);
        */

        //=================llamadas swing======================//
        EjecucionVentanas ventana = new EjecucionVentanas();


        //ventana.ejecutarVentanaSimple();
        //ventana.ejecutarVentanaConPanel();
        //ventana.ejecutarVentanaConPanelyEvento();
        //ventana.ejecutarVentanaConPanelIgnacio();
        ventana.ejecutarVentanaConPanelMax();




    }
}
