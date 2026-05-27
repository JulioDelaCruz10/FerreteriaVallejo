package interfaz;

import modelo.ProductoNoPerecedero;
import modelo.ProductoPerecedero;
import negocio.GestorInventario;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorInventario gestor = new GestorInventario();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n--- SISTEMA DE INVENTARIO: FERRETERÍA VALLEJO ---");
            System.out.println("1. Registrar Producto No Perecedero (Herramientas, etc.)");
            System.out.println("2. Registrar Producto Perecedero (Cemento, Químicos, etc.)");
            System.out.println("3. Mostrar Inventario y Valor Total");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.print("SKU: ");
                        String skuNp = scanner.nextLine();
                        if(skuNp.trim().isEmpty()) throw new IllegalArgumentException("El SKU es obligatorio.");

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
                        break;

                    case 2:
                        System.out.print("SKU: ");
                        String skuP = scanner.nextLine();
                        if(skuP.trim().isEmpty()) throw new IllegalArgumentException("El SKU es obligatorio.");

                        System.out.print("Nombre: ");
                        String nombreP = scanner.nextLine();

                        System.out.print("Stock Actual: ");
                        int stockP = Integer.parseInt(scanner.nextLine());

                        System.out.print("Costo ($): ");
                        double costoP = Double.parseDouble(scanner.nextLine());

                        System.out.print("Precio de Venta ($): ");
                        double precioP = Double.parseDouble(scanner.nextLine());

                        System.out.print("Fecha de Caducidad (dd/MM/yyyy): ");
                        Date fechaCaducidad = formatoFecha.parse(scanner.nextLine());

                        ProductoPerecedero p = new ProductoPerecedero(skuP, nombreP, stockP, costoP, precioP, fechaCaducidad);
                        gestor.registrarProducto(p);
                        break;

                    case 3:
                        gestor.mostrarInventario();
                        System.out.println(String.format("-> VALOR TOTAL DEL INVENTARIO: $%.2f", gestor.calcularValorTotal()));
                        break;

                    case 4:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un valor numérico válido.");
            } catch (ParseException e) {
                System.out.println("Error: Formato de fecha incorrecto. Use dd/MM/yyyy.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validación: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }
        scanner.close();
    }
}