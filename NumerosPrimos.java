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
public class NumerosPrimos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar número al usuario
        System.out.print("Ingrese un numero entero positivo: ");
        int numero = scanner.nextInt();
        
        // Validar si el número es positivo
        if (numero <= 0) {
            System.out.println("Por favor, ingrese un número entero positivo mayor que 0.");
        } else {
            // Verificar si el número es primo
            boolean esPrimo = esNumeroPrimo(numero);
            
            // Mostrar resultado
            if (esPrimo) {
                System.out.println(numero + " es un numero primo.");
            } else {
                System.out.println(numero + " no es un numero primo.");
            }
        }
        
        scanner.close();
    }
    
    // Método para verificar si un número es primo
    public static boolean esNumeroPrimo(int numero) {
        // 1 no es primo por definición
        if (numero == 1) {
            return false;
        }
        
        // Verificar divisores desde 2 hasta la raíz cuadrada del número
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false; // Si es divisible, no es primo
            }
        }
        
        return true; // Si no tiene divisores, es primo
    }
    
}
