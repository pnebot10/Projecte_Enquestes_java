package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaModificarEnquestaMenu;
import presentacio.Controladors.CtrlVistaModificarEnquestaMenu;
// Assumint que RoundJButtonRed és al paquet vistes

/**
 * Vista detallada per modificar una enquesta seleccionada.
 * Ofereix opcions com esborrar/crear pregunta, canviar títol/descripció i gestionar rols.
 */
public class VistaModificarEnquestaMenu extends JFrame {

    private final CtrlVistaModificarEnquestaMenu ctrlVista;

    // Botons d'acció
    private final RoundJButton btnEsborrarPregunta = new RoundJButton("Esborrar Pregunta", new Dimension(300, 50));
    private final RoundJButton btnCrearPregunta = new RoundJButton("Crear Pregunta", new Dimension(300, 50));
    private final RoundJButton btnCanviarTitol = new RoundJButton("Canviar Títol", new Dimension(300, 50));
    private final RoundJButton btnCanviarDescripcio = new RoundJButton("Canviar Descripció", new Dimension(300, 50));
    private final RoundJButton btnAssignarRol = new RoundJButton("Assignar Rol", new Dimension(300, 50));
    private final RoundJButton btnDesassignarRol = new RoundJButton("Desassignar Rol", new Dimension(300, 50));

    // Botó de navegació
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    /**
     * Constructor.
     * @param ctrl El controlador d'aquesta vista.
     */
    public VistaModificarEnquestaMenu(CtrlVistaModificarEnquestaMenu ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Modificar Enquesta: " + ctrl.getEnquestaNom());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setPreferredSize(new Dimension(800, 650));

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // ---------------------------------------------
        // NORD: Títol i Botó Tornar Enrere
        // ---------------------------------------------
        JPanel panelNord = new JPanel(new BorderLayout());
        panelNord.setOpaque(false);

        // Botó Tornar Enrere (a dalt a l'esquerra)
        JPanel panelTornar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelTornar.setOpaque(false);
        btnTornarEnrere.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnTornarEnrere.setPreferredSize(new Dimension(180, 40));
        panelTornar.add(btnTornarEnrere);
        panelNord.add(panelTornar, BorderLayout.WEST);

        // Títol Central
        JLabel lblTitol = new JLabel("Modificació Detallada de l'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setBorder(new EmptyBorder(10, 0, 20, 0)); // Espaiat inferior
        panelNord.add(lblTitol, BorderLayout.CENTER);

        // Espaiador
        panelNord.add(Box.createRigidArea(new Dimension(180, 0)), BorderLayout.EAST);

        panelPrincipal.add(panelNord, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Opcions de Modificació (Botons)
        // ---------------------------------------------
        JPanel panelOpcions = new JPanel(new GridBagLayout());
        panelOpcions.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Estil comú per als botons d'acció
        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnEsborrarPregunta.setFont(btnFont);
        btnCrearPregunta.setFont(btnFont);
        btnCanviarTitol.setFont(btnFont);
        btnCanviarDescripcio.setFont(btnFont);
        btnAssignarRol.setFont(btnFont);
        btnDesassignarRol.setFont(btnFont);

        // Columna 1 (Preguntes)
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelOpcions.add(btnCrearPregunta, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnEsborrarPregunta, gbc);

        // Columna 2 (Metadata)
        gbc.gridx = 1;
        gbc.gridy = 0;
        panelOpcions.add(btnCanviarTitol, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnCanviarDescripcio, gbc);

        // Columna 3 (Rols)
        gbc.gridx = 2;
        gbc.gridy = 0;
        panelOpcions.add(btnAssignarRol, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnDesassignarRol, gbc);

        panelPrincipal.add(panelOpcions, BorderLayout.CENTER);

        // ---------------------------------------------
        // Assignar Listeners
        // ---------------------------------------------
        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /**
     * Assigna els listeners als botons.
     */
    private void asignarListeners() {
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());

        btnEsborrarPregunta.addActionListener(e -> ctrlVista.esborrarPreguntaPulsat());
        btnCrearPregunta.addActionListener(e -> ctrlVista.crearPreguntaPulsat());
        btnCanviarTitol.addActionListener(e -> ctrlVista.canviarTitolPulsat());
        btnCanviarDescripcio.addActionListener(e -> ctrlVista.canviarDescripcioPulsat());
        btnAssignarRol.addActionListener(e -> ctrlVista.assignarRolPulsat());
        btnDesassignarRol.addActionListener(e -> ctrlVista.desassignarRolPulsat());
    }

    /**
     * Fa visible la vista.
     */
    public void ferVisible() {
        setTitle("Modificar Enquesta: " + ctrlVista.getEnquestaNom());
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}
