package sanchezpharma.command;

import sanchezpharma.model.Producto;
import sanchezpharma.observer.GestorInventario;
import java.util.List;

// Receiver: El carrito de compras de la venta actual
public class CarritoCompras {
    private List<Producto> items;
    private GestorInventario inventario;

    public CarritoCompras(List<Producto> items, GestorInventario inventario) {
        this.items = items;
        this.inventario = inventario;
    }

    public void agregar(Producto p) {
        items.add(p);
        inventario.reducirStock(p, 1);
    }

    public void remover(Producto p) {
        if (items.remove(p)) {
            inventario.aumentarStock(p, 1);
        }
    }

    public double getSubtotal() {
        return items.stream().mapToDouble(Producto::getPrecio).sum();
    }

    public List<Producto> getItems() { return items; }
}
