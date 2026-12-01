package sanchezpharma.state;

// ConcreteState 3: Despachado
public class EstadoDespachado implements EstadoPedido {
    @Override
    public String procesarPago(PedidoContexto contexto) { return "El pedido ya está cerrado y despachado."; }
    @Override
    public String despacharPedido(PedidoContexto contexto) { return "El pedido ya fue despachado al cliente."; }
    @Override
    public String cancelarPedido(PedidoContexto contexto) { return "ERROR: No se puede cancelar un pedido ya DESPACHADO."; }
    @Override
    public String getNombreEstado() { return "DESPACHADO (FINALIZADO)"; }
}
