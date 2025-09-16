package com.duoc.gestioninventario.util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ValidadorEntrada {
    
    public static int leerEntero(Scanner scanner, String mensaje ) {
        int valor; 
        while (true) {
            try {
                System.out.println(mensaje);
                valor = scanner.nextInt();
                scanner.nextLine();
                return valor; 
            } catch (InputMismatchException e) {
                System.out.println("\nEntrada invalida. Debe ingresar un numero entero.");
                scanner.nextLine(); 
            }
        }
    }
    
    public static double leerDouble(Scanner scanner, String mensaje) {
        double valor; 
        while (true) {
            try {
                System.out.println(mensaje);
                valor = scanner.nextDouble(); 
                scanner.nextLine(); 
                return valor; 
            } catch (InputMismatchException e) {
                System.out.println("\nEntrada invalida. Debe ingresar un nimero valido.");
                scanner.nextLine(); 
            }
        }
    }
}
