package modelo;

public class ProductoPerecedero extends Producto {
    private String fechaCaducidad;

    public ProductoPerecedero(String sku, String nombre, int stockActual, double costo, double precio, String fechaCaducidad) {
        super(sku, nombre, stockActual, costo, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularValorInventario() {
        // Obtiene la fecha actual del sistema en formato AAAA-MM-DD
        String hoy = java.time.LocalDate.now().toString();

        // Compara las cadenas de texto. Si fechaCaducidad es menor que hoy, retorna un valor negativo.
        if (fechaCaducidad.compareTo(hoy) < 0) {
            return 0.0; // El producto está caducado
        }
        return getStockActual() * getCosto();
    }
}