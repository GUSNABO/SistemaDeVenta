package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;

public class Sistema extends JFrame {

    private JPanel panelPrincipal;
    private final HashMap<String, JButton> botones = new HashMap<>();
    private final Color COLOR_NORMAL = new Color(245, 245, 245);
    private final Color COLOR_HOVER = new Color(225, 235, 255);
    private final Color COLOR_ACTIVO = new Color(190, 215, 255);

    public Sistema() {
        setTitle("Sistema de Gestión - InfoSystem");
        setSize(1100, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        UIManager.put("Button.textShiftOffset", 0);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // === Panel Lateral ===
        JPanel menuLateral = new JPanel(new GridBagLayout());
        menuLateral.setBackground(new Color(25, 25, 25));
        menuLateral.setPreferredSize(new Dimension(250, getHeight()));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // === Logo ===
        JLabel logo = new JLabel(new ImageIcon("src/img/infosystem-logo.png"));
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.insets = new Insets(20, 10, 20, 10);
        menuLateral.add(logo, gbc);

        // === Botones del menú lateral ===
        int y = 1;
        gbc.insets = new Insets(12, 0, 12, 0);
        menuLateral.add(crearBotonMenu("Nueva Venta", "src/img/Nventa.png", new PanelNuevaVentana()), getGbc(y++));
        menuLateral.add(crearBotonMenu("Cliente", "src/img/Clientes.png", new PanelClientes()), getGbc(y++));
        menuLateral.add(crearBotonMenu("Proveedor", "src/img/proveedor.png", new PanelProveedor()), getGbc(y++));
        menuLateral.add(crearBotonMenu("Productos", "src/img/producto.png", new PanelProductos()), getGbc(y++));
        menuLateral.add(crearBotonMenu("Ventas", "src/img/compras.png", new PanelVentas()), getGbc(y++));
        menuLateral.add(crearBotonMenu("Almacén", "src/img/Actualizar (2).png", new PanelAlmacen()), getGbc(y++));
        menuLateral.add(crearBotonMenu("Config", "src/img/config.png", new PanelConfig()), getGbc(y++));

        // === Botón Salir (personalizado, sin cambiar el panel derecho) ===
        JButton btnSalir = new JButton("Salir", new ImageIcon("src/img/salir.png"));
        btnSalir.setFocusPainted(false);
        btnSalir.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSalir.setHorizontalAlignment(SwingConstants.LEFT);
        btnSalir.setHorizontalTextPosition(SwingConstants.RIGHT);
        btnSalir.setIconTextGap(15);
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalir.setBackground(COLOR_NORMAL);
        btnSalir.setForeground(Color.BLACK);
        btnSalir.setPreferredSize(new Dimension(250, 55));
        btnSalir.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(10, 25, 10, 20)
        ));

        btnSalir.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnSalir.setBackground(COLOR_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnSalir.setBackground(COLOR_NORMAL);
            }
        });

        btnSalir.addActionListener(e -> {
            dispose(); // Cierra esta ventana
            new Login().setVisible(true); // Abre Login
        });

        menuLateral.add(btnSalir, getGbc(y++));

        add(menuLateral, BorderLayout.WEST);

        // === Panel Principal ===
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        cambiarPanel("Nueva Venta", new PanelNuevaVentana());
        add(panelPrincipal, BorderLayout.CENTER);
    }

    private GridBagConstraints getGbc(int y) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(10, 20, 10, 20);
        return gbc;
    }

    private JButton crearBotonMenu(String nombre, String iconPath, JPanel panelDestino) {
        JButton boton = new JButton(nombre, new ImageIcon(iconPath));
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setHorizontalTextPosition(SwingConstants.RIGHT);
        boton.setIconTextGap(15);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBackground(COLOR_NORMAL);
        boton.setForeground(Color.BLACK);
        boton.setPreferredSize(new Dimension(250, 55));
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(10, 25, 10, 20)
        ));

        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!boton.getBackground().equals(COLOR_ACTIVO)) {
                    boton.setBackground(COLOR_HOVER);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!boton.getBackground().equals(COLOR_ACTIVO)) {
                    boton.setBackground(COLOR_NORMAL);
                }
            }
        });

        boton.addActionListener(e -> cambiarPanel(nombre, panelDestino));

        botones.put(nombre, boton);
        return boton;
    }

    private void cambiarPanel(String nombre, JPanel nuevoPanel) {
        for (JButton b : botones.values()) {
            b.setBackground(COLOR_NORMAL);
            b.setForeground(Color.BLACK);
        }

        JButton botonActivo = botones.get(nombre);
        if (botonActivo != null) {
            botonActivo.setBackground(COLOR_ACTIVO);
            botonActivo.setForeground(Color.BLACK);
        }

        panelPrincipal.removeAll();
        panelPrincipal.add(nuevoPanel, BorderLayout.CENTER);
        panelPrincipal.revalidate();
        panelPrincipal.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Sistema().setVisible(true));
    }
}
