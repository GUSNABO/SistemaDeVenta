package Vista;

import Modelo.Conexion;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PanelProductos extends JPanel {

    private JTextField txtCodigo, txtDescripcion, txtCantidad, txtPrecio;
    private JComboBox<String> cbProveedor;
    private JButton btnGuardar, btnEditar, btnEliminar, btnActualizar;
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;

    public PanelProductos() {
        setBackground(Color.WHITE);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        Conexion conexion = new Conexion();

        // === Título ===
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.setBackground(Color.WHITE);
        JLabel lblTitulo = new JLabel("GESTIÓN DE PRODUCTOS");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(50, 75, 180));
        panelSuperior.add(lblTitulo);

        // === Formulario ===
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(new Color(245, 248, 255));
        panelFormulario.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 255), 1, true),
                "Datos del Producto",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(30, 60, 180)
        ));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 16, 12, 16);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        txtCodigo = crearCampoTexto();
        txtDescripcion = crearCampoTexto();
        txtCantidad = crearCampoTexto();
        txtPrecio = crearCampoTexto();
        cbProveedor = new JComboBox<>();

        int y = 0;
        agregarCampo(panelFormulario, gbc, y++, "Código:", txtCodigo, "Descripción:", txtDescripcion);
        agregarCampo(panelFormulario, gbc, y++, "Cantidad:", txtCantidad, "Precio:", txtPrecio);
        agregarCampo(panelFormulario, gbc, y++, "Proveedor:", cbProveedor, "", null);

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
        gbc.gridwidth = 4;
        panelFormulario.add(panelBotones, gbc);

        // === Tabla ===
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Código", "Descripción", "Proveedor", "Cantidad", "Precio"}, 0);
        tablaProductos = new JTable(modeloTabla);
        tablaProductos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaProductos.setRowHeight(26);
        JScrollPane scrollTabla = new JScrollPane(tablaProductos);
        scrollTabla.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(200, 220, 255), 1, true),
                "Lista de Productos",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(30, 60, 180)
        ));

        // === Contenedor scrollable ===
        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(Color.WHITE);

        panelFormulario.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollTabla.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 280));
        scrollTabla.setPreferredSize(new Dimension(1000, 400));

        panelContenido.add(panelFormulario);
        panelContenido.add(Box.createVerticalStrut(20));
        panelContenido.add(scrollTabla);

        JScrollPane scrollPane = new JScrollPane(panelContenido);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // === Eventos ===
        cargarProveedores(conexion);
        cargarProductos(conexion);

        btnGuardar.addActionListener(e -> guardarProducto(conexion));
        btnActualizar.addActionListener(e -> cargarProductos(conexion));
        btnEliminar.addActionListener(e -> eliminarProducto(conexion));
        btnEditar.addActionListener(e -> editarProducto(conexion));

        tablaProductos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaProductos.getSelectedRow();
                if (fila != -1) {
                    txtCodigo.setText(modeloTabla.getValueAt(fila, 1).toString());
                    txtDescripcion.setText(modeloTabla.getValueAt(fila, 2).toString());
                    cbProveedor.setSelectedItem(modeloTabla.getValueAt(fila, 3).toString());
                    txtCantidad.setText(modeloTabla.getValueAt(fila, 4).toString());
                    txtPrecio.setText(modeloTabla.getValueAt(fila, 5).toString());
                }
            }
        });
    }

    // === Componentes reutilizables ===

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return label;
    }

    private JTextField crearCampoTexto() {
        JTextField campo = new JTextField(20);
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

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String label1, Component field1, String label2, Component field2) {
        gbc.gridy = fila;

        if (!label1.isEmpty()) {
            gbc.gridx = 0;
            gbc.gridwidth = 1;
            panel.add(crearLabel(label1), gbc);

            gbc.gridx = 1;
            gbc.gridwidth = 1;
            panel.add(field1, gbc);
        }

        if (!label2.isEmpty() && field2 != null) {
            gbc.gridx = 2;
            panel.add(crearLabel(label2), gbc);

            gbc.gridx = 3;
            panel.add(field2, gbc);
        }
    }

    // === Funcionalidad ===

    private void cargarProveedores(Conexion conexion) {
        try (Connection con = conexion.getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT nombre FROM proveedor");
            cbProveedor.removeAllItems();
            while (rs.next()) {
                cbProveedor.addItem(rs.getString("nombre"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar proveedores: " + e.getMessage());
        }
    }

    // En cargarProductos() (ya estaba bien)
    private void cargarProductos(Conexion conexion) {
        modeloTabla.setRowCount(0);
        try (Connection con = conexion.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM producto");
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                        rs.getInt("idProducto"), rs.getString("codigo"),
                        rs.getString("nombre"), rs.getString("proveedor"),
                        rs.getInt("cantidad"), rs.getDouble("precio")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar productos: " + e.getMessage());
        }
    }


    private void guardarProducto(Conexion conexion) {
        try (Connection con = conexion.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO producto (codigo, nombre, proveedor, cantidad, precio) VALUES (?, ?, ?, ?, ?)"
            );
            ps.setString(1, txtCodigo.getText());
            ps.setString(2, txtDescripcion.getText());
            ps.setString(3, (String) cbProveedor.getSelectedItem());
            ps.setInt(4, Integer.parseInt(txtCantidad.getText()));
            ps.setDouble(5, Double.parseDouble(txtPrecio.getText()));
            ps.executeUpdate();

            // Mostrar mensaje
            JOptionPane.showMessageDialog(this, "Producto guardado correctamente.");

            // ✅ Limpiar tabla antes de recargar
            modeloTabla.setRowCount(0);

            // Recargar tabla con datos actualizados
            cargarProductos(conexion);

            // ✅ Limpiar campos del formulario
            txtCodigo.setText("");
            txtDescripcion.setText("");
            txtCantidad.setText("");
            txtPrecio.setText("");
            cbProveedor.setSelectedIndex(0);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
        }
    }


    private void eliminarProducto(Conexion conexion) {
        int fila = tablaProductos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar.");
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        try (Connection con = conexion.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM producto WHERE idProducto = ?");
            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");

            // ✅ Limpiar tabla y recargar
            modeloTabla.setRowCount(0);
            cargarProductos(conexion);

            // ✅ Limpiar campos del formulario
            txtCodigo.setText("");
            txtDescripcion.setText("");
            txtCantidad.setText("");
            txtPrecio.setText("");
            cbProveedor.setSelectedIndex(0);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }


    // En editarProducto()
    private void editarProducto(Conexion conexion) {
        int fila = tablaProductos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para editar.");
            return;
        }
        int id = (int) modeloTabla.getValueAt(fila, 0);
        try (Connection con = conexion.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE producto SET codigo=?, nombre=?, proveedor=?, cantidad=?, precio=? WHERE idProducto=?"
            );
            ps.setString(1, txtCodigo.getText());
            ps.setString(2, txtDescripcion.getText());
            ps.setString(3, (String) cbProveedor.getSelectedItem());
            ps.setInt(4, Integer.parseInt(txtCantidad.getText()));
            ps.setDouble(5, Double.parseDouble(txtPrecio.getText()));
            ps.setInt(6, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");

            // ✅ Limpiar tabla y recargar
            modeloTabla.setRowCount(0);
            cargarProductos(conexion);

            // ✅ Limpiar campos del formulario
            txtCodigo.setText("");
            txtDescripcion.setText("");
            txtCantidad.setText("");
            txtPrecio.setText("");
            cbProveedor.setSelectedIndex(0);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al editar: " + e.getMessage());
        }
    }

}
