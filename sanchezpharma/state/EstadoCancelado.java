package sanchezpharma.state;

// ConcreteState 4: Cancelado
public class EstadoCancelado implements EstadoPedido {
    @Override
    public String procesarPago(PedidoContexto contexto) { return "ERROR: Pedido cancelado, inicie una nueva venta."; }
    @Override
    public String despacharPedido(PedidoContexto contexto) { return "ERROR: No se puede despachar un pedido cancelado."; }
    @Override
    public String cancelarPedido(PedidoContexto contexto) { return "El pedido ya se encuentra cancelado."; }
    @Override
    public String getNombreEstado() { return "CANCELADO"; }
}
