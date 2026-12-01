package sanchezpharma.model;

// Representa un medicamento o producto en el inventario de Sánchez Pharma
public class Producto {
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return nombre + " - S/ " + String.format("%.2f", precio) + " (Stock: " + stock + ")";
    }
}
