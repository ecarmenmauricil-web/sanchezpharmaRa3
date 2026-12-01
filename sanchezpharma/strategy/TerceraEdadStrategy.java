package sanchezpharma.strategy;

// Estrategia Concreta 2: Adulto Mayor (10%)
public class TerceraEdadStrategy implements EstrategiaDescuento {
    @Override
    public double calcularTotal(double subtotal) { return subtotal * 0.90; }
    @Override
    public String getDescripcion() { return "Tercera Edad (10% dcto)"; }
}
