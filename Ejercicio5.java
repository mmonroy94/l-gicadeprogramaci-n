/*
 * 5.Escribir un programa que valide la contraseña que ingresa un usuario, tenga en cuenta que la contraseña correcta es “Logica2021”. 
 * El usuario solo tiene 3 intentos para escribir la contraseña correcta, si excede el número máximo de intentos, 
 * debe mostrar el mensaje "Usted ha excedido el número máximo de intentos. ¡Por favor, intente más tarde!" 
 * y se debe terminar el programa. Cuando el usuario ingrese la contraseña correcta, se debe imprimir el mensaje 
 * “¡Felicitaciones! Lograste ingresar.” y luego se termina el programa.
 */

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        // Declaración de variables
        String dbPassword;
        String userInputPassword;
        int maxAttempts;
        int attemptsMade;
        boolean successfulLogin;

        // Asignación de valores
        dbPassword = "Logica2021";
        maxAttempts = 3;
        attemptsMade = 0;
        successfulLogin = false;

        // Entrada de datos
        Scanner input;
        input = new Scanner(System.in);

        // Se le pide al usuario que ingrese la contraseña de su cuenta y se le informa en todo momento la cantidad de intentos restantes en caso de fallar
        System.out.println("Porfavor ingresa tu contraseña. Recuerda que tienes un máximo de " + maxAttempts + " intentos");
        
        // Se pide al usuario que ingrese la contraseña hasta que esta sea correcta o se alcance el número máximo de intentos
        while (attemptsMade < maxAttempts && !successfulLogin) {
            System.out.print("Ingresa la contraseña: ");
            userInputPassword = input.nextLine();
            attemptsMade++;
            if (userInputPassword.equals(dbPassword)) {
                successfulLogin = true;
                System.out.println("Inicio de sesión completado exitosamente!");
            } else {
                if (attemptsMade < maxAttempts) {
                    System.out.println("Contraseña incorrecta, puedes intentarlo de nuevo. Te quedan " + (maxAttempts - attemptsMade) + " intentos mas");
                } else {
                    System.out.println("Haz excedido el número máximo de intentos. Por favor, intenta de nuevo más tarde!");
                }
            }
        }

        input.close();
    }
}
