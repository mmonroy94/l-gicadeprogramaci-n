/*
 * 6.	Diseñar un programa que lea la edad de 10 personas e indique cuántos son bebés de 0 a 3 años, 
 * cuántos son niños de 4 a 12 años, cuántos son adolescentes de 13 a 17 años y cuántos son adultos de 18 años o más. 
 * Validación de entrada: para la edad no se debe ingresar un valor negativo. La validación se debe hacer usando un ciclo while.
 */

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        // Declaración de variables
        int age;
        int babiesCount;
        int childrenCount;
        int teenagersCount;
        int adultsCount;
        int totalPeople;
        int analizedPeople;

        // Asignación de valores
        babiesCount = 0;
        childrenCount = 0;
        teenagersCount = 0;
        adultsCount = 0;
        totalPeople = 10;
        analizedPeople = 0;
        age = -1;

        // Entrada de datos
                Scanner input;
        input = new Scanner(System.in);

        // Se pide al usuario que ingrese la edad de 10 personas
        System.out.println("Porfavor ingresa la edad de 10 personas para clasificarlas de acuerdo a su edad");
        // Utilice una estructura while que me permita repetir el proceso 10 veces y también repetirlo en caso de que la edad ingresada sea negativa
        while (analizedPeople < totalPeople) {
            System.out.print("Ingresa la edad de la persona " + (analizedPeople + 1) + ": ");
            age = input.nextInt();
            while (age < 0) {
                System.out.print("Edad inválida. Por favor, ingresa una edad no negativa: ");
                age = input.nextInt();
            }
            // Luego de obtener todas las edades procedemos a clasificarlas
            if (age >= 0 && age <= 3) {
                babiesCount++;
            } else if (age >= 4 && age <= 12) {
                childrenCount++;
            } else if (age >= 13 && age <= 17) {
                teenagersCount++;
            } else {
                adultsCount++;
            }
            analizedPeople++;
        }

        // Determinamos los resultados a devolver por cada una de las clasificaciones
        System.out.println("Número de bebés (0-3 años): " + babiesCount);
        System.out.println("Número de niños (4-12 años): " + childrenCount);
        System.out.println("Número de adolescentes (13-17 años): " + teenagersCount);
        System.out.println("Número de adultos (18 años o más): " + adultsCount);


        input.close();

    }
}
