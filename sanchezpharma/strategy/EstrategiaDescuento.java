package sanchezpharma.strategy;

// Interfaz Strategy
public interface EstrategiaDescuento {
    double calcularTotal(double subtotal);
    String getDescripcion();
}
