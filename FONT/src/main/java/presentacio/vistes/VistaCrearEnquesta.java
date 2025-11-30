package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaCrearEnquesta; // Importamos el controlador específico

// Asumimos que RoundJButton existe y es accesible.

public class VistaCrearEnquesta extends JFrame {

    // Componentes de la interfaz
    private final RoundJButton btnEnquestaNova = new RoundJButton("Crear Enquesta Nova", new Dimension(250,40));
    private final RoundJButton btnEnquestaPlantilla = new RoundJButton("Crear Enquesta amb Plantilla", new Dimension(250,40));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(250,40));;

    // Controlador de la vista
    private CtrlVistaCrearEnquesta ctrlVistaCrearEnquesta;

    /**
     * Constructor que recibe el controlador de vista.
     * @param ctrl El controlador específico (CtrlVistaCrearEnquesta) que gestionará las acciones de los botones.
     */
    public VistaCrearEnquesta(CtrlVistaCrearEnquesta ctrl) {
        this.ctrlVistaCrearEnquesta = ctrl;

        // Inicialización del botón de navegación. Usamos el tamaño grande o preferido de RoundJButton.

        // Configuración básica de la ventana
        setTitle("Crear Enquesta");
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
        // NORTE: Solo el Título Centrado
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelNorte.setOpaque(false);

        JLabel lblTitol = new JLabel("CREAR ENQUESTA", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219)); // Azul

        panelNorte.add(lblTitol);
        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRO: Botones de Acción y Botón Tornar Enrere (Centrados)
        // ---------------------------------------------
        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS)); // Disposición vertical

        // Estilo y tamaño para los 3 botones
        Dimension buttonSize = new Dimension(350, 60);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        // Array para simplificar la configuración de los botones de ACCIÓN
        JButton[] actionButtons = {btnEnquestaNova, btnEnquestaPlantilla};

        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico superior

        // Añadir los 2 botones de acción
        int spacing = 30;
        for (JButton btn : actionButtons) {
            btn.setFont(buttonFont);
            btn.setMaximumSize(buttonSize);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelMenu.add(btn);
            panelMenu.add(Box.createRigidArea(new Dimension(0, spacing)));
        }

        // Separación adicional antes del botón de navegación
        panelMenu.add(Box.createRigidArea(new Dimension(0, 60)));

        // Añadir el botón Tornar Enrere
        btnTornarEnrere.setFont(buttonFont);
        btnTornarEnrere.setMaximumSize(buttonSize);
        btnTornarEnrere.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelMenu.add(btnTornarEnrere);

        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico inferior

        // Wrapper para centrar el panelMenu en el centro de la ventana
        JPanel wrapperCentro = new JPanel(new GridBagLayout());
        wrapperCentro.setBackground(Color.WHITE);
        wrapperCentro.add(panelMenu);

        panelPrincipal.add(wrapperCentro, BorderLayout.CENTER);

        // ---------------------------------------------
        // Listeners
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
    }

    private void asignarListeners() {
        // Enllacem les accions dels botons directament als mètodes del controlador

        btnEnquestaNova.addActionListener(e -> ctrlVistaCrearEnquesta.crearEnquestaNovaPulsat());
        btnEnquestaPlantilla.addActionListener(e -> ctrlVistaCrearEnquesta.crearEnquestaAmbPlantillaPulsat());
        btnTornarEnrere.addActionListener(e -> ctrlVistaCrearEnquesta.tornarEnrerePulsat());
    }


    /**
     * Hace visible la vista.
     */
    public void ferVisible() {
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}
