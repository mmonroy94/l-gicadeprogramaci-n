/*4.Hacer un programa que lea una la lista de números enteros, precedida del número total de enteros a leer.
El programa debe calcular el total de números pares, el total de números impares, y el promedio de todos los números. */

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        // Declaración de variables
        int totalNumbersToRead;
        int numberToAdd;
        int evenNumbersCount;
        int oddNumbersCount;
        int sumOfNumbers;
        float averageOfNumbers;
        int numbersRead;

        // Asignación de valores
        totalNumbersToRead = 0;
        evenNumbersCount = 0;
        oddNumbersCount = 0;
        sumOfNumbers = 0;
        averageOfNumbers = 0.0f;
        numbersRead = 0;

        // Entrada de datos
        Scanner input;
        input = new Scanner(System.in);

        // Se pide al usuario que ingrese la cantidad de números a leer validando que sean valores mayor a cero
        while (totalNumbersToRead <= 0) {
            System.out.print("Ingresa la cantidad de números enteros que deseas leer (Debe ser un valor mayor a 0): ");
            totalNumbersToRead = input.nextInt();
            if (totalNumbersToRead <= 0) {
                System.out.println("🔥 Error! el valor debe ser mayor a 0");
            }
        }
        // Se leen los números y se hace un conteo de pares e impares y también se realiza la sumatoria de todos los números para luego calcular el promedio de estos
        while (numbersRead < totalNumbersToRead) {
            System.out.print("Ingresa un número entero: ");
            numberToAdd = input.nextInt();
            sumOfNumbers += numberToAdd;
            if (numberToAdd % 2 == 0) {
                evenNumbersCount++;
            } else {
                oddNumbersCount++;
            }
            numbersRead++;
        }

        // Se calcula el promedio de todos los números ingresados
        averageOfNumbers = sumOfNumbers / totalNumbersToRead;

        // Se determinan los resultados a devolver. Total de pares, impares y promedio de todos los números que ingresó el usuario
        System.out.println("Total de números pares: " + evenNumbersCount);
        System.out.println("Total de números impares: " + oddNumbersCount);
        System.out.println("Promedio de todos los números agregados: " + averageOfNumbers);

        input.close();
    }
}
