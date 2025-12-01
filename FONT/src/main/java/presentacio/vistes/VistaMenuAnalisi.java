package presentacio.vistes;

import presentacio.Controladors.CtrlVistaMenuAnalisi;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Vista para el submenú de Análisis de Encuestas.
 * Utiliza los componentes de diseño personalizado RoundJButton y RoundJButtonRed.
 */
public class VistaMenuAnalisi extends JFrame {

    // El controlador de la vista
    private final CtrlVistaMenuAnalisi ctrlVistaAnalisi;

    // Componentes de la interfaz
    private RoundJButton btnMostrarAnalisis;
    private RoundJButton btnCrearAnalisis;
    private RoundJButtonRed btnTornar; // Botón para volver al menú principal (acción de salida)

    /**
     * Constructor que recibe el controlador de vista.
     */
    public VistaMenuAnalisi(CtrlVistaMenuAnalisi ctrl) {
        // Inicializa el controlador
        this.ctrlVistaAnalisi = ctrl;

        // Configuración básica de la ventana
        setTitle("Menú Anàlisi d'Enquestes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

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
        // NORTE: Título y Botón Tornar
        // Se mantiene el patrón de centrado con GridBagLayout
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new GridBagLayout());
        panelNorte.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();

        // --- 1. Espaciador de Balance (Columna 0) ---
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        // Mismo tamaño que el botón de Tornar para el balance visual
        spacer.setPreferredSize(new Dimension(120, 30));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.WEST;
        panelNorte.add(spacer, gbc);

        // --- 2. Título central (Columna 1) ---
        JLabel lblTitol = new JLabel("ANÀLISI D'ENQUESTES", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219)); // Azul corporativo

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // Pesa más para centrar
        gbc.anchor = GridBagConstraints.CENTER;
        panelNorte.add(lblTitol, gbc);

        // --- 3. Botón Tornar (Columna 2) ---
        // Se asume que RoundJButtonRed acepta la dimensión en el constructor
        btnTornar = new RoundJButtonRed("Tornar", new Dimension(120, 30));
        btnTornar.setFont(new Font("SansSerif", Font.PLAIN, 12));

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.EAST;
        panelNorte.add(btnTornar, gbc);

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
        // Se asume que RoundJButton acepta la dimensión en el constructor
        btnMostrarAnalisis = new RoundJButton("Mostrar Anàlisis Existents", new Dimension(250, 40));
        btnMostrarAnalisis.setFont(buttonFont);
        btnMostrarAnalisis.setMaximumSize(buttonSize);
        btnMostrarAnalisis.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnCrearAnalisis = new RoundJButton("Crear Nou Anàlisi", new Dimension(250, 40));
        btnCrearAnalisis.setFont(buttonFont);
        btnCrearAnalisis.setMaximumSize(buttonSize);
        btnCrearAnalisis.setAlignmentX(Component.CENTER_ALIGNMENT);


        // Añadir botones y espacios
        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico superior
        panelMenu.add(btnMostrarAnalisis);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 30)));
        panelMenu.add(btnCrearAnalisis);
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
        // Los métodos del controlador (que deben existir)
        //btnMostrarAnalisis.addActionListener(e -> ctrlVistaAnalisi.mostrarAnalisisPulsat());
        //btnCrearAnalisis.addActionListener(e -> ctrlVistaAnalisi.crearAnalisisPulsat());
        btnTornar.addActionListener(e -> ctrlVistaAnalisi.tornarenrerepremut());
    }


    // Métodos de visibilidad
    public void ferVisible() {
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
    }
}