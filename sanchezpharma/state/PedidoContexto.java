package sanchezpharma.state;

// Contexto del patrón State (también actúa como Contexto de Strategy)
import sanchezpharma.strategy.EstrategiaDescuento;
import sanchezpharma.strategy.SinDescuentoStrategy;

public class PedidoContexto {
    private EstadoPedido estadoActual;
    private EstrategiaDescuento estrategiaDescuento;

    public PedidoContexto() {
        this.estadoActual = new EstadoPendiente();
        this.estrategiaDescuento = new SinDescuentoStrategy();
    }

    public void setEstado(EstadoPedido estado) { this.estadoActual = estado; }
    public EstadoPedido getEstado() { return estadoActual; }

    public void setEstrategiaDescuento(EstrategiaDescuento estrategia) {
        this.estrategiaDescuento = estrategia;
    }

    public double calcularTotalConEstrategia(double subtotal) {
        return estrategiaDescuento.calcularTotal(subtotal);
    }

    public String pagar() { return estadoActual.procesarPago(this); }
    public String despachar() { return estadoActual.despacharPedido(this); }
    public String cancelar() { return estadoActual.cancelarPedido(this); }
}
