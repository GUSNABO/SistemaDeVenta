package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PanelSalir extends JPanel {

    public PanelSalir() {
        // Diseño limpio estilo botón
        setOpaque(true);
        setBackground(new Color(240, 240, 240));
        setPreferredSize(new Dimension(40, 40));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setLayout(new BorderLayout());

        // Ícono de salir (puedes usar un texto, imagen o símbolo Unicode)
        JLabel iconoSalir = new JLabel("⎋", SwingConstants.CENTER); // o usa una imagen si prefieres
        iconoSalir.setFont(new Font("SansSerif", Font.BOLD, 18));
        iconoSalir.setForeground(Color.DARK_GRAY);

        add(iconoSalir, BorderLayout.CENTER);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Cierra la ventana actual
                Window ventana = SwingUtilities.getWindowAncestor(PanelSalir.this);
                if (ventana != null) {
                    ventana.dispose();
                }
                // Abre Login
                new Login().setVisible(true);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(new Color(220, 220, 220));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(new Color(240, 240, 240));
            }
        });
    }
}
