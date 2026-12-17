/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] ventas = new int[5];
        String[] dias = new String[5];
        String mensajeFinal = "";

        dias[0] = "Lunes";
        dias[1] = "Martes";
        dias[2] = "Miércoles";
        dias[3] = "Jueves";
        dias[4] = "Viernes";

        for (int i = 0; i < ventas.length; i++) {
            System.out.printf("Ingrese las ventas del día %s:\n", dias[i]);
            ventas[i] = entrada.nextInt();

            while (ventas[i] < 0) {
                System.out.println("Ingrese un valor mayor o igual a cero:");
                ventas[i] = entrada.nextInt();
            }
        }

        for (int i = 0; i < dias.length; i++) {
            mensajeFinal = String.format("%s- %s $%d\n",
                    mensajeFinal, dias[i], ventas[i]);
        }

        System.out.printf("%s", mensajeFinal);
    }

}
