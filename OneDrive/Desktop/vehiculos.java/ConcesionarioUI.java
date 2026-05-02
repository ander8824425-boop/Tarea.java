import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ConcesionarioUI {

    // ── Paleta de colores ─────────────────────────────────────────────────────
    private static final Color FONDO      = Color.decode("#1e1e2e");
    private static final Color PANEL      = Color.decode("#2a2a3e");
    private static final Color ACENTO     = Color.decode("#7c6af7");
    private static final Color TEXTO      = Color.decode("#e0e0f0");
    private static final Color SUBTEXTO   = Color.decode("#a0a0c0");
    private static final Color VERDE      = Color.decode("#4caf7d");
    private static final Color SEPARADOR  = Color.decode("#3a3a5a");

    // ── Fuentes ───────────────────────────────────────────────────────────────
    private static final Font TITULO_FONT = new Font("Segoe UI", Font.BOLD,  16);
    private static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD,  12);
    private static final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font PRECIO_FONT = new Font("Segoe UI", Font.BOLD,  18);
    private static final Font MONO_FONT   = new Font("Consolas",  Font.PLAIN, 12);

    // ── Ventana principal ─────────────────────────────────────────────────────
    public static void construirVentana(List<Vehiculo> inventario, List<Venta> registroVentas) {
        JFrame frame = new JFrame("Concesionario de Vehículos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.getContentPane().setBackground(FONDO);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(FONDO);
        mainPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        // Título
        JLabel lblTitulo = crearLabel("🚗  Concesionario de Vehículos", ACENTO, TITULO_FONT);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblTitulo.setBorder(new EmptyBorder(10, 0, 10, 0));
        mainPanel.add(lblTitulo);
        mainPanel.add(crearSeparador());

        // ── Inventario ────────────────────────────────────────────────────────
        JLabel lblInventario = crearLabel("  INVENTARIO DE VEHÍCULOS", TEXTO, HEADER_FONT);
        lblInventario.setBorder(new EmptyBorder(10, 0, 5, 0));
        mainPanel.add(lblInventario);
        mainPanel.add(crearTablaInventario(inventario));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(crearSeparador());

        // ── Ventas ────────────────────────────────────────────────────────────
        JLabel lblVentas = crearLabel("  REGISTRO DE VENTAS", TEXTO, HEADER_FONT);
        lblVentas.setBorder(new EmptyBorder(10, 0, 10, 0));
        mainPanel.add(lblVentas);

        for (int i = 0; i < registroVentas.size(); i++) {
            mainPanel.add(crearTarjetaVenta(i + 1, registroVentas.get(i)));
            mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        mainPanel.add(crearSeparador());

        // ── Botón cerrar ──────────────────────────────────────────────────────
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(ACENTO);
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFont(HEADER_FONT);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(new EmptyBorder(8, 20, 8, 20));
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCerrar.addActionListener(e -> System.exit(0));

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBackground(FONDO);
        panelBoton.setBorder(new EmptyBorder(10, 0, 0, 0));
        panelBoton.add(btnCerrar);
        mainPanel.add(panelBoton);

        frame.add(mainPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ── Tabla de inventario ───────────────────────────────────────────────────
    private static JScrollPane crearTablaInventario(List<Vehiculo> inventario) {
        String[] columnas = {"Código", "Marca", "Tipo", "Modelo", "Km"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0);

        for (Vehiculo v : inventario) {
            String tipoCap = v.getTipo().substring(0, 1).toUpperCase() + v.getTipo().substring(1);
            String kmStr   = String.format("%,d", v.getKilometraje());
            model.addRow(new Object[]{v.getCodigo(), v.getMarca(), tipoCap, v.getModelo(), kmStr});
        }

        JTable tabla = new JTable(model);
        tabla.setFont(MONO_FONT);
        tabla.setBackground(PANEL);
        tabla.setForeground(TEXTO);
        tabla.setRowHeight(26);
        tabla.setGridColor(SEPARADOR);
        tabla.setBorder(null);
        tabla.getTableHeader().setBackground(ACENTO);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(HEADER_FONT);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.getViewport().setBackground(PANEL);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setPreferredSize(new Dimension(450, 105));
        return scrollPane;
    }

    // ── Tarjeta de venta ──────────────────────────────────────────────────────
    private static JPanel crearTarjetaVenta(int numero, Venta venta) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(PANEL);
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        // Encabezado
        JLabel tituloVenta = new JLabel("  Venta #" + numero);
        tituloVenta.setOpaque(true);
        tituloVenta.setBackground(ACENTO);
        tituloVenta.setForeground(Color.WHITE);
        tituloVenta.setFont(HEADER_FONT);
        tituloVenta.setBorder(new EmptyBorder(4, 8, 4, 8));
        card.add(tituloVenta, BorderLayout.NORTH);

        // Info del comprador y vehículo
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(PANEL);
        infoPanel.setBorder(new EmptyBorder(6, 10, 6, 10));
        infoPanel.add(crearLabel("👤  " + venta.getNombre() + " " + venta.getApellido(), TEXTO, NORMAL_FONT));
        infoPanel.add(crearLabel("    Doc: " + venta.getDocumento(), SUBTEXTO, NORMAL_FONT));
        infoPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        infoPanel.add(crearLabel("🚘  Vehículo: " + venta.getCodigoVehiculo(), TEXTO, NORMAL_FONT));
        card.add(infoPanel, BorderLayout.CENTER);

        // Monto
        JLabel lblMonto = new JLabel(String.format("$%,.2f", venta.getMonto()));
        lblMonto.setForeground(VERDE);
        lblMonto.setFont(PRECIO_FONT);
        lblMonto.setBorder(new EmptyBorder(0, 0, 0, 16));

        JPanel panelMonto = new JPanel(new GridBagLayout());
        panelMonto.setBackground(PANEL);
        panelMonto.add(lblMonto);
        card.add(panelMonto, BorderLayout.EAST);

        return card;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private static JLabel crearLabel(String texto, Color colorTexto, Font font) {
        JLabel label = new JLabel(texto);
        label.setForeground(colorTexto);
        label.setFont(font);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private static JPanel crearSeparador() {
        JPanel sep = new JPanel();
        sep.setBackground(SEPARADOR);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        return sep;
    }
}
