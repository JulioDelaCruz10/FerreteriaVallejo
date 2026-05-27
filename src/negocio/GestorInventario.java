package negocio;

import modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class GestorInventario {
    private List<Producto> inventario;

    public GestorInventario() {
        this.inventario = new ArrayList<>();
    }

    public void registrarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        inventario.add(producto);
        System.out.println("-> Producto registrado con éxito.");
    }

    public void mostrarInventario() {
        if (inventario.isEmpty()) {
            System.out.println("-> El inventario está vacío.");
            return;
        }
        System.out.println("\n--- LISTADO DE INVENTARIO ---");
        for (Producto p : inventario) {
            System.out.println(String.format("SKU: %s | Nombre: %s | Stock: %d | Costo: $%.2f | Valor Inventario: $%.2f",
                    p.getSku(), p.getNombre(), p.getStockActual(), p.getCosto(), p.calcularValorInventario()));
        }
    }

    public double calcularValorTotal() {
        double total = 0.0;
        for (Producto p : inventario) {
            total += p.calcularValorInventario(); // Demostración de polimorfismo
        }
        return total;
    }
}