package Vista;

import Modelo.Conexion;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class PanelAlmacen extends JPanel {

    private JTextField txtCodigo, txtDescripcion, txtStockActual, txtCantidadIngresar;
    private JButton btnBuscar, btnReponer;
    private JTable tablaReposicion;
    private DefaultTableModel modeloTabla;

    public PanelAlmacen() {
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // === Panel Superior: Formulario ===
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 220, 255), 1, true),
                "Reposición de Producto",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(30, 60, 180)
        ));
        panelFormulario.setBackground(new Color(245, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 16, 12, 16);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        txtCodigo = crearCampoTexto();
        txtDescripcion = crearCampoTexto();
        txtStockActual = crearCampoTexto();
        txtCantidadIngresar = crearCampoTexto();

        txtDescripcion.setEditable(false);
        txtStockActual.setEditable(false);

        int y = 0;
        agregarCampo(panelFormulario, gbc, y++, "Código de Producto:", txtCodigo);
        agregarCampo(panelFormulario, gbc, y++, "Descripción:", txtDescripcion);
        agregarCampo(panelFormulario, gbc, y++, "Stock Actual:", txtStockActual);
        agregarCampo(panelFormulario, gbc, y++, "Cantidad a Ingresar:", txtCantidadIngresar);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBotones.setBackground(new Color(245, 248, 255));
        btnBuscar = crearBoton("🔍 Buscar");
        btnReponer = crearBoton("➕ Reponer");
        panelBotones.add(btnBuscar);
        panelBotones.add(btnReponer);

        gbc.gridx = 0; gbc.gridy = y; gbc.gridwidth = 2;
        panelFormulario.add(panelBotones, gbc);

        add(panelFormulario, BorderLayout.NORTH);

        // === Tabla de historial ===
        modeloTabla = new DefaultTableModel(new Object[]{"Código", "Descripción", "Anterior", "Ingresada", "Actual", "Fecha"}, 0);
        tablaReposicion = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaReposicion);
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 220, 255), 1, true),
                "Historial de Reposición",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(30, 60, 180)
        ));
        add(scroll, BorderLayout.CENTER);

        // Acciones
        btnBuscar.addActionListener(e -> buscarProducto());
        btnReponer.addActionListener(e -> reponerProducto());

        cargarHistorial();
    }

    // ================== Métodos de diseño ==================

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return label;
    }

    private JTextField crearCampoTexto() {
        JTextField campo = new JTextField(25);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setMargin(new Insets(5, 8, 5, 8));
        return campo;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(0, 120, 255));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0, 90, 200), 1, true));
        boton.setPreferredSize(new Dimension(140, 35));
        return boton;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String label, JTextField field) {
        gbc.gridy = fila;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        panel.add(crearLabel(label), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(field, gbc);
    }

    // ================== Funcionalidad existente ==================

    private void buscarProducto() {
        String codigo = txtCodigo.getText();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un código de producto.");
            return;
        }

        try (Connection con = new Conexion().getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT nombre, cantidad FROM producto WHERE codigo = ?");
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                txtDescripcion.setText(rs.getString("nombre"));
                txtStockActual.setText(rs.getString("cantidad"));
            } else {
                JOptionPane.showMessageDialog(this, "Producto no encontrado.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar producto: " + e.getMessage());
        }
    }

    private void reponerProducto() {
        String codigo = txtCodigo.getText();
        String descripcion = txtDescripcion.getText();
        String stockStr = txtStockActual.getText();
        String ingresadaStr = txtCantidadIngresar.getText();

        if (codigo.isEmpty() || descripcion.isEmpty() || stockStr.isEmpty() || ingresadaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos antes de reponer.");
            return;
        }

        try {
            int stockAnterior = Integer.parseInt(stockStr);
            int ingresada = Integer.parseInt(ingresadaStr);
            int stockNuevo = stockAnterior + ingresada;

            try (Connection con = new Conexion().getConnection()) {
                PreparedStatement psProducto = con.prepareStatement("UPDATE producto SET cantidad = ? WHERE codigo = ?");
                psProducto.setInt(1, stockNuevo);
                psProducto.setString(2, codigo);
                psProducto.executeUpdate();

                PreparedStatement psHistorial = con.prepareStatement(
                        "INSERT INTO reposicion (codigo, descripcion, stock_anterior, cantidad_ingresada, stock_actual) VALUES (?, ?, ?, ?, ?)");
                psHistorial.setString(1, codigo);
                psHistorial.setString(2, descripcion);
                psHistorial.setInt(3, stockAnterior);
                psHistorial.setInt(4, ingresada);
                psHistorial.setInt(5, stockNuevo);
                psHistorial.executeUpdate();

                JOptionPane.showMessageDialog(this, "Reposición completada.");
                limpiarCampos();
                cargarHistorial();
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad no válida.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al reponer: " + e.getMessage());
        }
    }

    private void cargarHistorial() {
        modeloTabla.setRowCount(0);
        try (Connection con = new Conexion().getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM reposicion ORDER BY fecha DESC");
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                        rs.getString("codigo"),
                        rs.getString("descripcion"),
                        rs.getInt("stock_anterior"),
                        rs.getInt("cantidad_ingresada"),
                        rs.getInt("stock_actual"),
                        rs.getString("fecha")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar historial: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtDescripcion.setText("");
        txtStockActual.setText("");
        txtCantidadIngresar.setText("");
    }
}
