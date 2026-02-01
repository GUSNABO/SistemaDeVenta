package Vista;

import Modelo.Conexion;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import com.itextpdf.text.Image; // <-- Import correcto


public class PanelVentas extends JPanel {

    private JTable tablaVentas;
    private DefaultTableModel modeloTabla;
    private JButton btnEliminar, btnPDF;

    public PanelVentas() {
        setLayout(new BorderLayout(20, 20));
        setBorder(new EmptyBorder(20, 30, 20, 30));
        setBackground(Color.WHITE);

        // === Título ===
        JLabel lblTitulo = new JLabel("Historial de Ventas");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(30, 60, 180));

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Color.WHITE);
        panelSuperior.add(lblTitulo, BorderLayout.WEST);

        // === Botones ===
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setBackground(Color.WHITE);
        btnEliminar = crearBoton("🗑️ Eliminar Venta");
        btnPDF = crearBoton("📄 Generar PDF");
        panelBotones.add(btnEliminar);
        panelBotones.add(btnPDF);
        panelSuperior.add(panelBotones, BorderLayout.EAST);

        add(panelSuperior, BorderLayout.NORTH);

        // === Tabla de ventas ===
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Cliente", "DNI/RUC", "Total", "Fecha"}, 0);
        tablaVentas = new JTable(modeloTabla);
        tablaVentas.setRowHeight(28);
        tablaVentas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(tablaVentas);
        scroll.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(200, 220, 255), 1, true),
                "Listado de Ventas",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 14),
                new Color(30, 60, 180)
        ));
        add(scroll, BorderLayout.CENTER);

        // === Acciones ===
        btnEliminar.addActionListener(e -> eliminarVenta());
        btnPDF.addActionListener(e -> generarPDF());

        cargarVentas();
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(0, 120, 255));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(new Color(0, 90, 200), 1, true));
        boton.setPreferredSize(new Dimension(160, 35));
        return boton;
    }

    private void cargarVentas() {
        modeloTabla.setRowCount(0);
        try (Connection con = new Conexion().getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM venta");
            while (rs.next()) {
                modeloTabla.addRow(new Object[]{
                        rs.getInt("idVenta"),
                        rs.getString("cliente"),
                        rs.getString("vendedor"),
                        rs.getDouble("total"),
                        rs.getString("fecha")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar ventas: " + e.getMessage());
        }
    }

    private void eliminarVenta() {
        int fila = tablaVentas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione una fila para eliminar.");
            return;
        }

        int id = (int) modeloTabla.getValueAt(fila, 0);
        int confirm = JOptionPane.showConfirmDialog(null, "¿Eliminar la venta con ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection con = new Conexion().getConnection()) {
                Statement st = con.createStatement();
                st.executeUpdate("DELETE FROM venta WHERE idVenta = " + id);
                JOptionPane.showMessageDialog(null, "Venta eliminada correctamente.");
                cargarVentas();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
            }
        }
    }

    private void generarPDF() {
        try {
            String ruta = System.getProperty("user.home") + "/Desktop/HistorialVentas.pdf";
            Document doc = new Document();
            PdfWriter.getInstance(doc, new FileOutputStream(ruta));
            doc.open();

            // === Título ===
            com.itextpdf.text.Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.DARK_GRAY);
            Paragraph titulo = new Paragraph("Historial de Ventas", tituloFont);
            titulo.setAlignment(Paragraph.ALIGN_CENTER);
            titulo.setSpacingBefore(10);
            titulo.setSpacingAfter(10);
            doc.add(titulo);

            // === Línea separadora ===
            Paragraph linea = new Paragraph("_____________________________________________________________\n\n");
            linea.setAlignment(Paragraph.ALIGN_CENTER);
            doc.add(linea);

            // === Tabla ===
            PdfPTable tabla = new PdfPTable(5);
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(10);
            tabla.setWidths(new int[]{1, 3, 3, 2, 3});

            com.itextpdf.text.Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
            BaseColor azulHeader = new BaseColor(0, 102, 204);

            String[] headers = {"ID", "Cliente", "DNI/RUC", "Total", "Fecha"};
            for (String h : headers) {
                PdfPCell celda = new PdfPCell(new Paragraph(h, headerFont));
                celda.setBackgroundColor(azulHeader);
                celda.setPadding(8);
                tabla.addCell(celda);
            }

            com.itextpdf.text.Font cuerpoFont = FontFactory.getFont(FontFactory.HELVETICA, 11);
            double totalGeneral = 0;

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                for (int j = 0; j < modeloTabla.getColumnCount(); j++) {
                    Object valor = modeloTabla.getValueAt(i, j);
                    tabla.addCell(new PdfPCell(new Paragraph(valor.toString(), cuerpoFont)));

                    if (j == 3) { // Columna 'Total'
                        try {
                            totalGeneral += Double.parseDouble(valor.toString());
                        } catch (NumberFormatException ignored) {}
                    }
                }
            }

            doc.add(tabla);

            // === Total general ===
            com.itextpdf.text.Font totalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.BLACK);
            Paragraph totalFinal = new Paragraph("TOTAL GENERAL: S/ " + String.format("%.2f", totalGeneral), totalFont);
            totalFinal.setAlignment(Paragraph.ALIGN_RIGHT);
            totalFinal.setSpacingBefore(15);
            doc.add(totalFinal);

            doc.close();

            Desktop.getDesktop().open(new java.io.File(ruta));
            JOptionPane.showMessageDialog(null, "PDF generado correctamente en tu escritorio.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al generar PDF: " + e.getMessage());
        }
    }
}
