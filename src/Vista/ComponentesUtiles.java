
package Vista;

import javax.swing.*;
import java.awt.*;

public class ComponentesUtiles {

    // Estilizar botones
    public static void estilizarBoton(JButton boton, Color fondo, Color texto) {
        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setFocusPainted(false);
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
    }

    // Validar campos vacíos
    public static boolean validarCamposVacios(JTextField... campos) {
        for (JTextField campo : campos) {
            if (campo.getText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    // Mostrar mensaje con tipo
    public static void mostrarMensaje(String mensaje, int tipo) {
        JOptionPane.showMessageDialog(null, mensaje, "Sistema InfoSystem", tipo);
    }

    // Formateo de moneda
    public static String formatoMoneda(double valor) {
        return "S/ " + String.format("%.2f", valor);
    }
}
