package sanchezpharma.state;

// Interfaz State
public interface EstadoPedido {
    String procesarPago(PedidoContexto contexto);
    String despacharPedido(PedidoContexto contexto);
    String cancelarPedido(PedidoContexto contexto);
    String getNombreEstado();
}
