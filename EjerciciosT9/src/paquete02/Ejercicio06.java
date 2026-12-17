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
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] productos = {"Café tradicional", "Café francés", "Café alemán"};
        double[] precios = {1.5, 2.1, 2.3};

        int opcion;
        int tazas;
        double subtotal;
        double total = 0;
        String mensajeFinal = "El usuario ha comprado:\n\n";

        do {
            for (int i = 0; i < productos.length; i++) {
                System.out.printf("%d. %s - $%.2f\n", i + 1, productos[i],
                        precios[i]);
            }
            System.out.println("0. Finalizar compra");
            System.out.println("Seleccione una opción:");
            opcion = entrada.nextInt();

            while (opcion < 0 || opcion > productos.length) {
                System.out.println("Opción incorrecta. Ingrese otra opción:");
                opcion = entrada.nextInt();
            }

            if (opcion != 0) {
                System.out.println("Ingrese el número de tazas:");
                tazas = entrada.nextInt();

                while (tazas <= 0) {
                    System.out.println("Ingrese una cantidad mayor a cero:");
                    tazas = entrada.nextInt();
                }

                subtotal = precios[opcion - 1] * tazas;
                total = total + subtotal;

                mensajeFinal = String.format("%s%s (%d t), valor a cancelar $%.2f\n",
                        mensajeFinal, productos[opcion - 1], tazas, subtotal);
            }
        } while (opcion != 0);

        mensajeFinal = String.format("%s\nTotal a pagar: $%.2f\n",
                mensajeFinal, total);
        System.out.printf("%s", mensajeFinal);
    }

}