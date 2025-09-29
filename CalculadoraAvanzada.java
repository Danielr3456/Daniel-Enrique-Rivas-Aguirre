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
public class CalculadoraAvanzada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int opcion;
    
    do {
        System.out.println("    ");
        System.out.println("=====CALCULADORA AVANZADA=====");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.println("5. Potencia");
        System.out.println("6. Raiz cuadrada");
        System.out.println("7. Salir");
        System.out.print("Ingrese la opcion: ");
        opcion = scanner.nextInt();
        
        System.out.println("Ingrese el primer numero: ");
        double num1 = scanner.nextDouble();
        System.out.println("Ingrese el segundo numero: ");
        double num2 = scanner.nextDouble();
    
        switch(opcion) {
            case 1:
                double suma = num1+num2;
                System.out.printf("La suma de los 2 numeros es: %f%n",suma);
                break;
            case 2:
                double resta = num1 - num2;
                System.out.printf("La resta de los 2 numeros es: %f%n",resta);
                break;
            case 3:
                double multi = num1 * num2;
                System.out.printf("La multiplicacion de los 2 numeros es: %f%n",multi);
                break;
            case 4:
                if(num2 != 0) {
                    double div = num1 / num2;
                    System.out.printf("La division de los 2 numeros es: %f%n",div);
                }
                else {
                    System.out.println("Error en la operacion, No se puede dividir entre 0");
                }
                break;
            case 5:
                double potencia = Math.pow(num1,num2);
                System.out.printf("La potencia de %.2f elevada a %.2f es: %.2f%n", num1, num2, potencia);
                break;
            case 6:
                double raiz = Math.sqrt(num1);
                System.out.printf("La raiz cuadrada de %.2f es: %.2f%n", num1, raiz);
                break;
            case 7:
                System.out.println("Saliendo de la calculadora...");
                break;
                
        }
    }while (opcion !=7);
    scanner.close();
    }
    
}
