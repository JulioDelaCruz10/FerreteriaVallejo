package modelo;

public abstract class Producto {
    private String sku;
    private String nombre;
    private int stockActual;
    private int stockMinimo;
    private int stockMaximo;
    private double costo;
    private double precio;

    public Producto(String sku, String nombre, int stockActual, double costo, double precio) {
        this.sku = sku;
        this.nombre = nombre;
        this.stockActual = stockActual;
        this.costo = costo;
        this.precio = precio;
    }

    public String getSku() {
        return sku;
    }


    public String getNombre() {
        return nombre;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int cantidad) {
        if (cantidad >= 0) {
            this.stockActual = cantidad;
        } else {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }

    public double getCosto() {
        return costo;
    }

    public abstract double calcularValorInventario();
}