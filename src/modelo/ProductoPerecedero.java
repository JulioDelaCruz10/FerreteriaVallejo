package modelo;

import java.util.Date;

public class ProductoPerecedero extends Producto {
    private Date fechaCaducidad;

    public ProductoPerecedero(String sku, String nombre, int stockActual, double costo, double precio, Date fechaCaducidad) {
        super(sku, nombre, stockActual, costo, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    public Date getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(Date fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularValorInventario() {
        Date hoy = new Date();
        if (fechaCaducidad.before(hoy)) {
            return 0.0; // El producto caducado representa una pérdida
        }
        return getStockActual() * getCosto();
    }
}