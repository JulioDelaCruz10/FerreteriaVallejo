package interfaz;

import modelo.ProductoNoPerecedero;
import modelo.ProductoPerecedero;
import negocio.GestorInventario;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorInventario gestor = new GestorInventario();
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n--- SISTEMA DE INVENTARIO: FERRETERÍA VALLEJO ---");
            System.out.println("1. Registrar Producto No Perecedero (Herramientas, etc.)");
            System.out.println("2. Registrar Producto Perecedero (Cemento, Químicos, etc.)");
            System.out.println("3. Mostrar Inventario y Valor Total");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(scanner.nextLine());

            if (opcion == 1) {
                System.out.print("SKU: ");
                String skuNp = scanner.nextLine();

                if (skuNp.trim().isEmpty()) {
                    System.out.println("Error de validación: El SKU es obligatorio. Operación cancelada.");
                } else {
                    System.out.print("Nombre: ");
                    String nombreNp = scanner.nextLine();
                    System.out.print("Stock Actual: ");
                    int stockNp = Integer.parseInt(scanner.nextLine());
                    System.out.print("Costo ($): ");
                    double costoNp = Double.parseDouble(scanner.nextLine());
                    System.out.print("Precio de Venta ($): ");
                    double precioNp = Double.parseDouble(scanner.nextLine());
                    System.out.print("Meses de Garantía: ");
                    int garantia = Integer.parseInt(scanner.nextLine());

                    ProductoNoPerecedero np = new ProductoNoPerecedero(skuNp, nombreNp, stockNp, costoNp, precioNp, garantia);
                    gestor.registrarProducto(np);
                }

            } else if (opcion == 2) {
                System.out.print("SKU: ");
                String skuP = scanner.nextLine();

                if (skuP.trim().isEmpty()) {
                    System.out.println("Error de validación: El SKU es obligatorio. Operación cancelada.");
                } else {
                    System.out.print("Nombre: ");
                    String nombreP = scanner.nextLine();
                    System.out.print("Stock Actual: ");
                    int stockP = Integer.parseInt(scanner.nextLine());
                    System.out.print("Costo ($): ");
                    double costoP = Double.parseDouble(scanner.nextLine());
                    System.out.print("Precio de Venta ($): ");
                    double precioP = Double.parseDouble(scanner.nextLine());
                    System.out.print("Fecha de Caducidad (AAAA-MM-DD): ");
                    String fechaCaducidad = scanner.nextLine();

                    ProductoPerecedero p = new ProductoPerecedero(skuP, nombreP, stockP, costoP, precioP, fechaCaducidad);
                    gestor.registrarProducto(p);
                }

            } else if (opcion == 3) {
                gestor.mostrarInventario();
                System.out.println(String.format("-> VALOR TOTAL DEL INVENTARIO: $%.2f", gestor.calcularValorTotal()));

            } else if (opcion == 4) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }
}