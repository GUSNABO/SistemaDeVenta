package Vista;

import Modelo.Conexion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Juridica extends JFrame {

    private JTextField txtRuc, txtNombre, txtTelefono, txtRazon, txtDireccion;
    private JButton btnGuardar, btnCancelar;

    public Juridica() {
        setTitle("Registro de Cliente Jurídico");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        Font font = new Font("Segoe UI", Font.PLAIN, 14);
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 255));
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(180, 180, 255)), "Datos de Persona Jurídica"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtRuc = new JTextField(18);
        txtNombre = new JTextField(18);
        txtTelefono = new JTextField(18);
        txtRazon = new JTextField(18);
        txtDireccion = new JTextField(18);

        // Campos
        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("RUC:"), gbc);
        gbc.gridx = 1; panel.add(txtRuc, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1; panel.add(txtNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1; panel.add(txtTelefono, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("Razón Social:"), gbc);
        gbc.gridx = 1; panel.add(txtRazon, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1; panel.add(txtDireccion, gbc);

        // Botones
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        estilizarBoton(btnGuardar, new Color(76, 175, 80));
        estilizarBoton(btnCancelar, new Color(244, 67, 54));

        gbc.gridx = 0; gbc.gridy = 5; panel.add(btnGuardar, gbc);
        gbc.gridx = 1; panel.add(btnCancelar, gbc);

        add(panel);

        // Acciones
        btnGuardar.addActionListener(e -> guardarCliente());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void estilizarBoton(JButton btn, Color colorFondo) {
        btn.setBackground(colorFondo);
        btn.setForeground(Color.BLACK); // ✅ Texto visible en cualquier fondo
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(170, 42));
        btn.setBorder(BorderFactory.createLineBorder(colorFondo.darker(), 2));
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
    }

    private void guardarCliente() {
        String ruc = txtRuc.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String razon = txtRazon.getText().trim();
        String direccion = txtDireccion.getText().trim();

        if (ruc.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "RUC y Nombre son obligatorios.");
            return;
        }

        try (Connection con = new Conexion().getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO cliente (dni, nombre, telefono, direccion, razon) VALUES (?, ?, ?, ?, ?)");
            ps.setString(1, ruc);
            ps.setString(2, nombre);
            ps.setString(3, telefono);
            ps.setString(4, direccion);
            ps.setString(5, razon);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Cliente jurídico registrado correctamente.");
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Juridica().setVisible(true));
    }
}
