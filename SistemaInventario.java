/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana1_java;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author mauri
 */
public class SistemaInventario {
    static class Producto {
        String nombre;
        double precio;
        int cantidad;

        Producto(String nombre, double precio, int cantidad) {
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
        }

        @Override
        public String toString() {
            return String.format("%-20s | $%8.2f | %5d", nombre, precio, cantidad);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Producto> inventario = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE INVENTARIO ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Valor total del inventario");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            while (!scanner.hasNextInt()) { System.out.print("Número válido: "); scanner.next(); }
            opcion = scanner.nextInt(); scanner.nextLine(); // limpiar salto

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine().trim();
                    while (nombre.isEmpty()) { System.out.print("Nombre no vacío: "); nombre = scanner.nextLine().trim(); }

                    double precio = leerDoubleNoNegativo(scanner, "Precio: ");
                    int cantidad = leerEnteroNoNegativo(scanner, "Cantidad: ");

                    inventario.add(new Producto(nombre, precio, cantidad));
                    System.out.println("Producto registrado.");
                    break;

                case 2:
                    if (inventario.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        System.out.println(String.format("%-20s | %-9s | %-5s", "Nombre", "Precio", "Cant."));
                        System.out.println("-----------------------------------------------");
                        for (Producto p : inventario) System.out.println(p);
                    }
                    break;

                case 3:
                    double total = 0.0;
                    for (Producto p : inventario) total += p.precio * p.cantidad;
                    System.out.printf("Valor total del inventario: $%.2f%n", total);
                    break;

                case 4:
                    System.out.println("Saliendo del inventario...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
    }

    private static double leerDoubleNoNegativo(Scanner scanner, String etiqueta) {
        System.out.print(etiqueta);
        while (!scanner.hasNextDouble()) { System.out.print("Número válido: "); scanner.next(); }
        double v = scanner.nextDouble();
        while (v < 0) { System.out.print("Debe ser ≥ 0: "); while (!scanner.hasNextDouble()) { System.out.print("Número válido: "); scanner.next(); } v = scanner.nextDouble(); }
        return v;
    }

    private static int leerEnteroNoNegativo(Scanner scanner, String etiqueta) {
        System.out.print(etiqueta);
        while (!scanner.hasNextInt()) { System.out.print("Entero válido: "); scanner.next(); }
        int v = scanner.nextInt();
        while (v < 0) { System.out.print("Debe ser ≥ 0: "); while (!scanner.hasNextInt()) { System.out.print("Entero válido: "); scanner.next(); } v = scanner.nextInt(); }
        return v;
    }
    
}

