package Vista;

import Modelo.Conexion;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PanelNuevaVentana extends JPanel {

    private JTextField txtCodigo, txtDescripcion, txtCantidad, txtPrecio, txtStock;
    private JTextField txtDni, txtNombre, txtTelefono, txtRazon, txtDireccion;
    private JLabel lblTotal;
    private JTable tablaVenta;
    private DefaultTableModel modeloTabla;
    private JButton btnAgregar, btnFactura, btnBoleta;
    private double totalPagar = 0.0;

    public PanelNuevaVentana() {
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(Color.WHITE);

        Conexion conexion = new Conexion();

        JPanel panelIngreso = crearPanelProducto(conexion);
        add(panelIngreso, BorderLayout.NORTH);

        JScrollPane scrollTabla = crearTablaProductos();
        add(scrollTabla, BorderLayout.CENTER);

        JPanel panelInferior = crearPanelInferior();
        add(panelInferior, BorderLayout.SOUTH);
    }

    private JPanel crearPanelProducto(Conexion conexion) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 255));
        panel.setBorder(new TitledBorder(new LineBorder(new Color(180, 180, 255), 1), "Producto", TitledBorder.LEFT, TitledBorder.TOP));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtCodigo = new JTextField(10);
        txtDescripcion = new JTextField(15);
        txtCantidad = new JTextField(5);
        txtPrecio = new JTextField(7);
        txtStock = new JTextField(7);

        btnAgregar = new JButton("Agregar");
        estilizarBoton(btnAgregar, new Color(76, 175, 80));
        btnAgregar.setEnabled(true); // después de aplicar el estilo

        gbc.gridy = 0; gbc.gridx = 0; panel.add(new JLabel("Código:"), gbc);
        gbc.gridx = 1; panel.add(txtCodigo, gbc);
        gbc.gridx = 2; panel.add(new JLabel("Descripción:"), gbc);
        gbc.gridx = 3; panel.add(txtDescripcion, gbc);

        gbc.gridy = 1; gbc.gridx = 0; panel.add(new JLabel("Cantidad:"), gbc);
        gbc.gridx = 1; panel.add(txtCantidad, gbc);
        gbc.gridx = 2; panel.add(new JLabel("Precio:"), gbc);
        gbc.gridx = 3; panel.add(txtPrecio, gbc);
        gbc.gridx = 4; panel.add(new JLabel("Stock:"), gbc);
        gbc.gridx = 5; panel.add(txtStock, gbc);

        gbc.gridy = 2; gbc.gridx = 5; panel.add(btnAgregar, gbc);

        txtCodigo.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String codigo = txtCodigo.getText();
                if (!codigo.isEmpty()) {
                    try (Connection con = conexion.getConnection()) {
                        PreparedStatement ps = con.prepareStatement("SELECT * FROM producto WHERE codigo = ?");
                        ps.setString(1, codigo);
                        ResultSet rs = ps.executeQuery();
                        if (rs.next()) {
                            txtDescripcion.setText(rs.getString("nombre"));
                            txtPrecio.setText(rs.getString("precio"));
                            txtStock.setText(rs.getString("cantidad"));
                        } else {
                            txtDescripcion.setText("");
                            txtPrecio.setText("");
                            txtStock.setText("");
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });

        btnAgregar.addActionListener(e -> agregarProducto());

        return panel;
    }

    private JScrollPane crearTablaProductos() {
        String[] columnas = {"Código", "Descripción", "Cantidad", "Precio", "Total"};
        modeloTabla = new DefaultTableModel(null, columnas);
        tablaVenta = new JTable(modeloTabla);
        tablaVenta.setRowHeight(28);
        tablaVenta.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        tablaVenta.setGridColor(new Color(200, 200, 200));
        tablaVenta.setShowHorizontalLines(true);
        tablaVenta.setShowVerticalLines(false);

        JScrollPane scrollTabla = new JScrollPane(tablaVenta);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Detalle de Productos"));
        return scrollTabla;
    }

    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel panelCliente = new JPanel(new GridBagLayout());
        panelCliente.setBorder(new TitledBorder("Datos del Cliente"));
        panelCliente.setBackground(new Color(245, 245, 255));

        txtDni = new JTextField(10);
        txtNombre = new JTextField(10);
        txtTelefono = new JTextField(10);
        txtRazon = new JTextField(10);
        txtDireccion = new JTextField(10);
        lblTotal = new JLabel("S/ 0.0");
        lblTotal.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; panelCliente.add(new JLabel("DNI/RUC:"), g);
        g.gridx = 1; panelCliente.add(txtDni, g);
        g.gridx = 2; panelCliente.add(new JLabel("Nombre:"), g);
        g.gridx = 3; panelCliente.add(txtNombre, g);

        g.gridx = 0; g.gridy = 1; panelCliente.add(new JLabel("Teléfono:"), g);
        g.gridx = 1; panelCliente.add(txtTelefono, g);
        g.gridx = 2; panelCliente.add(new JLabel("Razón Social:"), g);
        g.gridx = 3; panelCliente.add(txtRazon, g);

        g.gridx = 0; g.gridy = 2; panelCliente.add(new JLabel("Dirección:"), g);
        g.gridx = 1; panelCliente.add(txtDireccion, g);
        g.gridx = 2; panelCliente.add(new JLabel("Total a Pagar:"), g);
        g.gridx = 3; panelCliente.add(lblTotal, g);

        panel.add(panelCliente, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        btnFactura = new JButton("Emitir Factura");
        btnBoleta = new JButton("Emitir Boleta");
        estilizarBoton(btnFactura, new Color(33, 150, 243));
        estilizarBoton(btnBoleta, new Color(255, 152, 0));
        btnFactura.setEnabled(true);
        btnBoleta.setEnabled(true);

        btnFactura.addActionListener(e -> generarPdf("Factura"));
        btnBoleta.addActionListener(e -> generarPdf("Boleta"));

        panelBotones.add(btnFactura);
        panelBotones.add(btnBoleta);
        panel.add(panelBotones, BorderLayout.SOUTH);

        txtDni.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) buscarCliente();
            }
        });

        return panel;
    }

    private void estilizarBoton(JButton btn, Color colorFondo) {
        btn.setBackground(colorFondo);
        btn.setForeground(Color.BLACK); // letras más visibles
        btn.setFocusPainted(false);
        btn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(170, 40));
        btn.setBorder(BorderFactory.createLineBorder(colorFondo.darker(), 2));
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
    }
    private void cargarDatosProducto(String codigo) {
        if (!codigo.isEmpty()) {
            try (Connection con = new Conexion().getConnection()) {
                PreparedStatement ps = con.prepareStatement("SELECT * FROM producto WHERE codigo = ?");
                ps.setString(1, codigo);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    txtDescripcion.setText(rs.getString("nombre"));
                    txtPrecio.setText(rs.getString("precio"));
                    txtStock.setText(rs.getString("cantidad"));
                } else {
                    txtDescripcion.setText("");
                    txtPrecio.setText("");
                    txtStock.setText("");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }



    private void agregarProducto() {
        try {
            String codigo = txtCodigo.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            String precioStr = txtPrecio.getText().trim();
            String cantidadStr = txtCantidad.getText().trim();
            String stockStr = txtStock.getText().trim();

            // Validaciones básicas
            if (codigo.isEmpty() || descripcion.isEmpty() || precioStr.isEmpty() || cantidadStr.isEmpty() || stockStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Complete todos los campos del producto.");
                return;
            }

            int cantidadIngresada = Integer.parseInt(cantidadStr);
            int stockDisponible = Integer.parseInt(stockStr);
            double precio = Double.parseDouble(precioStr);

            if (cantidadIngresada <= 0) {
                JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor a cero.");
                return;
            }

            if (cantidadIngresada > stockDisponible) {
                JOptionPane.showMessageDialog(null, "Stock insuficiente.");
                return;
            }

            boolean productoExiste = false;

            // Buscar si el producto ya está en la tabla
            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                String codigoTabla = modeloTabla.getValueAt(i, 0).toString();
                if (codigoTabla.equals(codigo)) {
                    // Ya existe: sumar cantidades y actualizar total
                    int cantidadActual = Integer.parseInt(modeloTabla.getValueAt(i, 2).toString());
                    int nuevaCantidad = cantidadActual + cantidadIngresada;
                    double nuevoTotal = nuevaCantidad * precio;

                    modeloTabla.setValueAt(nuevaCantidad, i, 2);
                    modeloTabla.setValueAt(nuevoTotal, i, 4);

                    productoExiste = true;
                    break;
                }
            }

            if (!productoExiste) {
                double total = cantidadIngresada * precio;
                Object[] fila = {codigo, descripcion, cantidadIngresada, precio, total};
                modeloTabla.addRow(fila);
            }

            // Actualizar el stock en base de datos
            try (Connection con = new Conexion().getConnection()) {
                PreparedStatement ps = con.prepareStatement("UPDATE producto SET cantidad = cantidad - ? WHERE codigo = ?");
                ps.setInt(1, cantidadIngresada);
                ps.setString(2, codigo);
                ps.executeUpdate();
            }

            // Refrescar el stock en el campo txtStock
            cargarDatosProducto(codigo);

            // Actualizar total a pagar
            totalPagar += cantidadIngresada * precio;
            lblTotal.setText("S/ " + String.format("%.2f", totalPagar));

            // Limpiar solo la cantidad para ingresar más rápido
            txtCantidad.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Ingrese valores numéricos válidos.");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al actualizar stock: " + ex.getMessage());
        }
    }



    private void buscarCliente() {
        String doc = txtDni.getText().trim();
        if (!doc.isEmpty()) {
            String sql = (doc.length() == 8) ? "SELECT * FROM cliente WHERE dni = ?" :
                    (doc.length() == 11) ? "SELECT * FROM cliente WHERE ruc = ?" : "";
            if (sql.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Número de documento inválido.");
                return;
            }
            try (Connection con = new Conexion().getConnection()) {
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, doc);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    txtNombre.setText(rs.getString("nombre"));
                    txtTelefono.setText(rs.getString("telefono"));
                    txtRazon.setText(rs.getString("razon"));
                    txtDireccion.setText(rs.getString("direccion"));
                } else {
                    JOptionPane.showMessageDialog(null, "Cliente no encontrado.");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error al buscar cliente: " + ex.getMessage());
            }
        }
    }

    private void generarPdf(String tipo) {
        try {
            int id = (int)(Math.random() * 10000);
            File file = new File("src/pdf/" + tipo + id + ".pdf");
            FileOutputStream archivo = new FileOutputStream(file);
            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();

            // === Estilos de fuente ===
            com.itextpdf.text.Font tituloFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 16, com.itextpdf.text.Font.BOLD, BaseColor.DARK_GRAY);
            com.itextpdf.text.Font normalFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 11);
            com.itextpdf.text.Font headerFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 12, com.itextpdf.text.Font.BOLD, BaseColor.WHITE);
            BaseColor azulEncabezado = new BaseColor(0, 102, 204);

            // === Título ===
            Paragraph titulo = new Paragraph(tipo.toUpperCase() + " N° " + id, tituloFont);
            titulo.setAlignment(Paragraph.ALIGN_CENTER);
            titulo.setSpacingAfter(10);
            doc.add(titulo);

            // === Fecha ===
            String fechaActual = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
            Paragraph fecha = new Paragraph("Fecha: " + fechaActual, normalFont);
            fecha.setAlignment(Paragraph.ALIGN_RIGHT);
            fecha.setSpacingAfter(10);
            doc.add(fecha);

            // === Tabla de cliente ===
            PdfPTable tablaCliente = new PdfPTable(2);
            tablaCliente.setWidthPercentage(100);
            tablaCliente.setSpacingBefore(10);
            tablaCliente.setSpacingAfter(10);
            tablaCliente.setWidths(new int[]{1, 3});

            tablaCliente.addCell(new PdfPCell(new Paragraph("Cliente:", normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph(txtNombre.getText(), normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph("DNI/RUC:", normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph(txtDni.getText(), normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph("Teléfono:", normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph(txtTelefono.getText(), normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph("Razón Social:", normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph(txtRazon.getText(), normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph("Dirección:", normalFont)));
            tablaCliente.addCell(new PdfPCell(new Paragraph(txtDireccion.getText(), normalFont)));

            doc.add(tablaCliente);

            // === Tabla de productos ===
            PdfPTable tablaProductos = new PdfPTable(5);
            tablaProductos.setWidthPercentage(100);
            tablaProductos.setSpacingBefore(10);
            tablaProductos.setWidths(new float[]{2, 4, 2, 2, 2});

            String[] encabezados = {"Código", "Descripción", "Cantidad", "Precio", "Total"};
            for (String encabezado : encabezados) {
                PdfPCell celda = new PdfPCell(new Paragraph(encabezado, headerFont));
                celda.setBackgroundColor(azulEncabezado);
                celda.setPadding(6);
                tablaProductos.addCell(celda);
            }

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                for (int j = 0; j < modeloTabla.getColumnCount(); j++) {
                    Object valor = modeloTabla.getValueAt(i, j);
                    tablaProductos.addCell(new PdfPCell(new Paragraph(valor.toString(), normalFont)));
                }
            }

            doc.add(tablaProductos);

            // === Total general ===
            com.itextpdf.text.Font totalFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 13, com.itextpdf.text.Font.BOLD);
            Paragraph total = new Paragraph("Total a pagar: S/ " + String.format("%.2f", totalPagar), totalFont);
            total.setAlignment(Paragraph.ALIGN_RIGHT);
            total.setSpacingBefore(10);
            doc.add(total);

            // === Mensaje final ===
            Paragraph agradecimiento = new Paragraph("Gracias por su preferencia.", normalFont);
            agradecimiento.setAlignment(Paragraph.ALIGN_CENTER);
            agradecimiento.setSpacingBefore(20);
            doc.add(agradecimiento);

            doc.close();
            archivo.close();
            Desktop.getDesktop().open(file);

            // === Limpiar campos ===
            modeloTabla.setRowCount(0);
            txtCodigo.setText(""); txtDescripcion.setText(""); txtCantidad.setText(""); txtPrecio.setText(""); txtStock.setText("");
            txtDni.setText(""); txtNombre.setText(""); txtTelefono.setText(""); txtRazon.setText(""); txtDireccion.setText("");
            lblTotal.setText("S/ 0.0");
            totalPagar = 0.0;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al generar PDF: " + e.getMessage());
        }
    }

}
