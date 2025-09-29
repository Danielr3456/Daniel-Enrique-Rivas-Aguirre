/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana1_java;
import java.util.Scanner;
/**
 *
 * @author mauri
 */
public class Promedios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N;
        do {
            System.out.println("===========PROMEDIO NOTAS==========");
            System.out.print("Ingrese los estudiantes evaluados: ");
            while (!scanner.hasNextInt()) { 
                System.out.print("Entero válido: "); 
                scanner.next(); 
            }
            N = scanner.nextInt();
        } while (N < 1);

        double suma = 0.0;
        double max = Double.NEGATIVE_INFINITY;
        double min = Double.POSITIVE_INFINITY;

        for (int i = 1; i <= N; i++) {
            double nota;
            do {
                System.out.print("Nota del estudiante " + i + ": ");
                while (!scanner.hasNextDouble()) { 
                    System.out.print("Número válido: "); 
                    scanner.next(); 
                }
                nota = scanner.nextDouble();
                if (nota < 0 || nota > 10) {
                    System.out.println("Error: la nota debe estar entre 0 y 10.");
                }
            } while (nota < 0 || nota > 10);

            suma += nota;
            if (nota > max) max = nota;
            if (nota < min) min = nota;
        }

        double promedio = suma / N;
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.printf("Nota mas alta: %.2f%n", max);
        System.out.printf("Nota mas baja: %.2f%n", min);
    }
    
}
