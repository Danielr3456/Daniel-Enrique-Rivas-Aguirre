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
public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num;
        do {
            System.out.println("Factorial");
            System.out.print("Ingresa un entero positivo: ");
            while (!scanner.hasNextInt()) { System.out.print("Entero válido: "); scanner.next(); }
            num = scanner.nextInt();
        } while (num < 0);

        long fact = 1L;
        for (int i = 2; i <= num; i++) fact *= i;

        System.out.println(num + "! = " + fact);
        if (num > 20) {
            System.out.println("Advertencia: para num > 20 este método tendría overflow en long.");
        }
    }
    
}
