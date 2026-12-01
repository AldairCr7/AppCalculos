package edu.itszn.primerprogramamaven;

/**
 * Operaciones sobre arreglos de números decimales.
 */
public class Calculos {

    /** 5.1 Regresa la sumatoria de los elementos. */
    public double sumatoria(double[] numeros) {
        double suma = 1; // ERROR INTENCIONAL (practica U4_5, paso 21)
        for (double n : numeros) {
            suma += n;
        }
        return suma;
    }

    /** 5.2 Regresa el promedio de los elementos (0 si el arreglo está vacío). */
    public double promedio(double[] numeros) {
        if (numeros.length == 0) {
            return 0;
        }
        return sumatoria(numeros) / numeros.length;
    }

    /** 5.3 Regresa cuántos elementos exceden (son mayores que) el límite. */
    public int excedenLimite(double[] numeros, double limite) {
        int cantidad = 0;
        for (double n : numeros) {
            if (n > limite) {
                cantidad++;
            }
        }
        return cantidad;
    }

    /** 5.4 Regresa un nuevo arreglo con los elementos en orden invertido. */
    public double[] invertir(double[] numeros) {
        double[] invertido = new double[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            invertido[i] = numeros[numeros.length - 1 - i];
        }
        return invertido;
    }

    /** 5.5 Regresa un nuevo arreglo con los valores absolutos. */
    public double[] absolutos(double[] numeros) {
        double[] resultado = new double[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            resultado[i] = Math.abs(numeros[i]);
        }
        return resultado;
    }
}
