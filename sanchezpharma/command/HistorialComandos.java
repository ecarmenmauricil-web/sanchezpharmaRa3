package sanchezpharma.command;

import java.util.Stack;

// Invoker: Gestiona pilas de Undo y Redo
public class HistorialComandos {
    private Stack<ComandoVenta> pilaUndo = new Stack<>();
    private Stack<ComandoVenta> pilaRedo = new Stack<>();

    public void ejecutarComando(ComandoVenta cmd) {
        cmd.ejecutar();
        pilaUndo.push(cmd);
        pilaRedo.clear(); // Al hacer una nueva acción se limpia el historial de rehacer
    }

    public boolean puedeDeshacer() { return !pilaUndo.isEmpty(); }
    public boolean puedeRehacer() { return !pilaRedo.isEmpty(); }

    public String deshacer() {
        if (!pilaUndo.isEmpty()) {
            ComandoVenta cmd = pilaUndo.pop();
            cmd.deshacer();
            pilaRedo.push(cmd);
            return "Deshecho: " + cmd.getNombreOperacion();
        }
        return "Nada que deshacer";
    }

    public String rehacer() {
        if (!pilaRedo.isEmpty()) {
            ComandoVenta cmd = pilaRedo.pop();
            cmd.ejecutar();
            pilaUndo.push(cmd);
            return "Rehecho: " + cmd.getNombreOperacion();
        }
        return "Nada que rehacer";
    }

    public void limpiar() {
        pilaUndo.clear();
        pilaRedo.clear();
    }
}
