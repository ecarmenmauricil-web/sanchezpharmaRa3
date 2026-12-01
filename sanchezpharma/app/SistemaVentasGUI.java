package sanchezpharma.app;

import sanchezpharma.command.*;
import sanchezpharma.model.Producto;
import sanchezpharma.observer.*;
import sanchezpharma.state.*;
import sanchezpharma.strategy.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// GUI principal que implementa StockObserver (Patrón Observer) y conecta los 4 patrones por eventos
public class SistemaVentasGUI extends JFrame implements StockObserver {
    private List<Producto> catalogo;
    private GestorInventario gestorInventario;
    private CarritoCompras carrito;
    private HistorialComandos historialComandos;
    private PedidoContexto pedidoContexto;

    // Componentes visuales
    private JComboBox<Producto> cbProductos;
    private JComboBox<String> cbEstrategia;
    private DefaultListModel<String> modeloListaCarrito;
    private JLabel lblSubtotal, lblTotal, lblEstadoPedido;
    private JTextArea txtLogEventos;
    private JButton btnAgregar, btnUndo, btnRedo, btnPagar, btnDespachar, btnCancelar, btnNuevoPedido;

    public SistemaVentasGUI() {
        inicializarLogica();
        inicializarComponentes();
        actualizarVista();
    }

    private void inicializarLogica() {
        gestorInventario = new GestorInventario();
        gestorInventario.agregarObservador(this); // La GUI observa cambios de stock

        catalogo = new ArrayList<>();
        catalogo.add(new Producto("Paracetamol 500mg (Caja)", 5.50, 7));
        catalogo.add(new Producto("Amoxicilina 500mg", 12.00, 6));
        catalogo.add(new Producto("Vitamina C + Zinc", 18.50, 10));
        catalogo.add(new Producto("Jarabe Tos Infantil", 22.00, 5));

        carrito = new CarritoCompras(new ArrayList<>(), gestorInventario);
        historialComandos = new HistorialComandos();
        pedidoContexto = new PedidoContexto();
    }

    private void inicializarComponentes() {
        setTitle("Droguería Sánchez Pharma - Sistema Interactivo de Ventas (RA3)");
        setSize(850, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // PANEL SUPERIOR: Selección de Producto (Command) y Descuento (Strategy)
        JPanel panelSuperior = new JPanel(new GridLayout(2, 1, 5, 5));
        panelSuperior.setBorder(new TitledBorder("1. Selección de Medicamentos (Command) y Tarifa (Strategy)"));

        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbProductos = new JComboBox<>(catalogo.toArray(new Producto[0]));
        btnAgregar = new JButton("Agregar al Carrito");
        btnUndo = new JButton("Deshacer (Undo)");
        btnRedo = new JButton("Rehacer (Redo)");
        fila1.add(new JLabel("Medicamento:"));
        fila1.add(cbProductos);
        fila1.add(btnAgregar);
        fila1.add(btnUndo);
        fila1.add(btnRedo);

        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbEstrategia = new JComboBox<>(new String[]{
                "Tarifa Normal (0%)",
                "Tercera Edad (10% dcto)",
                "Club Sánchez Pharma (15% dcto)"
        });
        fila2.add(new JLabel("Estrategia de Descuento:"));
        fila2.add(cbEstrategia);

        panelSuperior.add(fila1);
        panelSuperior.add(fila2);
        add(panelSuperior, BorderLayout.NORTH);

        // PANEL CENTRAL: Carrito de Compras y Log de Alertas (Observer)
        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 10, 10));

        modeloListaCarrito = new DefaultListModel<>();
        JList<String> listaCarrito = new JList<>(modeloListaCarrito);
        JScrollPane scrollCarrito = new JScrollPane(listaCarrito);
        scrollCarrito.setBorder(new TitledBorder("Detalle de Venta Actual"));

        txtLogEventos = new JTextArea();
        txtLogEventos.setEditable(false);
        txtLogEventos.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollLog = new JScrollPane(txtLogEventos);
        scrollLog.setBorder(new TitledBorder("Consola de Eventos (Observer & State)"));

        panelCentral.add(scrollCarrito);
        panelCentral.add(scrollLog);
        add(panelCentral, BorderLayout.CENTER);

        // PANEL INFERIOR: Totales y Ciclo de Vida del Pedido (State)
        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.setBorder(new TitledBorder("2. Control de Estado del Pedido (Patrón State) y Totales"));

        JPanel panelTotales = new JPanel(new GridLayout(3, 1));
        lblSubtotal = new JLabel("Subtotal: S/ 0.00");
        lblTotal = new JLabel("TOTAL A PAGAR: S/ 0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 15));
        lblTotal.setForeground(new Color(0, 102, 51));
        lblEstadoPedido = new JLabel("Estado Actual: PENDIENTE DE PAGO");
        lblEstadoPedido.setFont(new Font("Arial", Font.BOLD, 13));
        panelTotales.add(lblSubtotal);
        panelTotales.add(lblTotal);
        panelTotales.add(lblEstadoPedido);

        JPanel panelBotonesEstado = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPagar = new JButton("1. Procesar Pago");
        btnDespachar = new JButton("2. Despachar Pedido");
        btnCancelar = new JButton("Cancelar Pedido");
        btnNuevoPedido = new JButton("Nuevo Pedido");
        panelBotonesEstado.add(btnPagar);
        panelBotonesEstado.add(btnDespachar);
        panelBotonesEstado.add(btnCancelar);
        panelBotonesEstado.add(btnNuevoPedido);

        panelInferior.add(panelTotales, BorderLayout.WEST);
        panelInferior.add(panelBotonesEstado, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);

        configurarEventos();
    }

    private void configurarEventos() {
        // Evento Patrón COMMAND: Agregar producto
        btnAgregar.addActionListener(e -> {
            if (!(pedidoContexto.getEstado() instanceof EstadoPendiente)) {
                registrarLog("[BLOQUEADO] Solo puede agregar productos si el pedido está PENDIENTE.");
                return;
            }
            Producto seleccionado = (Producto) cbProductos.getSelectedItem();
            if (seleccionado != null && seleccionado.getStock() > 0) {
                ComandoVenta cmd = new AgregarProductoCommand(carrito, seleccionado);
                historialComandos.ejecutarComando(cmd);
                registrarLog("[COMMAND] Ejecutado: " + cmd.getNombreOperacion());
                actualizarVista();
            } else {
                JOptionPane.showMessageDialog(this, "Sin stock disponible para este medicamento.");
            }
        });

        // Evento Patrón COMMAND: Undo
        btnUndo.addActionListener(e -> {
            String res = historialComandos.deshacer();
            registrarLog("[COMMAND - UNDO] " + res);
            actualizarVista();
        });

        // Evento Patrón COMMAND: Redo
        btnRedo.addActionListener(e -> {
            String res = historialComandos.rehacer();
            registrarLog("[COMMAND - REDO] " + res);
            actualizarVista();
        });

        // Evento Patrón STRATEGY: Cambio de algoritmo de descuento
        cbEstrategia.addActionListener(e -> {
            int idx = cbEstrategia.getSelectedIndex();
            switch (idx) {
                case 0 -> pedidoContexto.setEstrategiaDescuento(new SinDescuentoStrategy());
                case 1 -> pedidoContexto.setEstrategiaDescuento(new TerceraEdadStrategy());
                case 2 -> pedidoContexto.setEstrategiaDescuento(new ClubPharmaStrategy());
            }
            registrarLog("[STRATEGY] Estrategia cambiada a: " + cbEstrategia.getSelectedItem());
            actualizarVista();
        });

        // Eventos Patrón STATE: Transiciones de estado
        btnPagar.addActionListener(e -> {
            if (carrito.getItems().isEmpty()) {
                registrarLog("[STATE] Agregue al menos un producto antes de pagar.");
                return;
            }
            registrarLog("[STATE] " + pedidoContexto.pagar());
            actualizarVista();
        });

        btnDespachar.addActionListener(e -> {
            registrarLog("[STATE] " + pedidoContexto.despachar());
            actualizarVista();
        });

        btnCancelar.addActionListener(e -> {
            registrarLog("[STATE] " + pedidoContexto.cancelar());
            actualizarVista();
        });

        btnNuevoPedido.addActionListener(e -> {
            carrito = new CarritoCompras(new ArrayList<>(), gestorInventario);
            historialComandos.limpiar();
            pedidoContexto = new PedidoContexto();
            cbEstrategia.setSelectedIndex(0);
            registrarLog("--------------------------------------------------");
            registrarLog("[SISTEMA] Nuevo pedido inicializado.");
            actualizarVista();
        });
    }

    // Método del Patrón OBSERVER: Se dispara automáticamente cuando stock < 5
    @Override
    public void actualizarAlertaStock(Producto producto) {
        String alerta = "⚠️ [OBSERVER - ALERTA STOCK CRÍTICO] " + producto.getNombre() +
                " tiene solo " + producto.getStock() + " unidades en almacén.";
        registrarLog(alerta);
    }

    private void actualizarVista() {
        modeloListaCarrito.clear();
        for (Producto p : carrito.getItems()) {
            modeloListaCarrito.addElement(p.getNombre() + " - S/ " + String.format("%.2f", p.getPrecio()));
        }

        double subtotal = carrito.getSubtotal();
        double total = pedidoContexto.calcularTotalConEstrategia(subtotal);

        lblSubtotal.setText(String.format("Subtotal: S/ %.2f", subtotal));
        lblTotal.setText(String.format("TOTAL A PAGAR: S/ %.2f", total));
        lblEstadoPedido.setText("Estado Actual: " + pedidoContexto.getEstado().getNombreEstado());

        boolean esPendiente = pedidoContexto.getEstado() instanceof EstadoPendiente;
        btnUndo.setEnabled(esPendiente && historialComandos.puedeDeshacer());
        btnRedo.setEnabled(esPendiente && historialComandos.puedeRehacer());
        cbProductos.repaint();
    }

    private void registrarLog(String mensaje) {
        txtLogEventos.append(mensaje + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaVentasGUI().setVisible(true));
    }
}
