package Vista;

import Modelo.Conexion;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PanelProveedor extends JPanel {

    private JTextField txtRuc, txtNombre, txtTelefono, txtDireccion, txtRazon;
    private JButton btnGuardar, btnEditar, btnEliminar, btnActualizar;
    private JTable tablaProveedores;
    private DefaultTableModel modeloTabla;

    public PanelProveedor() {
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // === Panel de formulario ===
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(new Color(245, 248, 255));
        panelFormulario.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 255), 1, true),
                "Datos del Proveedor",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(30, 60, 180)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 16, 12, 16);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtRuc = crearCampoTexto();
        txtNombre = crearCampoTexto();
        txtTelefono = crearCampoTexto();
        txtDireccion = crearCampoTexto();
        txtRazon = crearCampoTexto();

        int y = 0;
        agregarCampo(panelFormulario, gbc, y++, "RUC:", txtRuc);
        agregarCampo(panelFormulario, gbc, y++, "Nombre:", txtNombre);
        agregarCampo(panelFormulario, gbc, y++, "Teléfono:", txtTelefono);
        agregarCampo(panelFormulario, gbc, y++, "Dirección:", txtDireccion);
        agregarCampo(panelFormulario, gbc, y++, "Razón Social:", txtRazon);

        // === Botones ===
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setBackground(new Color(245, 248, 255));
        btnGuardar = crearBoton("💾 Guardar");
        btnEditar = crearBoton("✏️ Editar");
        btnEliminar = crearBoton("🗑️ Eliminar");
        btnActualizar = crearBoton("🔄 Actualizar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        panelFormulario.add(panelBotones, gbc);

        // === Tabla ===
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "RUC", "Nombre", "Teléfono", "Dirección", "Razón Social"}, 0);
        tablaProveedores = new JTable(modeloTabla);
        tablaProveedores.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaProveedores.setRowHeight(26);
        JScrollPane scrollTabla = new JScrollPane(tablaProveedores);
        scrollTabla.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(200, 220, 255), 1, true),
                "Lista de Proveedores",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(30, 60, 180)
        ));

        // === Panel contenedor con scroll ===
        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(Color.WHITE);

        panelFormulario.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 350));
        scrollTabla.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollTabla.setPreferredSize(new Dimension(1000, 400));

        panelContenido.add(panelFormulario);
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(scrollTabla);

        JScrollPane scrollPane = new JScrollPane(panelContenido);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);

        // === Eventos ===
        btnGuardar.addActionListener(e -> insertarProveedor());
        btnEditar.addActionListener(e -> editarProveedor());
        btnEliminar.addActionListener(e -> eliminarProveedor());
        btnActualizar.addActionListener(e -> actualizarTabla());

        tablaProveedores.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaProveedores.getSelectedRow();
                if (fila != -1) {
                    txtRuc.setText(modeloTabla.getValueAt(fila, 1).toString());
                    txtNombre.setText(modeloTabla.getValueAt(fila, 2).toString());
                    txtTelefono.setText(modeloTabla.getValueAt(fila, 3).toString());
                    txtDireccion.setText(modeloTabla.getValueAt(fila, 4).toString());
                    txtRazon.setText(modeloTabla.getValueAt(fila, 5).toString());
                }
            }
        });

        actualizarTabla();
    }

    // === Componentes reutilizables ===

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

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String label, JTextField campo) {
        gbc.gridy = fila;
        gbc.gridx = 0;
        panel.add(crearLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(campo, gbc);
    }

    // === Funcionalidad ===

    private void insertarProveedor() {
        try (Connection con = new Conexion().getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO proveedor (ruc, nombre, telefono, direccion, razon) VALUES (?, ?, ?, ?, ?)");
            ps.setString(1, txtRuc.getText());
            ps.setString(2, txtNombre.getText());
            ps.setString(3, txtTelefono.getText());
            ps.setString(4, txtDireccion.getText());
            ps.setString(5, txtRazon.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Proveedor registrado.");
            actualizarTabla();
            limpiarCampos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage());
        }
    }

    private void editarProveedor() {
        int fila = tablaProveedores.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un proveedor para editar.");
            return;
        }
        String ruc = modeloTabla.getValueAt(fila, 1).toString();
        try (Connection con = new Conexion().getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE proveedor SET nombre=?, telefono=?, direccion=?, razon=? WHERE ruc=?");
            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtTelefono.getText());
            ps.setString(3, txtDireccion.getText());
            ps.setString(4, txtRazon.getText());
            ps.setString(5, ruc);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Proveedor actualizado.");
            actualizarTabla();
            limpiarCampos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al editar: " + ex.getMessage());
        }
    }

    private void eliminarProveedor() {
        int fila = tablaProveedores.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un proveedor para eliminar.");
            return;
        }

        int idProveedor = Integer.parseInt(modeloTabla.getValueAt(fila, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar proveedor seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = new Conexion().getConnection()) {
                PreparedStatement ps = con.prepareStatement("DELETE FROM proveedor WHERE idProveedor = ?");
                ps.setInt(1, idProveedor);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Proveedor eliminado.");
                actualizarTabla();
                limpiarCampos();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
            }
        }
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        try (Connection con = new Conexion().getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM proveedor");
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                        rs.getInt("idProveedor"),
                        rs.getString("ruc"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("direccion"),
                        rs.getString("razon")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar proveedores: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtRuc.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        txtRazon.setText("");
    }
}
