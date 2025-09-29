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
public class CajeroAutomatico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
    double saldo = 100.00;
    int opcion;
    
    do {
        System.out.println("=====CAJERO AUTOMATICO=====");
        System.out.println("1. Consultar Saldo");
        System.out.println("2. Depositar Dinero");
        System.out.println("3. Retirar Dinero");
        System.out.println("4. Salir");
        System.out.println("Ingrese la opcion: ");
        opcion = scanner.nextInt();
    
        switch(opcion) {
            case 1:
                System.out.printf("Su saldo actual es de: $%.2f%n", saldo);
                break;
            case 2:
                System.out.println("Ingrese la cantidad a depositar: $");
                double deposito = scanner.nextDouble();
                if(deposito > 0) {
                    saldo += deposito;
                    System.out.printf("Se ha depositado correctamente, el nuevo saldo es: $%.2f%n",saldo);
                }
                else {
                    System.out.println("Ha ocurrido un error, el monto tiene que ser mayor que 0");
                }
                break;
            case 3:
                System.out.println("Ingrese la cantidad a retirar: $");
                double retiro = scanner.nextDouble();
                if(retiro <= saldo && retiro > 0){
                    saldo -= retiro;
                    System.out.printf("Se ha retirado con exito, el nuevo saldo es de: $%.2f%n", saldo);
                }
                else if (retiro <= 0){
                    System.out.println("Ha ocurrido un error, el monto tiene que ser mayor que 0");
                }
                else {
                    System.out.println("Ha ocurrido un error, no tienes suficiente saldo");
                }
                break;
            case 4:
                System.out.println("Saliendo del cajero...");
                break;
                
        }
    }while (opcion !=4);
    scanner.close();
    }
    
}
