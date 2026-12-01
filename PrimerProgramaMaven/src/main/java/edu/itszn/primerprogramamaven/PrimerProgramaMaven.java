package edu.itszn.primerprogramamaven;

import java.util.Arrays;

/**
 * Clase main que manda llamar todas las funciones de {@link Calculos}.
 */
public class PrimerProgramaMaven {

    public static void main(String[] args) {
        Calculos calculos = new Calculos();
        double[] numeros = {2, -3, -4, 5, 9.5};

        System.out.println("Arreglo:            " + Arrays.toString(numeros));
        System.out.println("Sumatoria:          " + calculos.sumatoria(numeros));
        System.out.println("Promedio:           " + calculos.promedio(numeros));
        System.out.println("Exceden el limite 3: " + calculos.excedenLimite(numeros, 3));
        System.out.println("Invertido:          " + Arrays.toString(calculos.invertir(numeros)));
        System.out.println("Valores absolutos:  " + Arrays.toString(calculos.absolutos(numeros)));
    }
}
