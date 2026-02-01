package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import Modelo.Cliente;
import Modelo.ClienteDAO;
import Modelo.Eventos;

public class Natural extends JFrame {

    private JTextField txtDniCliente, txtNombreCliente, txtTelefonoCliente, txtDireccionCliente, txtRazonSocial;
    private JButton btnGuardarCliente, btnCancelarCliente;

    Cliente cl = new Cliente();
    ClienteDAO client = new ClienteDAO();
    Eventos event = new Eventos();

    public Natural() {
        setTitle("Registro de Cliente Natural");
        setSize(520, 560);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 245, 255));
        getContentPane().add(panel);

        JLabel lblTitulo = new JLabel("REGISTRO DE CLIENTE NATURAL", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(50, 20, 400, 30);
        panel.add(lblTitulo);

        int y = 70, sep = 45;

        txtDniCliente = createField(panel, "DNI:", 50, y += sep, font);
        txtNombreCliente = createField(panel, "Nombre:", 50, y += sep, font);
        txtTelefonoCliente = createField(panel, "Teléfono:", 50, y += sep, font);
        txtDireccionCliente = createField(panel, "Dirección:", 50, y += sep, font);
        txtRazonSocial = createField(panel, "Razón Social:", 50, y += sep, font);

        // Validaciones
        txtDniCliente.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent evt) { event.numberKeyPress(evt); } });
        txtNombreCliente.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent evt) { event.textKeyPress(evt); } });
        txtTelefonoCliente.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent evt) { event.numberKeyPress(evt); } });
        txtDireccionCliente.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent evt) { event.textKeyPress(evt); } });
        txtRazonSocial.addKeyListener(new KeyAdapter() { public void keyTyped(KeyEvent evt) { event.textKeyPress(evt); } });

        // Botones
        btnGuardarCliente = new JButton("Guardar");
        btnCancelarCliente = new JButton("Cancelar");

        estilizarBoton(btnGuardarCliente, new Color(76, 175, 80));
        estilizarBoton(btnCancelarCliente, new Color(244, 67, 54));

        btnGuardarCliente.setBounds(100, y + sep, 140, 42);
        btnCancelarCliente.setBounds(260, y + sep, 140, 42);

        panel.add(btnGuardarCliente);
        panel.add(btnCancelarCliente);

        // Acciones
        btnGuardarCliente.addActionListener(e -> guardarCliente());
        btnCancelarCliente.addActionListener(e -> dispose());
    }

    private JTextField createField(JPanel panel, String label, int x, int y, Font font) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(x, y, 120, 25);
        lbl.setFont(font);
        panel.add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(x + 130, y, 290, 30);
        txt.setFont(font);
        panel.add(txt);

        return txt;
    }

    private void estilizarBoton(JButton btn, Color colorFondo) {
        btn.setBackground(colorFondo);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createLineBorder(colorFondo.darker(), 2));
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void guardarCliente() {
        if (!txtDniCliente.getText().isEmpty() &&
                !txtNombreCliente.getText().isEmpty() &&
                !txtTelefonoCliente.getText().isEmpty() &&
                !txtDireccionCliente.getText().isEmpty()) {

            cl.setDni(Integer.parseInt(txtDniCliente.getText()));
            cl.setNombre(txtNombreCliente.getText());
            cl.setTelefono(Integer.parseInt(txtTelefonoCliente.getText()));
            cl.setDireccion(txtDireccionCliente.getText());
            cl.setRazon(txtRazonSocial.getText());

            client.RegistrarCliente(cl);
            limpiarCliente();
            JOptionPane.showMessageDialog(this, "Cliente Registrado Correctamente");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Completa todos los campos");
        }
    }

    private void limpiarCliente() {
        txtDniCliente.setText("");
        txtNombreCliente.setText("");
        txtTelefonoCliente.setText("");
        txtDireccionCliente.setText("");
        txtRazonSocial.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Natural().setVisible(true));
    }
}
