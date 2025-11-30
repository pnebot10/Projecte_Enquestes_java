package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaAssignarNomEnquesta;

// Assumirem que RoundJButton existeix i és accessible.

public class VistaAssignarNomEnquesta extends JFrame {

    // Controlador de la vista
    private CtrlVistaAssignarNomEnquesta ctrlVista;

    // Components del formulari
    private final JTextField txtNomEnquesta = new JTextField(30);
    private final JTextArea txtAreaDescripcio = new JTextArea(5, 30);

    // Botons d'acció
    private final RoundJButton btnCrearEnquesta = new RoundJButton("Crear Enquesta", new Dimension(250,40));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(250,40));

    /**
     * Constructor que rep el controlador de vista.
     * @param ctrl El controlador que gestionarà les accions dels botons.
     */
    public VistaAssignarNomEnquesta(CtrlVistaAssignarNomEnquesta ctrl) {
        this.ctrlVista = ctrl;

        // Configuració bàsica de la finestra
        setTitle("Assignar Nom i Descripció");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null); // Centra la finestra
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------------------------------------------
        // NORD: Títol Centrat
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelNorte.setOpaque(false);

        JLabel lblTitol = new JLabel("ASSIGNAR NOM I DESCRIPCIÓ", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219)); // Blau

        panelNorte.add(lblTitol);
        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Formulari (Centrat)
        // Utilitzem GridBagLayout per a l'alineació del formulari
        // ---------------------------------------------
        JPanel panelFormulari = new JPanel(new GridBagLayout());
        panelFormulari.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5); // Espaiat entre components
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("SansSerif", Font.BOLD, 14);

        // --- 1. Nom Enquesta ---
        JLabel lblNom = new JLabel("Nom Enquesta:", SwingConstants.RIGHT);
        lblNom.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.0;
        panelFormulari.add(lblNom, gbc);

        txtNomEnquesta.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        txtNomEnquesta.setMargin(new Insets(5, 5, 5, 5));
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        panelFormulari.add(txtNomEnquesta, gbc);

        // --- 2. Descripció ---
        JLabel lblDescripcio = new JLabel("Descripció:", SwingConstants.RIGHT);
        lblDescripcio.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTH; // Alinea l'etiqueta a dalt del JTextArea
        panelFormulari.add(lblDescripcio, gbc);

        JScrollPane scrollDescripcio = new JScrollPane(txtAreaDescripcio);
        txtAreaDescripcio.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)); // Padding intern
        scrollDescripcio.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1)); // Borde

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        gbc.weighty = 1.0; // Permet que el JTextArea s'expandeixi verticalment
        gbc.fill = GridBagConstraints.BOTH; // Omple tant horitzontal com verticalment
        panelFormulari.add(scrollDescripcio, gbc);

        // Finalment, afegim el panell del formulari al wrapper per centrar-lo
        JPanel wrapperCentro = new JPanel(new GridBagLayout());
        wrapperCentro.setBackground(Color.WHITE);
        wrapperCentro.add(panelFormulari);

        panelPrincipal.add(wrapperCentro, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botons d'Acció
        // ---------------------------------------------
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        panelSud.setOpaque(false);

        Dimension buttonSize = new Dimension(200, 45);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        // Botó Crear Enquesta
        btnCrearEnquesta.setFont(buttonFont);
        btnCrearEnquesta.setPreferredSize(buttonSize);
        panelSud.add(btnCrearEnquesta);

        // Botó Tornar Enrere
        btnTornarEnrere.setFont(buttonFont);
        btnTornarEnrere.setPreferredSize(buttonSize);
        panelSud.add(btnTornarEnrere);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // ---------------------------------------------
        // Listeners
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
    }

    /**
     * Assigna els listeners als botons.
     */
    private void asignarListeners() {
        // Crida al controlador per crear l'enquesta, passant el nom i la descripció
        btnCrearEnquesta.addActionListener(e -> {
            String nom = txtNomEnquesta.getText();
            String descripcio = txtAreaDescripcio.getText();
            ctrlVista.crearEnquestaPulsat(nom, descripcio);
        });

        // Crida al controlador per tornar enrere
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
    }


    /**
     * Fa visible la vista.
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
