/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int cantidad;
        String marca;
        char inicial;
        String inicialDos;
        String mensajeFinal = "";

        System.out.println("Ingrese la cantidad de marcas:");
        cantidad = entrada.nextInt();

        while (cantidad <= 0) {
            System.out.println("Ingrese una cantidad mayor a cero:");
            cantidad = entrada.nextInt();
        }
        entrada.nextLine();

        String[] marcas = new String[cantidad];

        for (int i = 0; i < marcas.length; i++) {
            do {
                System.out.printf("Ingrese la marca %d:\n", i + 1);
                marca = entrada.nextLine().trim();

                while (marca.equals("")) {
                    System.out.println("Ingrese una marca, por favor:");
                    marca = entrada.nextLine().trim();
                }

                inicial = marca.charAt(0);
                inicialDos = String.valueOf(inicial).toUpperCase();

            } while (inicialDos.equals("A") || inicialDos.equals("C")
                    || inicialDos.equals("T"));

            marcas[i] = marca;
        }

        for (int i = 0; i < marcas.length; i++) {
            mensajeFinal = String.format("%sMarca %d: %s\n",
                    mensajeFinal, i + 1, marcas[i]);
        }

        System.out.printf("Marcas registradas:\n%s", mensajeFinal);
    }
}
