
/*
 * 2.Diseñe un programa que permita calcular la nota que un estudiante debe obtener en el tercer corte para aprobar el curso de Lógica de Programación II. 
 * El programa debe solicitar al usuario las notas de los dos primeros cortes. Debe tener en cuenta que los porcentajes de cada corte son 35%, 35% y 30%, respectivamente. Adicionalmente, el programa debe imprimir los siguientes mensajes de acuerdo con la situación:
•	“Felicitaciones! Aprobaste el curso con los dos primeros cortes”
•	“Ya no hay posibilidad que apruebes el curso.  Debes estudiar mejor para el próximo semestre”

Validación de entradas: El usuario debe ingresar valores entre 0.0 y 5.0 para las notas de los dos primeros cortes. La validación se debe hacer usando un ciclo while.
 */

import java.util.Locale;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        // Declaración de variables
        float firstGrade;
        float secondGrade;
        float requiredThirdGrade;
        float minimunGradeValue;
        float maximunGradeValue;
        float firstGradePercentage;
        float secondGradePercentage;
        float thirdGradePercentage;
        float firstPeriodTotal;
        float secondPeriodTotal;
        float minimunGradeToApprove;

        // Asignación de valores
        firstGrade = -1;
        secondGrade = -1;
        minimunGradeValue = 0.0f;
        maximunGradeValue = 5.0f;
        firstGradePercentage = 0.35f;
        secondGradePercentage = 0.35f;
        thirdGradePercentage = 0.30f;
        minimunGradeToApprove = 3.0f;

        // Entrada de datos
        Scanner input;
        input = new Scanner(System.in);
        // Incluí esta linea ya que en mis primeras pruebas ingresaba los decimales con
        // punto y se rompia por completo la ejecusión
        // del programa. asi que encontre que la propiedad useLocale me permitiria
        // habilitar que la persona escriba el decimal
        // con punto sin romper.
        input.useLocale(Locale.US);

        // Se pide al usuario que ingrese sus calificaciones de los primeros dos cortes
        // hasta que estas sean validas porque pertenecen al rango previamente
        // establecido
        while (firstGrade < minimunGradeValue || firstGrade > maximunGradeValue) {
            System.out.print("Ingresa tu calificación del primer corte (Debe ser un valor entre 0.0 y 5.0): ");
            firstGrade = input.nextFloat();
            if (firstGrade < 0 || firstGrade > 5) {
                System.out.println("🔥 Error: la nota debe estar entre 0.0 y 5.0");
            }
        }

        while (secondGrade < minimunGradeValue || secondGrade > maximunGradeValue) {
            System.out.print("Ingresa tu calificación del segundo corte (Debe ser un valor entre 0.0 y 5.0): ");
            secondGrade = input.nextFloat();
            if (secondGrade < minimunGradeValue || secondGrade > maximunGradeValue) {
                System.out.println("🔥 Error: la nota debe estar entre 0.0 y 5.0");
            }
        }

        // Se calcula el total de la primera y segunda nota con respecto al porcentaje
        // que tienen sobre el total de la nota del curso
        firstPeriodTotal = (firstGrade * firstGradePercentage);
        secondPeriodTotal = (secondGrade * secondGradePercentage);
        // Calculo de nota requerida en el tercer corte para aprobar el curso
        requiredThirdGrade = (minimunGradeToApprove - ((firstPeriodTotal) + (secondPeriodTotal)))
                / thirdGradePercentage;
        // Acorde al valor de la tercera nota requerida mostramos el mensaje
        // correspondiente
        if (requiredThirdGrade <= 0) {
            System.out.println("¡Felicitaciones! Aprobaste el curso con los dos primeros cortes 😁");
        } else if (requiredThirdGrade > 5.0) {
            System.out.println(
                    "Ya no hay posibilidad que apruebes el curso. Debes estudiar mejor para el próximo semestre 😕");
        } else {
            System.out.println("Debes sacar mínimo " + String.format("%.2f", requiredThirdGrade) + " en el tercer corte para aprobar el curso 😊");
        }

        input.close();
    }
}
