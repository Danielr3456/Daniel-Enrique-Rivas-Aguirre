/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana1_java;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author mauri
 */
public class AdivinadorNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rng = new Random();
        int secreto = rng.nextInt(100) + 1; // 1..100
        int intentos = 0;

        System.out.println("===ADIVINA EL NUMERO======");
        System.out.println("Un numero entre 1 y 100");

        while (true) {
            System.out.print("Tu intento: ");
            while (!scanner.hasNextInt()) { System.out.print("Ingresa un entero: "); scanner.next(); }
            int x = scanner.nextInt();
            intentos++;

            if (x == secreto) {
                System.out.println("¡Felicidades! Lo lograste en " + intentos + " intentos.");
                break;
            } else if (x > secreto) {
                System.out.println("Demasiado alto.");
            } else {
                System.out.println("Demasiado bajo.");
            }
        }
    }
    
}
