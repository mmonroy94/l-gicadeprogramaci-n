/*
 * 7.Design and write a program that uses nested loops to collect data and calculate the average rainfall over a period of years. 
 * The program should ask for the number of yearsOK. 
 * The outer loop will iterate four times (once for each trimester - Trimester 1: January, February, March, Trimester 2: April, May, June, 
 * Trimester 3: July, August, September, and Trimester 4: October, November, December). 
 * The inner loop will iterate once for each year (n years, n is determined by the user). 
 * Each iteration of the inner loop will ask the user for the inches of rainfall for that trimester in a period of n years. 
After all iterations, the program should display the average rainfall per trimester, 
and the average rainfall for the entire period (year * trimester).
Use the following data set to test your program.
    trimester 1 - year 1: 2.5, year 2: 1.4, year 3 : 2.3, year 4: 1.9
    trimester 2 - year 1: 5.6, year 2: 3.2, year 3 : 4.9, year 4: 4.4
    trimester 3 - year 1: 4.7, year 2: 3..5, year 3 : 2.7, year 4: 3.6
    trimester 4 - year 1: 3.4, year 2: 2.0, year 3 : 5.9, year 4: 3.3
 */

import java.util.Locale;
import java.util.Scanner;

public record Ejercicio7() {
    public static void main(String[] args) {
        // Declaracion de variables
        int years;
        int totalTrimesters;
        double rainfallInchesPerTrimester;
        double totalAverageRainfall = 0;

        // Asignación de valores
        years = 4;
        totalTrimesters = 4;
        rainfallInchesPerTrimester = 0;
        totalAverageRainfall = 0;

        // Entrada de datos
        Scanner input;
        input = new Scanner(System.in);        
        input.useLocale(Locale.US);

        // Se le solicita al usuario el número de años en los que analizaremos el comportamiento de la lluvia
        System.out.print("Por favor ingresa el número de años a analizar: ");
        years = input.nextInt();
        // Utilizamos una estructura while con el fin de validar que el número de años sea positivo y de no serlo volver a pedir el dato al usuario.
        while (years <= 0) {
            System.out.print("Número inválido. Por favor, ingresa un número positivo de años: ");
            years = input.nextInt();
        }

        //Utilizamos dos estructuras for anidadas para solicitar al usuario la cantidad de lluvia en pulgadas por cada trimestre 
        // de cada año y asi poder calcular el promedio de lluvia por trimestre y finalmente el promedio total de lluvia del total 
        //de periodos de años.
        for (int trimester = 1; trimester <= totalTrimesters; trimester++) {
            double totalRainfallThisTrimester = 0;
            for (int year = 1; year <= years; year++) {
                System.out.print("Ingresa las pulgadas de lluvia para el trimestre " + trimester + " del año " + year + ": ");
                rainfallInchesPerTrimester = input.nextDouble();
                while (rainfallInchesPerTrimester < 0) {
                    System.out.print("Cantidad inválida. Por favor, ingresa una cantidad no negativa de pulgadas de lluvia: ");
                    rainfallInchesPerTrimester = input.nextDouble();
                }
                totalRainfallThisTrimester += rainfallInchesPerTrimester;
            }
            double averageRainfallThisTrimester = totalRainfallThisTrimester / years;
            totalAverageRainfall += totalRainfallThisTrimester;
            System.out.printf("El promedio de lluvia para el trimestre %d es: %.2f pulgadas%n", trimester, averageRainfallThisTrimester);
        }
        double overallAverageRainfall = totalAverageRainfall / (years * totalTrimesters);
        System.out.printf("El promedio total de lluvia para el período de %d años es: %.2f pulgadas%n", years, overallAverageRainfall);


        input.close();
    }
}
