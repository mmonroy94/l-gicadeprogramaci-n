/*
 * 3.	Diseñe un programa que calcule la puntuación de una competencia de danza. 
 * Hay cuatro jueces que califican a los bailarines en el intervalo de 0 a 10, y la puntuación total es el promedio 
 * de las tres puntuaciones más altas (se excluye la puntuación mínima). Su programa debe producir un mensaje de error, 
 * en lugar del promedio, si alguna de las puntuaciones no está en el intervalo correcto. El resultado se debe mostrar 
 * con un mensaje apropiado, y el mensaje de error debe indicar la puntuación que no fue válida.
 */

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        // Declaración de variables
        int judge1Score;
        int judge2Score;
        int judge3Score;
        int judge4Score;
        int minIntervalScore;
        int maxIntervalScore;
        int minJudgeScore;
        float averageOfTopThreeScores;

        // Asignación de valores
        judge1Score = -1;
        judge2Score = -1;
        judge3Score = -1;
        judge4Score = -1;
        minIntervalScore = 0;
        maxIntervalScore = 10;

        // Entrada de datos
        Scanner input;
        input = new Scanner(System.in);

        // Se piden las puntuaciones de cada juez hasta que todas sean validas, es decir que estan dentro del rango de 0 a 10
        while (judge1Score < 0 || judge1Score > 10) {
            System.out.print("Ingresa la puntuación del juez 1 (Debe ser un valor entre 0 y 10): ");
            judge1Score = input.nextInt();
            if (judge1Score < 0 || judge1Score > 10) {
                System.out.println("🔥 Error: la puntuación del juez 1 debe estar entre 0 y 10");
            }
        }

        while (judge2Score < 0 || judge2Score > 10) {
            System.out.print("Ingresa la puntuación del juez 2 (Debe ser un valor entre 0 y 10): ");
            judge2Score = input.nextInt();
            if (judge2Score < 0 || judge2Score > 10) {
                System.out.println("🔥 Error: la puntuación del juez 2 debe estar entre 0 y 10");
            }
        }

        while (judge3Score < 0 || judge3Score > 10) {
            System.out.print("Ingresa la puntuación del juez 3 (Debe ser un valor entre 0 y 10): ");
            judge3Score = input.nextInt();
            if (judge3Score < 0 || judge3Score > 10) {
                System.out.println("🔥 Error: la puntuación del juez 3 debe estar entre 0 y 10");
            }
        }

        while (judge4Score < 0 || judge4Score > 10) {
            System.out.print("Ingresa la puntuación del juez 4 (Debe ser un valor entre 0 y 10): ");
            judge4Score = input.nextInt();
            if (judge4Score < 0 || judge4Score > 10) {
                System.out.println("🔥 Error: la puntuación del juez 4 debe estar entre 0 y 10");
            }
        }

        // Se determinaa cual es la puntuación minima con el fin de excluirla en el calculo del promedio
        minJudgeScore = Math.min(Math.min(judge1Score, judge2Score), Math.min(judge3Score, judge4Score));
        // Se calcula el promedio que dará la puntuación final unicamente teniendo en cuenta las tres puntuaciones mas altas
        if (minJudgeScore == judge1Score) {
            averageOfTopThreeScores = (judge2Score + judge3Score + judge4Score) / 3.0f;
        } else if (minJudgeScore == judge2Score) {
            averageOfTopThreeScores = (judge1Score + judge3Score + judge4Score) / 3.0f;
        } else if (minJudgeScore == judge3Score) {
            averageOfTopThreeScores = (judge1Score + judge2Score + judge4Score) / 3.0f;
        } else {
            averageOfTopThreeScores = (judge1Score + judge2Score + judge3Score) / 3.0f;
        }
        // Se renderiza el resultado con la puntuación final teniendo en cuenta una cifra decimal
        System.out.printf("Puntuación final: %.1f%n", averageOfTopThreeScores);
        
        input.close();
    }
}