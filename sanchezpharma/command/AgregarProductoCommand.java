package sanchezpharma.command;

import sanchezpharma.model.Producto;

// ConcreteCommand: Agregar producto al carrito
public class AgregarProductoCommand implements ComandoVenta {
    private CarritoCompras carrito;
    private Producto producto;

    public AgregarProductoCommand(CarritoCompras carrito, Producto producto) {
        this.carrito = carrito;
        this.producto = producto;
    }

    @Override
    public void ejecutar() { carrito.agregar(producto); }

    @Override
    public void deshacer() { carrito.remover(producto); }

    @Override
    public String getNombreOperacion() { return "Agregar " + producto.getNombre(); }
}
