package sanchezpharma.strategy;

// Estrategia Concreta 1: Precio normal
public class SinDescuentoStrategy implements EstrategiaDescuento {
    @Override
    public double calcularTotal(double subtotal) { return subtotal; }
    @Override
    public String getDescripcion() { return "Tarifa Normal (0%)"; }
}
