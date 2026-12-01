package sanchezpharma.strategy;

// Estrategia Concreta 3: Cliente Frecuente / Club Pharma (15%)
public class ClubPharmaStrategy implements EstrategiaDescuento {
    @Override
    public double calcularTotal(double subtotal) { return subtotal * 0.85; }
    @Override
    public String getDescripcion() { return "Club Sánchez Pharma (15% dcto)"; }
}
