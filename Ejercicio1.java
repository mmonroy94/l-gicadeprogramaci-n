// 1. Hacer un programa que lea una calificación (0 a 10) en una variable real, y diseñar un programa que escriba el siguiente resultado: 
// Menor que 0 a mayor que 10 Error en la calificación
// 0 a < 5.0 Suspenso
// 5.0 a < 6.5 Aprobado
// 6.5 a < 8.5 Notable
// 8.5 a < 10 Sobresaliente
// 10 Matrícula de honor

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        // Declaración de variables
        float grade;
        boolean flag;

        // Asignación de valores
        flag = true;

        // Entrada de datos
        Scanner input;
        input = new Scanner(System.in);

        // Aplico una estructura while con el fin de que cuando haya un error en la calificación se vuelva a pedir 
        // la calificación hasta que esta este dentro del rango correcto, se ejecute reasigne el valor de la flag a false y se genere el resultado
        while (flag) {
            // Se pide al usuario que ingrese la calificación hasta que esta sea correcta
            System.out.print("Ingresa la calificación - El valor debe ser entre 0 y 10: ");
            // Asigna a grade el valor ingresado por el usuario
            grade = input.nextFloat();

            if (grade < 0 || grade > 10) {
                System.out.println("🔥 Error en la calificación. Recuerda que debe ser un valor entre 0 y 10");
            } else {
                // Se determinan los resultados a renderizar
                if (grade < 5.0) {
                    System.out.println("Suspenso 😕");
                } else if (grade < 6.5) {
                    System.out.println("Aprobado 🙂");
                } else if (grade < 8.5) {
                    System.out.println("Notable 😊");
                } else if (grade < 10) {
                    System.out.println("Sobresaliente 😁");
                } else {
                    System.out.println("Matrícula de honor 🤩");
                }
                flag = false;
            }
        }
        input.close();
    }
}