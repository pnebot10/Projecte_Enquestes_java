package presentacio.vistes;

import presentacio.Controladors.CtrlVistaMenu;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VistaMenu extends JFrame {

    private CtrlVistaMenu ctrlVistaMenu;

    // Componentes de la interfaz
    private RoundJButton btnEnquestes;
    private RoundJButton btnRespostes;
    private RoundJButton btnAnalisi;
    private RoundJButtonRed btnTancaSessio; // Usamos Red para la acción de cerrar sesión

    /**

     Constructor de la vista que rep el controlador de la vista.

     @param ctrl El controlador de la vista de menú per gestionar les accions de l'usuari.
     */
    public VistaMenu(CtrlVistaMenu ctrl) {
        this.ctrlVistaMenu = ctrl;

        // Configuración básica de la ventana
        setTitle("Menú Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null); // Centra la ventana
    }
    /**

     Inicialitza i configura tots els components de la interfície d'usuari.
     */
    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------------------------------------------
        // NORTE: Título y Botón Tanca Sessio
        // Usamos GridBagLayout para centrar el título con el botón a la derecha
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new GridBagLayout());
        panelNorte.setOpaque(false); // Transparente para que se vea el fondo blanco

        GridBagConstraints gbc = new GridBagConstraints();

        // --- 1. Espaciador de Balance (Columna 0) ---
        // Este espaciador "ocupa" el espacio que el botón ocupa a la derecha,
        // forzando al título a centrarse visualmente.
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        // Usamos el mismo tamaño que el botón de cerrar sesión
        spacer.setPreferredSize(new Dimension(120, 30));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0; // No toma peso
        gbc.anchor = GridBagConstraints.WEST;
        panelNorte.add(spacer, gbc);

        // --- 2. Título central (Columna 1) ---
        JLabel lblTitol = new JLabel("MENÚ PRINCIPAL", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219)); // Azul

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // Le da todo el peso horizontal para que se expanda y centre su contenido
        gbc.anchor = GridBagConstraints.CENTER;
        panelNorte.add(lblTitol, gbc);

        // --- 3. Botón Tanca Sessio (Columna 2) ---
        // Se asume que RoundJButtonRed acepta la dimensión en el constructor
        btnTancaSessio = new RoundJButtonRed("Tanca Sessió", new Dimension(120, 30));
        // No necesitamos setPreferredSize ya que lo pasamos en el constructor
        btnTancaSessio.setFont(new Font("SansSerif", Font.PLAIN, 12));

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0; // No toma peso
        gbc.anchor = GridBagConstraints.EAST;
        panelNorte.add(btnTancaSessio, gbc);

        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRO: Botones de Navegación (Centrados)
        // ---------------------------------------------
        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS)); // Vertical

        // Tamaño grande para los botones del menú (se asume que RoundJButton lo usará)
        Dimension buttonSize = new Dimension(350, 70);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 18);

        // --- Botones principales ---
        // Asumiendo que RoundJButton no requiere la dimensión en el constructor
        // o usa un constructor que se ajusta automáticamente a su tamaño preferido grande.
        btnEnquestes = new RoundJButton("Enquestes", new Dimension(250,40));
        btnEnquestes.setFont(buttonFont);
        btnEnquestes.setMaximumSize(buttonSize);
        btnEnquestes.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnRespostes = new RoundJButton("Respostes", new Dimension(250,40));
        btnRespostes.setFont(buttonFont);
        btnRespostes.setMaximumSize(buttonSize);
        btnRespostes.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnAnalisi = new RoundJButton("Anàlisi d'enquestes", new Dimension(250,40));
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
    /**

     Assigna els escoltadors (listeners) d'esdeveniments per als botons

     i els enllaça als mètodes corresponents del controlador de la vista.
     */

    private void asignarListeners() {
        // Enlazamos las acciones de los botones a los métodos del controlador.
        btnEnquestes.addActionListener(e -> ctrlVistaMenu.menuEnquestesPulsat());
        btnRespostes.addActionListener(e -> ctrlVistaMenu.menuRespostesPulsat());
        btnAnalisi.addActionListener(e -> ctrlVistaMenu.menuAnalisiPulsat());
        btnTancaSessio.addActionListener(e -> ctrlVistaMenu.tancarSessio());
    }

    /**

     Fa visible la vista.
     */

    public void ferVisible() {
        setVisible(true);
    }
    /**

     Oculta la vista.
     */

    public void ferInvisible() {
        setVisible(false);
    }
}