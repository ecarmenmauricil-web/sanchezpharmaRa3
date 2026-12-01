package sanchezpharma.state;

// ConcreteState 1: Pendiente
public class EstadoPendiente implements EstadoPedido {
    @Override
    public String procesarPago(PedidoContexto contexto) {
        contexto.setEstado(new EstadoPagado());
        return "Pago confirmado. El pedido pasó a estado PAGADO.";
    }
    @Override
    public String despacharPedido(PedidoContexto contexto) {
        return "ERROR: No se puede despachar un pedido que aún está PENDIENTE de pago.";
    }
    @Override
    public String cancelarPedido(PedidoContexto contexto) {
        contexto.setEstado(new EstadoCancelado());
        return "Pedido CANCELADO correctamente.";
    }
    @Override
    public String getNombreEstado() { return "PENDIENTE DE PAGO"; }
}
