
package Vista;

import Modelo.Conexion;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PanelClientes extends JPanel {

    private JTextField txtDni, txtNombre, txtTelefono, txtRazon, txtDireccion;
    private JButton btnActualizar, btnEliminar, btnEditar;
    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;

    public PanelClientes() {
        setBackground(Color.WHITE);
        Conexion conexion = new Conexion();

        // Panel superior
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelSuperior.setBackground(Color.WHITE);
        JLabel lblTitulo = new JLabel("GESTIÓN DE CLIENTES");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(50, 75, 180));
        panelSuperior.add(lblTitulo);

        // Botones de tipo persona
        JPanel panelTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTipo.setBackground(Color.WHITE);
        JButton btnNatural = crearBoton("👤 Persona Natural");
        JButton btnJuridica = crearBoton("🏢 Persona Jurídica");
        btnActualizar = crearBoton("🔄 Actualizar Lista");
        panelTipo.add(btnNatural);
        panelTipo.add(btnJuridica);
        panelTipo.add(btnActualizar);

        btnNatural.addActionListener(e -> new Natural().setVisible(true));
        btnJuridica.addActionListener(e -> new Juridica().setVisible(true));
        btnActualizar.addActionListener(e -> cargarClientesDesdeBD());

        // Panel formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(new Color(245, 245, 250));
        panelFormulario.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 255), 1),
                "Datos del Cliente",
                  TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                new Color(50, 75, 180)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtDni = crearCampo();
        txtNombre = crearCampo();
        txtTelefono = crearCampo();
        txtRazon = crearCampo();
        txtDireccion = crearCampo();

        gbc.gridy = 0; gbc.gridx = 0; panelFormulario.add(crearLabel("DNI/RUC:"), gbc);
        gbc.gridx = 1; panelFormulario.add(txtDni, gbc);
        gbc.gridx = 2; panelFormulario.add(crearLabel("Nombre:"), gbc);
        gbc.gridx = 3; panelFormulario.add(txtNombre, gbc);

        gbc.gridy = 1; gbc.gridx = 0; panelFormulario.add(crearLabel("Teléfono:"), gbc);
        gbc.gridx = 1; panelFormulario.add(txtTelefono, gbc);
        gbc.gridx = 2; panelFormulario.add(crearLabel("Razón Social:"), gbc);
        gbc.gridx = 3; panelFormulario.add(txtRazon, gbc);

        gbc.gridy = 2; gbc.gridx = 0; panelFormulario.add(crearLabel("Dirección:"), gbc);
        gbc.gridx = 1; panelFormulario.add(txtDireccion, gbc);

        btnEditar = crearBoton("✏️ Editar");
        btnEliminar = crearBoton("🗑️ Eliminar");

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelAcciones.setBackground(new Color(245, 245, 250));
        panelAcciones.add(btnEditar);
        panelAcciones.add(btnEliminar);

        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 4;
        panelFormulario.add(panelAcciones, gbc);

        // Tabla de clientes
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "DNI", "Nombre", "Teléfono", "Razón", "Dirección"}, 0);
        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaClientes.setRowHeight(28);
        JScrollPane scrollTabla = new JScrollPane(tablaClientes);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Clientes Registrados"));

        // Contenedor principal
        JPanel contenedor = new JPanel();
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        contenedor.setBackground(Color.WHITE);
        contenedor.setBorder(new EmptyBorder(10, 20, 10, 20));
        contenedor.add(panelSuperior);
        contenedor.add(panelTipo);
        contenedor.add(Box.createVerticalStrut(10));
        contenedor.add(panelFormulario);
        contenedor.add(Box.createVerticalStrut(10));
        contenedor.add(scrollTabla);

        JScrollPane scrollPane = new JScrollPane(contenedor);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(null);
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);

        btnEditar.addActionListener(e -> editarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());

        tablaClientes.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaClientes.getSelectedRow();
                if (fila != -1) {
                    txtDni.setText(modeloTabla.getValueAt(fila, 1).toString());
                    txtNombre.setText(modeloTabla.getValueAt(fila, 2).toString());
                    txtTelefono.setText(modeloTabla.getValueAt(fila, 3).toString());
                    txtRazon.setText(modeloTabla.getValueAt(fila, 4).toString());
                    txtDireccion.setText(modeloTabla.getValueAt(fila, 5).toString());
                }
            }
        });

        cargarClientesDesdeBD();
    }

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        return label;
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setPreferredSize(new Dimension(250, 30));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return campo;
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setBackground(new Color(180, 215, 255));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(160, 40));
        return btn;
    }

    private void cargarClientesDesdeBD() {
        modeloTabla.setRowCount(0);
        try (Connection con = new Conexion().getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM cliente");
            int id = 1;
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                        id++, rs.getString("dni"), rs.getString("nombre"),
                        rs.getString("telefono"), rs.getString("razon"),
                        rs.getString("direccion")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar clientes: " + e.getMessage());
        }
    }

    private void editarCliente() {
        int fila = tablaClientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente para editar.");
            return;
        }
        try (Connection con = new Conexion().getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE cliente SET nombre=?, telefono=?, direccion=?, razon=? WHERE dni=?");
            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtTelefono.getText());
            ps.setString(3, txtDireccion.getText());
            ps.setString(4, txtRazon.getText());
            ps.setString(5, txtDni.getText());
            ps.executeUpdate();
            cargarClientesDesdeBD();
            limpiarCampos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
        }
    }

    private void eliminarCliente() {
        int fila = tablaClientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente para eliminar.");
            return;
        }
        String dni = modeloTabla.getValueAt(fila, 1).toString();
        try (Connection con = new Conexion().getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM cliente WHERE dni = ?");
            ps.setString(1, dni);
            ps.executeUpdate();
            cargarClientesDesdeBD();
            limpiarCampos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtDni.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtRazon.setText("");
        txtDireccion.setText("");
    }
}
