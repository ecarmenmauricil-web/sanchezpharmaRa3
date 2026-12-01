package sanchezpharma.observer;

import sanchezpharma.model.Producto;
import java.util.ArrayList;
import java.util.List;

// Subject / ConcreteSubject: Gestiona el inventario y notifica si el stock es crítico (< 5)
public class GestorInventario {
    private List<StockObserver> observadores = new ArrayList<>();
    private final int STOCK_MINIMO = 5;

    public void agregarObservador(StockObserver obs) {
        observadores.add(obs);
    }

    public void reducirStock(Producto producto, int cantidad) {
        int nuevoStock = Math.max(0, producto.getStock() - cantidad);
        producto.setStock(nuevoStock);
        if (nuevoStock < STOCK_MINIMO) {
            notificarObservadores(producto);
        }
    }

    public void aumentarStock(Producto producto, int cantidad) {
        producto.setStock(producto.getStock() + cantidad);
    }

    private void notificarObservadores(Producto producto) {
        for (StockObserver obs : observadores) {
            obs.actualizarAlertaStock(producto);
        }
    }
}
