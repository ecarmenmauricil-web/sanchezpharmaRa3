package sanchezpharma.observer;

import sanchezpharma.model.Producto;

// Interfaz Observer
public interface StockObserver {
    void actualizarAlertaStock(Producto producto);
}
