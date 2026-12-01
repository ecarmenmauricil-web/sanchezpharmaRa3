package sanchezpharma.state;

// ConcreteState 2: Pagado
public class EstadoPagado implements EstadoPedido {
    @Override
    public String procesarPago(PedidoContexto contexto) {
        return "AVISO: Este pedido ya fue pagado anteriormente.";
    }
    @Override
    public String despacharPedido(PedidoContexto contexto) {
        contexto.setEstado(new EstadoDespachado());
        return "Medicamentos entregados en farmacia. Estado: DESPACHADO.";
    }
    @Override
    public String cancelarPedido(PedidoContexto contexto) {
        contexto.setEstado(new EstadoCancelado());
        return "Pedido pagado ha sido ANULADO (se procederá con reembolso).";
    }
    @Override
    public String getNombreEstado() { return "PAGADO"; }
}
