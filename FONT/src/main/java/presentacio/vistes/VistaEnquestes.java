package presentacio.vistes;

import presentacio.Controladors.CtrlVistaEnquestes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

// Asumimos que RoundJButton y RoundJButtonRed existen y son accesibles.

public class VistaEnquestes extends JFrame {

    // Componentes de la interfaz
    private final RoundJButton btnCrear = new RoundJButton("Crear Enquesta", new Dimension(250,40));
    private final RoundJButton btnEsborrar = new RoundJButton("Esborrar Enquesta", new Dimension(250,40));
    private final RoundJButton btnModificar = new RoundJButton("Modificar Enquesta", new Dimension(250,40));
    private final RoundJButton btnImportar = new RoundJButton("Importar Enquesta", new Dimension(250,40));
    private final RoundJButton btnExportar = new RoundJButton("Exportar Enquesta", new Dimension(250,40));

    // Nuevo botón para volver al menú, situado al final de la lista.
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(250,40));;


    // Controlador de la vista
    private CtrlVistaEnquestes ctrlVistaEnquestes;

    public VistaEnquestes(CtrlVistaEnquestes ctrlVistaEnquestes) {
        this.ctrlVistaEnquestes = ctrlVistaEnquestes;
        // Configuración básica de la ventana
        setTitle("Gestió d'Enquestes");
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
        // Usamos FlowLayout para centrar el título (más simple sin botones laterales)
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelNorte.setOpaque(false);

        JLabel lblTitol = new JLabel("ENQUESTES", SwingConstants.CENTER);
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

        // Estilo y tamaño para los 6 botones (5 acción + 1 volver)
        Dimension buttonSize = new Dimension(350, 60);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        // Array para simplificar la configuración de los botones de ACCIÓN
        JButton[] actionButtons = {btnCrear, btnEsborrar, btnModificar, btnImportar, btnExportar};

        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico superior

        // Añadir los 5 botones de acción
        int spacing = 20;
        for (JButton btn : actionButtons) {
            btn.setFont(buttonFont);
            btn.setMaximumSize(buttonSize);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelMenu.add(btn);
            panelMenu.add(Box.createRigidArea(new Dimension(0, spacing)));
        }

        // Separación adicional antes del botón de navegación
        panelMenu.add(Box.createRigidArea(new Dimension(0, 40)));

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
        // Listeners y Action Commands
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
    }

    private void asignarListeners() {
        // Enllacem les accions dels botons directament als mètodes del controlador

        btnCrear.addActionListener(e -> ctrlVistaEnquestes.crearEnquestaPulsat());
        btnEsborrar.addActionListener(e -> ctrlVistaEnquestes.esborrarEnquestaPulsat());
        btnModificar.addActionListener(e -> ctrlVistaEnquestes.modificarEnquestaPulsat());
        btnImportar.addActionListener(e -> ctrlVistaEnquestes.importarEnquestaPulsat());
        btnExportar.addActionListener(e -> ctrlVistaEnquestes.exportarEnquestaPulsat());
        btnTornarEnrere.addActionListener(e -> ctrlVistaEnquestes.tornarEnrerePulsat());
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
