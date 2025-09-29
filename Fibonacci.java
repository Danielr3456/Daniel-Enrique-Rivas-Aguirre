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
public class Fibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num;
        do {
            System.out.println("Secuencia de Fibonacci.");
            System.out.print("Ingresa los terminos de Fibonacci que deseas conocer(n ≥ 1): ");
            while (!scanner.hasNextInt()) { System.out.print("Entero válido: "); scanner.next(); }
            num = scanner.nextInt();
        } while (num < 1);

        long a = 0, b = 1;
        for (int i = 1; i <= num; i++) {
            System.out.print(a + (i < num ? ", " : "\n"));
            long next = a + b;
            a = b;
            b = next;
        }
    }
    
}
