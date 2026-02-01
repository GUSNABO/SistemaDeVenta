package Vista;

import Modelo.Conexion;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PanelConfig extends JPanel {

    private JTextField txtRuc, txtNombre, txtTelefono, txtDireccion, txtRazon;
    private JButton btnActualizar;

    public PanelConfig() {
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(20, 30, 20, 30));
        setBackground(Color.WHITE);

        add(crearPanelTitulo(), BorderLayout.NORTH);
        add(crearPanelFormulario(), BorderLayout.CENTER);
        add(crearPanelBoton(), BorderLayout.SOUTH);

        cargarDatosEmpresa();
        btnActualizar.addActionListener(e -> actualizarDatos());
    }

    private JPanel crearPanelTitulo() {
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(Color.WHITE);
        JLabel lblTitulo = new JLabel("CONFIGURACIÓN DE LA EMPRESA");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(30, 60, 180));
        panelTitulo.add(lblTitulo);
        return panelTitulo;
    }

    private JPanel crearPanelFormulario() {
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(new Color(245, 248, 255));
        panelFormulario.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 220, 255), 1, true),
                new EmptyBorder(30, 50, 30, 50)  // ← aumentamos espacio horizontal
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 16, 12, 16);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        txtRuc = crearCampoTexto();
        txtNombre = crearCampoTexto();
        txtTelefono = crearCampoTexto();
        txtDireccion = crearCampoTexto();
        txtRazon = crearCampoTexto();

        int y = 0;
        agregarCampo(panelFormulario, gbc, y++, "RUC:", txtRuc, "Nombre:", txtNombre);
        agregarCampo(panelFormulario, gbc, y++, "Dirección:", txtDireccion, "Teléfono:", txtTelefono);
        agregarCampo(panelFormulario, gbc, y++, "", null, "Razón Social:", txtRazon);

        return panelFormulario;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String label1, JTextField field1, String label2, JTextField field2) {
        gbc.gridy = fila;

        if (!label1.isEmpty()) {
            gbc.gridx = 0;
            gbc.gridwidth = 1;
            gbc.weightx = 0.1;
            panel.add(crearLabel(label1), gbc);

            gbc.gridx = 1;
            gbc.gridwidth = 2; // MÁS ancho para campo izquierdo
            gbc.weightx = 0.9;
            panel.add(field1, gbc);
        }

        if (!label2.isEmpty()) {
            gbc.gridx = 3;
            gbc.gridwidth = 1;
            gbc.weightx = 0.1;
            panel.add(crearLabel(label2), gbc);

            gbc.gridx = 4;
            gbc.gridwidth = 1;
            gbc.weightx = 0.5;
            panel.add(field2, gbc);
        }
    }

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

    private JPanel crearPanelBoton() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        btnActualizar = new JButton("ACTUALIZAR");
        btnActualizar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnActualizar.setForeground(Color.BLACK);
        btnActualizar.setBackground(new Color(0, 120, 255));
        btnActualizar.setFocusPainted(false);
        btnActualizar.setBorder(BorderFactory.createLineBorder(new Color(0, 90, 200), 1, true));
        btnActualizar.setPreferredSize(new Dimension(160, 40));
        panel.add(btnActualizar);
        return panel;
    }

    private void cargarDatosEmpresa() {
        try (Connection con = new Conexion().getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM config LIMIT 1");
            if (rs.next()) {
                txtRuc.setText(rs.getString("ruc"));
                txtNombre.setText(rs.getString("nombre"));
                txtTelefono.setText(rs.getString("telefono"));
                txtDireccion.setText(rs.getString("direccion"));
                txtRazon.setText(rs.getString("razon"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + ex.getMessage());
        }
    }

    private void actualizarDatos() {
        try (Connection con = new Conexion().getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE config SET ruc=?, nombre=?, telefono=?, direccion=?, razon=?");
            ps.setString(1, txtRuc.getText());
            ps.setString(2, txtNombre.getText());
            ps.setString(3, txtTelefono.getText());
            ps.setString(4, txtDireccion.getText());
            ps.setString(5, txtRazon.getText());

            int res = ps.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(this, "Datos actualizados correctamente.");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudieron actualizar los datos.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage());
        }
    }
}
