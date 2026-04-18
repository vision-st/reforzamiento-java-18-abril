package com.duoc.metodos;

public class CalcularSuma {

    public static void animo(){
        System.out.println("Eres la mejor");
    }

    public void sumar(int numero1, int numero2){
        int resultado = numero1 +numero2;
        System.out.println("SUMA: " + resultado);
    }

    public void restar(int numero1, int numero2){
        int resultado = numero1 - numero2;
        System.out.println("RESTA: " + resultado);
    }

    private int multiplicarSecreto(int numero1, int numero2){
        String secreto = "El secreto de la vida es comer lentejas";
        int resultado = numero1 * numero2;
        return resultado;
    }

    public int multiplicar(int a, int b){
        return multiplicarSecreto(6,6);
    }

}
