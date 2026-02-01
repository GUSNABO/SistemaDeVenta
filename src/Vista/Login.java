// Archivo: Login.java
package Vista;

import Modelo.LoginDAO;
import Modelo.login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
import java.util.Random;

public class Login extends JFrame {

    private JTextField txtCorreo;
    private JPasswordField txtPass;
    private JButton btnIniciar;
    private JCheckBox chkMostrarPass;
    private JCheckBox chkRecordarUsuario;
    private JCheckBox chkRecordarContrasena;
    private JLabel lblCaptchaImagen;
    private JTextField txtCaptchaInput;
    private JLabel lblIntentos;
    private JLabel lblCuentaRegresiva;
    private JLabel lblPrivacidad;

    private String captchaTexto;
    private static final int MAX_INTENTOS_MANUALES = 3;
    private int intentosManualesRestantes = MAX_INTENTOS_MANUALES;
    private boolean loginBloqueado = false;
    private Timer timerBloqueo;

    LoginDAO loginDAO = new LoginDAO();

    public Login() {
        initComponents();
        setLocationRelativeTo(null);
        cargarUsuarioRecordado();
        cargarContrasenaRecordada();
        setVisible(true);
    }

    private void generarCaptcha() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
        StringBuilder sb = new StringBuilder();
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        captchaTexto = sb.toString();
    }

    private BufferedImage generarImagenCaptcha(String texto) {
        int width = 170, height = 55;
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = img.createGraphics();

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        g2d.setFont(new Font("Segoe UI", Font.BOLD, 32));
        g2d.setColor(Color.BLACK);

        for (int i = 0; i < texto.length(); i++) {
            int x = 20 + i * 25;
            int y = 30 + new Random().nextInt(20);
            g2d.drawString(String.valueOf(texto.charAt(i)), x, y);
        }

        g2d.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < 15; i++) {
            int x1 = (int) (Math.random() * width);
            int y1 = (int) (Math.random() * height);
            int x2 = (int) (Math.random() * width);
            int y2 = (int) (Math.random() * height);
            g2d.drawLine(x1, y1, x2, y2);
        }

        g2d.dispose();
        return img;
    }

    private void validar() {
        if (loginBloqueado) {
            JOptionPane.showMessageDialog(this, "Has excedido el número máximo de intentos. Debes esperar 1 minuto.", "Login Bloqueado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String correo = txtCorreo.getText().trim();
        String pass = new String(txtPass.getPassword()).trim();
        String captchaIngresado = txtCaptchaInput.getText().trim();

        if (correo.isEmpty() || pass.isEmpty() || captchaIngresado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos");
            return;
        }

        if (!captchaIngresado.equalsIgnoreCase(captchaTexto)) {
            JOptionPane.showMessageDialog(this, "CAPTCHA incorrecto. Intenta de nuevo.");
            generarCaptcha();
            lblCaptchaImagen.setIcon(new ImageIcon(generarImagenCaptcha(captchaTexto)));
            txtCaptchaInput.setText("");
            return;
        }

        login lg = loginDAO.log(correo, pass);
        if (lg.getCorreo() != null) {
            JOptionPane.showMessageDialog(this, "Bienvenido, " + lg.getNombre());
            new Sistema().setVisible(true);
            dispose();
        } else {
            intentosManualesRestantes--;
            actualizarLabelIntentos();

            if (intentosManualesRestantes <= 0) {
                iniciarBloqueoDeLogin();
            } else {
                JOptionPane.showMessageDialog(this, "Correo o Contraseña incorrecta");
            }
        }
    }

    private void iniciarBloqueoDeLogin() {
        loginBloqueado = true;
        btnIniciar.setEnabled(false);
        txtCorreo.setText("");
        txtPass.setText("");
        txtCaptchaInput.setText("");
        lblCuentaRegresiva.setText("Bloqueado: espera 60 segundos…");

        JOptionPane.showMessageDialog(this, "Has excedido el número máximo de intentos. Login bloqueado por 1 minuto.", "Bloqueo de Seguridad", JOptionPane.ERROR_MESSAGE);

        final int[] segundosRestantes = {60};

        timerBloqueo = new Timer(1000, e -> {
            segundosRestantes[0]--;
            lblCuentaRegresiva.setText("Bloqueado: espera " + segundosRestantes[0] + " segundos…");

            if (segundosRestantes[0] <= 0) {
                loginBloqueado = false;
                intentosManualesRestantes = MAX_INTENTOS_MANUALES;
                actualizarLabelIntentos();
                lblCuentaRegresiva.setText("");
                btnIniciar.setEnabled(true);
                JOptionPane.showMessageDialog(this, "Ya puedes volver a intentar iniciar sesión.", "Login Desbloqueado", JOptionPane.INFORMATION_MESSAGE);
                timerBloqueo.stop();

                generarCaptcha();
                lblCaptchaImagen.setIcon(new ImageIcon(generarImagenCaptcha(captchaTexto)));
            }
        });

        timerBloqueo.start();
    }

    private void initComponents() {
        setTitle("Iniciar Sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 850);
        setResizable(false);

        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(58, 123, 213), 0, getHeight(), new Color(58, 96, 115));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelPrincipal.setLayout(new GridBagLayout());
        setContentPane(panelPrincipal);

        JPanel panelCentral = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 235));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                g2.dispose();
            }
        };
        panelCentral.setPreferredSize(new Dimension(520, 800));
        panelCentral.setBackground(new Color(255, 255, 255, 0));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        panelPrincipal.add(panelCentral);

        JLabel lblIcono = new JLabel();
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/Img/iniciar.png"));
            Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            lblIcono.setIcon(new ImageIcon(img));
        } catch (Exception ex) {
            lblIcono.setText("🔐");
            lblIcono.setFont(new Font("Segoe UI", Font.PLAIN, 50));
        }
        lblIcono.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        panelCentral.add(lblIcono, gbc);

        JLabel lblTitulo = new JLabel("Bienvenido");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitulo.setForeground(new Color(33, 37, 41));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy++;
        panelCentral.add(lblTitulo, gbc);

        JLabel lblCorreo = new JLabel("Correo Electrónico");
        lblCorreo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblCorreo.setForeground(Color.DARK_GRAY);
        gbc.gridy++;
        panelCentral.add(lblCorreo, gbc);

        txtCorreo = new JTextField();
        txtCorreo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtCorreo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        gbc.gridy++;
        panelCentral.add(txtCorreo, gbc);

        JLabel lblPass = new JLabel("Contraseña");
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblPass.setForeground(Color.DARK_GRAY);
        gbc.gridy++;
        panelCentral.add(lblPass, gbc);

        txtPass = new JPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPass.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        gbc.gridy++;
        panelCentral.add(txtPass, gbc);

        chkMostrarPass = new JCheckBox("Mostrar contraseña");
        chkMostrarPass.setOpaque(false);
        chkMostrarPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        chkMostrarPass.addActionListener(e -> txtPass.setEchoChar(chkMostrarPass.isSelected() ? (char) 0 : '•'));

        chkRecordarUsuario = new JCheckBox("Recordar Correo");
        chkRecordarUsuario.setOpaque(false);
        chkRecordarUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        chkRecordarContrasena = new JCheckBox("Recordar contraseña");
        chkRecordarContrasena.setOpaque(false);
        chkRecordarContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel filaChecks1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        filaChecks1.setOpaque(false);
        filaChecks1.add(chkMostrarPass);
        filaChecks1.add(chkRecordarUsuario);


        JPanel filaChecks2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        filaChecks2.setOpaque(false);
        filaChecks2.add(chkRecordarContrasena);

        gbc.gridy++;
        panelCentral.add(filaChecks1, gbc);
        gbc.gridy++;
        panelCentral.add(filaChecks2, gbc);

        JLabel lblCaptcha = new JLabel("Ingrese el CAPTCHA");
        lblCaptcha.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblCaptcha.setForeground(Color.DARK_GRAY);
        gbc.gridy++;
        panelCentral.add(lblCaptcha, gbc);

        txtCaptchaInput = new JTextField();
        txtCaptchaInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtCaptchaInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        gbc.gridy++;
        panelCentral.add(txtCaptchaInput, gbc);

        generarCaptcha();
        lblCaptchaImagen = new JLabel(new ImageIcon(generarImagenCaptcha(captchaTexto)));
        lblCaptchaImagen.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy++;
        panelCentral.add(lblCaptchaImagen, gbc);

        btnIniciar = new JButton("Iniciar Sesión");
        btnIniciar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnIniciar.setBackground(new Color(0, 120, 215));
        btnIniciar.setFocusPainted(false);
        btnIniciar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gbc.gridy++;
        panelCentral.add(btnIniciar, gbc);

        lblIntentos = new JLabel("Intentos restantes: " + intentosManualesRestantes);
        lblIntentos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblIntentos.setForeground(Color.RED);
        lblIntentos.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy++;
        panelCentral.add(lblIntentos, gbc);

        lblPrivacidad = new JLabel();
        lblPrivacidad.setText("<html><center>Al iniciar sesión aceptas nuestra <a href=''>Política de Privacidad</a>.</center></html>");
        lblPrivacidad.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPrivacidad.setForeground(new Color(80, 80, 80));
        lblPrivacidad.setHorizontalAlignment(SwingConstants.CENTER);
        lblPrivacidad.setCursor(new Cursor(Cursor.HAND_CURSOR));

        GridBagConstraints gbcPrivacidad = new GridBagConstraints();
        gbcPrivacidad.gridx = 0;
        gbcPrivacidad.gridy = 12;
        gbcPrivacidad.insets = new Insets(0, 0, 10, 0);
        gbcPrivacidad.fill = GridBagConstraints.HORIZONTAL;
        gbcPrivacidad.anchor = GridBagConstraints.CENTER;
        gbcPrivacidad.weightx = 1.0;
        panelCentral.add(lblPrivacidad, gbcPrivacidad);

        lblPrivacidad.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Crear ventana emergente para política de privacidad
                JDialog dialog = new JDialog(Login.this, "Política de Privacidad", true);
                dialog.setSize(600, 450);
                dialog.setLocationRelativeTo(Login.this);

                JTextArea txtPolitica = new JTextArea();
                txtPolitica.setText(
                        "POLÍTICA DE PRIVACIDAD\n\n" +
                                "En cumplimiento de la legislación vigente en materia de protección de datos personales, " +
                                "le informamos que la información que nos proporcione será tratada con confidencialidad y " +
                                "utilizada exclusivamente para la gestión de acceso y administración de este sistema.\n\n" +

                                "Datos recolectados:\n" +
                                "- Nombre, correo electrónico, y credenciales de acceso.\n\n" +

                                "Finalidad del tratamiento:\n" +
                                "La información será utilizada para verificar su identidad, asegurar la seguridad " +
                                "del sistema y brindarle acceso personalizado.\n\n" +

                                "Confidencialidad y seguridad:\n" +
                                "Nos comprometemos a proteger sus datos mediante medidas técnicas y organizativas adecuadas " +
                                "para prevenir accesos no autorizados, alteraciones o divulgación.\n\n" +

                                "Derechos del usuario:\n" +
                                "Usted tiene derecho a acceder, rectificar o eliminar sus datos personales en cualquier momento, " +
                                "así como a limitar u oponerse a su tratamiento, contactándonos para ejercer dichos derechos.\n\n" +

                                "Al utilizar este sistema, usted acepta y consiente el tratamiento de sus datos conforme a esta política.\n\n" +

                                "Para mayor información o consultas sobre privacidad, por favor contáctenos.\n"
                );
                txtPolitica.setEditable(false);
                txtPolitica.setLineWrap(true);
                txtPolitica.setWrapStyleWord(true);
                txtPolitica.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                txtPolitica.setMargin(new Insets(10, 10, 10, 10));

                JScrollPane scroll = new JScrollPane(txtPolitica);
                scroll.setBorder(BorderFactory.createEmptyBorder());

                JPanel panelBoton = new JPanel();
                JButton btnCerrar = new JButton("Cerrar");
                btnCerrar.setFocusPainted(false);
                btnCerrar.addActionListener(ev -> dialog.dispose());
                panelBoton.add(btnCerrar);

                dialog.setLayout(new BorderLayout());
                dialog.add(scroll, BorderLayout.CENTER);
                dialog.add(panelBoton, BorderLayout.SOUTH);

                dialog.setVisible(true);
            }
        });
        gbc.gridy++;
        panelCentral.add(lblPrivacidad, gbc);

        btnIniciar.addActionListener(e -> validar());
        txtPass.addActionListener(e -> validar());
        txtCaptchaInput.addActionListener(e -> validar());
    }

    private void cargarUsuarioRecordado() {
        try {
            Path path = Paths.get("usuario.txt");
            if (Files.exists(path)) {
                String contenido = Files.readString(path);
                txtCorreo.setText(contenido);
                chkRecordarUsuario.setSelected(true);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void guardarUsuarioRecordado(String correo) {
        try {
            Files.writeString(Paths.get("usuario.txt"), correo);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void borrarUsuarioRecordado() {
        try {
            Files.deleteIfExists(Paths.get("usuario.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cargarContrasenaRecordada() {
        try {
            Path path = Paths.get("pass.txt");
            if (Files.exists(path)) {
                String contenido = Files.readString(path);
                txtPass.setText(contenido);
                chkRecordarContrasena.setSelected(true);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void guardarContrasenaRecordada(String pass) {
        try {
            Files.writeString(Paths.get("pass.txt"), pass);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void borrarContrasenaRecordada() {
        try {
            Files.deleteIfExists(Paths.get("pass.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void actualizarLabelIntentos() {
        lblIntentos.setText("Intentos restantes: " + intentosManualesRestantes);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}


