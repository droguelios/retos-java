package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var readkeyboard = new Scanner(System.in);

        String name;
        int edad ;
        int opcion;
        double promedio;

        do {
            System.out.println("============Bienvenido a Riwi academy============");
            System.out.println("1. agregar coder");
            System.out.println("2. ver los coders");
            System.out.println("0. para salir");
            try {
                System.out.print("selecciona una opcion: ");
                opcion = readkeyboard.nextInt();

            }catch (InputMismatchException e){
                System.out.println("coloca un numero imbecil");
                readkeyboard.next();
                opcion=-1;
            }

            switch (opcion){
                case 1 -> {
                    System.out.print("nombre el coder?: ");
                    name = readkeyboard.next();
                    System.out.print("su edad cual es?: ");
                    edad= readkeyboard.nextInt();
                    System.out.print("cual es su promedio?: ");
                    promedio = readkeyboard.nextDouble();

                    if (edad >= 18){
                        System.out.println("el coder es mayor de edad");

                    } else {
                        System.out.println("el couder es menor de edad");
                    }
                    if (promedio >= 3.50){
                        System.out.println("el coder tiene buen promedio");
                    }else {
                        System.out.println("el coder tiene un mal promedio");
                    }
                    System.out.println(" nombre: "+ name + " edad: "+ edad + " promedio: "+ promedio);
                }


                case 2 -> System.out.println("mostrando todos los coders");

                default -> System.out.println("opcion invalida");
            }

        }while (opcion != 0);
        readkeyboard.close();
    }
}