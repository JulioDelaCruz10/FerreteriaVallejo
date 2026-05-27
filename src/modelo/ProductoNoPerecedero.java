package modelo;

public class ProductoNoPerecedero extends Producto {
    private int mesesGarantia;

    public ProductoNoPerecedero(String sku, String nombre, int stockActual, double costo, double precio, int mesesGarantia) {
        super(sku, nombre, stockActual, costo, precio);
        this.mesesGarantia = mesesGarantia;
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public double calcularValorInventario() {
        return getStockActual() * getCosto();
    }
}