package presentacio.vistes;

import presentacio.Controladors.CtrlVistaMenu;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.awt.Shape;

public class VistaMenu extends JFrame {

    private CtrlVistaMenu ctrlVistaMenu;

    // Componentes de la interfaz
    private RoundJButton btnEnquestes;
    private RoundJButton btnRespostes;
    private RoundJButton btnAnalisi;
    private RoundJButtonRed btnTancaSessio; // Usamos Red para la acción de cerrar sesión

    // Constructor que recibe el controlador de vista
    public VistaMenu(CtrlVistaMenu ctrl) {
        this.ctrlVistaMenu = ctrl;

        // Configuración básica de la ventana
        setTitle("Menú Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true); // Permitimos redimensionar el menú principal

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null); // Centra la ventana
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------------------------------------------
        // NORTE: Título y Botón Tanca Sessio
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.setOpaque(false); // Transparente para que se vea el fondo blanco

        // Título central
        JLabel lblTitol = new JLabel("MENÚ PRINCIPAL", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219)); // Azul
        panelNorte.add(lblTitol, BorderLayout.CENTER);

        // Botón Tanca Sessio (esquina superior derecha)
        btnTancaSessio = new RoundJButtonRed("Tanca Sessió");
        btnTancaSessio.setPreferredSize(new Dimension(120, 30)); // Más pequeño
        btnTancaSessio.setFont(new Font("SansSerif", Font.PLAIN, 12));

        // Wrapper para alinearlo a la derecha en el BorderLayout.NORTH
        JPanel panelTancaSessio = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTancaSessio.setOpaque(false);
        panelTancaSessio.add(btnTancaSessio);

        panelNorte.add(panelTancaSessio, BorderLayout.EAST);
        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRO: Botones de Navegación (Centrados)
        // ---------------------------------------------
        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS)); // Vertical

        Dimension buttonSize = new Dimension(350, 70);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 18);

        // --- Botones principales ---

        btnEnquestes = new RoundJButton("Enquestes");
        btnEnquestes.setFont(buttonFont);
        btnEnquestes.setMaximumSize(buttonSize);
        btnEnquestes.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnRespostes = new RoundJButton("Respostes");
        btnRespostes.setFont(buttonFont);
        btnRespostes.setMaximumSize(buttonSize);
        btnRespostes.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnAnalisi = new RoundJButton("Anàlisi d'enquestes");
        btnAnalisi.setFont(buttonFont);
        btnAnalisi.setMaximumSize(buttonSize);
        btnAnalisi.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Añadir botones y espacios
        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico superior
        panelMenu.add(btnEnquestes);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 30)));
        panelMenu.add(btnRespostes);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 30)));
        panelMenu.add(btnAnalisi);
        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico inferior

        // Wrapper para centrar el panelMenu en el centro de la ventana
        JPanel wrapperCentro = new JPanel(new GridBagLayout());
        wrapperCentro.setBackground(Color.WHITE);
        wrapperCentro.add(panelMenu);

        panelPrincipal.add(wrapperCentro, BorderLayout.CENTER);

        // ---------------------------------------------
        // Contenido final y Listeners
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
    }

    private void asignarListeners() {
        // Enlazamos las acciones de los botones a los métodos del controlador.
        btnEnquestes.addActionListener(e -> ctrlVistaMenu.menuEnquestesPulsat());
        btnRespostes.addActionListener(e -> ctrlVistaMenu.menuRespostesPulsat());
        btnAnalisi.addActionListener(e -> ctrlVistaMenu.menuAnalisiPulsat());
        btnTancaSessio.addActionListener(e -> ctrlVistaMenu.tancarSessio());
    }


    // Métodos de visibilidad
    public void ferVisible() {
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
    }

    // --- CLASES PERSONALIZADAS DE BOTONES ---

    /**
     * Clase Base para los botones redondeados (Azul por defecto).
     */
    private static class RoundButtonBase extends JButton {
        private static final int ARC_SIZE = 25;
        protected Color baseColor;

        public RoundButtonBase(String text, Color color) {
            super(text);
            this.baseColor = color;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setOpaque(false);
            setBorderPainted(false);
            setBackground(color);
            setForeground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color currentColor = baseColor;
            if (getModel().isArmed()) {
                currentColor = baseColor.darker();
            } else if (getModel().isRollover()) {
                // Hacemos el efecto hover ligeramente más claro
                currentColor = new Color(Math.min(255, baseColor.getRed() + 20),
                        Math.min(255, baseColor.getGreen() + 20),
                        Math.min(255, baseColor.getBlue() + 20));
            }

            g2.setColor(currentColor);

            // Dibuja la forma redondeada
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), ARC_SIZE, ARC_SIZE));

            super.paintComponent(g2);
            g2.dispose();
        }

        @Override
        protected void paintBorder(Graphics g) {
            // No pintamos borde o un borde muy fino si fuera necesario
        }

        private Shape shape;
        @Override
        public boolean contains(int x, int y) {
            if (shape == null || !shape.getBounds().equals(getBounds())) {
                shape = new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), ARC_SIZE, ARC_SIZE);
            }
            return shape.contains(x, y);
        }
    }

    /**
     * Botón Principal (Azul - Color de acción positiva).
     */
    public static class RoundJButton extends RoundButtonBase {
        // Azul claro corporativo
        private static final Color BLUE_COLOR = new Color(52, 152, 219);

        public RoundJButton(String text) {
            super(text, BLUE_COLOR);
        }
    }

    /**
     * Botón de Acción Negativa/Secundaria (Rojo para Tanca Sessio).
     */
    public static class RoundJButtonRed extends RoundButtonBase {
        // Rojo para acciones de salida/peligro
        private static final Color RED_COLOR = new Color(231, 76, 60);

        public RoundJButtonRed(String text) {
            super(text, RED_COLOR);
        }
    }
}