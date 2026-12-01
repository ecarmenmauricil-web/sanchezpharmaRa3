package sanchezpharma.command;

// Interfaz Command
public interface ComandoVenta {
    void ejecutar();
    void deshacer();
    String getNombreOperacion();
}
