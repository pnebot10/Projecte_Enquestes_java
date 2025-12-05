package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import presentacio.Controladors.CtrlVistaModificarEnquesta;
import dto.PreguntaDTO; // Necessitem el DTO de pregunta

/**
 * Vista detallada per modificar una enquesta seleccionada.
 * Utilitza CardLayout per canviar entre el panell d'accions, creació de pregunta, esborrament de pregunta,
 * canvi de títol i canvi de descripció.
 */
public class VistaModificarEnquesta extends JFrame {

    // IMPORTANT: Hem de rebre el CtrlVistaModificarEnquesta, ja que la responsabilitat de canviar la
    // descripció es trasllada a aquest controlador.
    private final CtrlVistaModificarEnquesta ctrlVista;

    // Components PRINCIPALS (Gestió de Vistes Internes)
    private JPanel panelCards;
    private CardLayout cardLayout;
    private final String CARD_ACCIONS = "Accions";
    private final String CARD_CREAR_PREGUNTA = "CrearPregunta";
    private final String CARD_ESBORRAR_PREGUNTA = "EsborrarPregunta";
    private final String CARD_CANVIAR_TITOL = "CanviarTitol";
    private final String CARD_CANVIAR_DESCRIPCIO = "CanviarDescripcio"; // NOVA CARD DESCRIPCIO
    private final String CARD_ASSIGNAR_ROL = "AssignarRol"; // NOVA CARD PER ASSIGNAR ROL
    private final String CARD_DESASSIGNAR_ROL = "DesassignarRol";
    // Components d'Estat Global
    private final JLabel lblMissatgeEstat = new JLabel(" "); // Per errors i missatges (part inferior)

    // Components d'Informació Global
    private JLabel lblTitolEnquestaActual; // Etiqueta per mostrar el títol de l'enquesta a l'interior de la vista

    // =========================================================================
    // COMPONENTS DE CARD_ACCIONS
    // =========================================================================
    private final RoundJButton btnEsborrarPreguntaAccio = new RoundJButton("Esborrar Pregunta", new Dimension(300, 50));
    private final RoundJButton btnCrearPreguntaAccio = new RoundJButton("Crear Pregunta", new Dimension(300, 50));
    private final RoundJButton btnCanviarTitol = new RoundJButton("Canviar Títol", new Dimension(300, 50));
    private final RoundJButton btnCanviarDescripcio = new RoundJButton("Canviar Descripció", new Dimension(300, 50));
    private final RoundJButton btnAssignarRol = new RoundJButton("Assignar Rol", new Dimension(300, 50));
    private final RoundJButton btnDesassignarRol = new RoundJButton("Desassignar Rol", new Dimension(300, 50));
    private final RoundJButtonRed btnTornarEnrerePrincipal = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    // Components de la CARD_ASSIGNAR_ROL (Importats de VistaAssignarRol)

    private final JTextField txtUsername = new JTextField(30);

    private final JComboBox<String> cmbRol;

    private final RoundJButton btnAplicarCanviRol = new RoundJButton("Assignar Rol", new Dimension(200, 40));

    private final RoundJButtonRed btnTornarRol = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 40));

    // =========================================================================
    // COMPONENTS DE CARD_CANVIAR_TITOL
    // =========================================================================
    private final JTextField txtNouTitol = new JTextField(40);
    private final RoundJButton btnAplicarCanviTitol = new RoundJButton("Aplicar Canvi", new Dimension(200, 45));
    private final RoundJButtonRed btnTornarEnrereTitol = new RoundJButtonRed("Cancel·lar", new Dimension(200, 45));
    private JLabel lblTitolActualTitolCard;

    // =========================================================================
    // COMPONENTS DE CARD_CANVIAR_DESCRIPCIO (NOUS)
    // =========================================================================
    private final JTextArea txtNovaDescripcio = new JTextArea(10, 40);
    private final RoundJButton btnAplicarCanviDescripcio = new RoundJButton("Aplicar Canvi", new Dimension(200, 45));
    private final RoundJButtonRed btnTornarEnrereDescripcio = new RoundJButtonRed("Cancel·lar", new Dimension(200, 45));
    private JLabel lblDescripcioActualDescripcioCard;


    // =========================================================================
    // COMPONENTS DE CARD_CREAR_PREGUNTA
    // =========================================================================
    private final String[] TIPUS_PREGUNTES = {
            "PreguntaNumerica",
            "PreguntaText",
            "PreguntaOrdenada",
            "PreguntaNoOrdenadaUnica",
            "PreguntaNoOrdenadaMultiple"
    };
    private final JComboBox<String> cmbTipusPregunta = new JComboBox<>(TIPUS_PREGUNTES);
    private final JTextArea txtAreaPregunta = new JTextArea(3, 40);
    private final JCheckBox chkObligatoria = new JCheckBox("Pregunta Obligatòria");
    private final RoundJButton btnCrearPreguntaSubmit = new RoundJButton("Crear Pregunta", new Dimension(220, 45));
    private JPanel panelCardsCreacio;
    private CardLayout cardLayoutCreacio;
    private JPanel panelSimple;
    private JPanel panelOpcions;
    private JPanel panelLlistaOpcions;

    // =========================================================================
    // COMPONENTS DE CARD_ESBORRAR_PREGUNTA
    // =========================================================================
    private JPanel panelLlistaPreguntesEsborrar;
    private final RoundJButtonRed btnTornarEnrereEsborrar = new RoundJButtonRed("Cancel·lar", new Dimension(220, 45));

    //COMPONENTS DE CARD_DESASSIGNAR_ROL
    private final JTextField txtUsernameDesassignar = new JTextField(30);
    private final JComboBox<String> cmbRolDesassignar;
    private final RoundJButtonRed btnAplicarDesassignar = new RoundJButtonRed("Desassignar Rol", new Dimension(200, 40));
    private final RoundJButton btnTornarDesassignar = new RoundJButton("Tornar Enrere", new Dimension(200, 40));

    /**
     * Constructor.
     * @param ctrl El controlador d'aquesta vista.
     */
    public VistaModificarEnquesta(CtrlVistaModificarEnquesta ctrl) {
        this.ctrlVista = ctrl;

        // Inicialització de les etiquetes d'informació global del títol i descripció
        this.lblTitolEnquestaActual = new JLabel(ctrl.getEnquestaNom(), SwingConstants.CENTER);
        // Inicialització del ComboBox d'Assignar Rol

        String[] rols = {"MODIFICADOR", "RESPONENT"};
        this.cmbRolDesassignar = new JComboBox<>(rols);
        this.cmbRol = new JComboBox<>(rols);

        setTitle("Modificar Enquesta: " + ctrl.getEnquestaNom());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setPreferredSize(new Dimension(950, 750));

        // Inicialitzem les etiquetes dinàmiques de les cards
        this.lblTitolActualTitolCard = new JLabel("Títol actual: " + ctrlVista.getEnquestaNom(), SwingConstants.LEFT);
        this.lblDescripcioActualDescripcioCard = new JLabel("Descripció actual: " + ctrlVista.getDescripcioActual(), SwingConstants.LEFT);


        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    // =========================================================================
    // 1. Inicialització de Components i Layout
    // =========================================================================

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Panell Central amb CardLayout per a les tres "pantalles"
        cardLayout = new CardLayout();
        panelCards = new JPanel(cardLayout);
        panelCards.setOpaque(false);

        // 1. Card d'Accions
        JPanel panelAccions = crearPanelAccions();
        panelCards.add(panelAccions, CARD_ACCIONS);

        // 2. Card de Canvi de Títol
        JPanel panelCanviarTitol = crearPanelCanviarTitol();
        panelCards.add(panelCanviarTitol, CARD_CANVIAR_TITOL);

        // 3. Card de Canvi de Descripció (NOVA)
        JPanel panelCanviarDescripcio = crearPanelCanviarDescripcio();
        panelCards.add(panelCanviarDescripcio, CARD_CANVIAR_DESCRIPCIO);

        // 4. Card de Creació de Pregunta
        JPanel panelCrearPregunta = crearPanelCrearPregunta();
        panelCards.add(panelCrearPregunta, CARD_CREAR_PREGUNTA);

        // 5. Card d'Esborrament de Pregunta
        JPanel panelEsborrarPregunta = crearPanelEsborrarPregunta();
        panelCards.add(panelEsborrarPregunta, CARD_ESBORRAR_PREGUNTA);

        // 6. Panell d'Assignar Rol (NOU)

        JPanel panelAssignarRol = crearPanelAssignarRol();

        panelCards.add(panelAssignarRol, CARD_ASSIGNAR_ROL);

        panelPrincipal.add(panelCards, BorderLayout.CENTER);

        JPanel panelDesassignarRol = crearPanelDesassignarRol();
        panelCards.add(panelDesassignarRol, CARD_DESASSIGNAR_ROL);

        panelPrincipal.add(crearPanelNord(), BorderLayout.NORTH);

        // Panell SUD per als missatges d'estat
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        lblMissatgeEstat.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblMissatgeEstat.setHorizontalAlignment(SwingConstants.CENTER);
        panelSud.add(lblMissatgeEstat);
        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        this.setContentPane(panelPrincipal);

        mostrarCard(CARD_ACCIONS);
        asignarListeners();

        // Inicialitzem el generador d'opcions per a la Card de Creació
        afegirOpcioUI("Opció 1", true);
        afegirOpcioUI("Opció 2", true);
    }

    // Panell Nord (Títol Fix)
    private JPanel crearPanelNord() {
        JPanel panelNord = new JPanel(new BorderLayout());
        panelNord.setOpaque(false);

        JLabel lblTitol = new JLabel("GESTIÓ D'ENQUESTA", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setBorder(new EmptyBorder(10, 0, 5, 0));

        lblTitolEnquestaActual.setFont(new Font("SansSerif", Font.ITALIC, 16));
        lblTitolEnquestaActual.setForeground(new Color(100, 100, 100));
        lblTitolEnquestaActual.setBorder(new EmptyBorder(0, 0, 20, 0));


        JPanel titolsWrapper = new JPanel();
        titolsWrapper.setLayout(new BoxLayout(titolsWrapper, BoxLayout.Y_AXIS));
        titolsWrapper.setOpaque(false);
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitolEnquestaActual.setAlignmentX(Component.CENTER_ALIGNMENT);

        titolsWrapper.add(lblTitol);
        titolsWrapper.add(lblTitolEnquestaActual);

        panelNord.add(titolsWrapper, BorderLayout.CENTER);

        panelNord.add(Box.createHorizontalStrut(200), BorderLayout.WEST);
        panelNord.add(Box.createHorizontalStrut(200), BorderLayout.EAST);

        return panelNord;
    }

    // =========================================================================
    // 2. Creació de la CARD_ACCIONS (Panell d'accions)
    // =========================================================================

    private JPanel crearPanelAccions() {
        JPanel panelWrapper = new JPanel(new BorderLayout());
        panelWrapper.setOpaque(false);
        panelWrapper.setBorder(new EmptyBorder(50, 50, 50, 50));

        JPanel panelOpcions = new JPanel(new GridBagLayout());
        panelOpcions.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnEsborrarPreguntaAccio.setFont(btnFont);
        btnCrearPreguntaAccio.setFont(btnFont);
        btnCanviarTitol.setFont(btnFont);
        btnCanviarDescripcio.setFont(btnFont);
        btnAssignarRol.setFont(btnFont);
        btnDesassignarRol.setFont(btnFont);

        // Columna 1 (Preguntes)
        gbc.gridx = 0; gbc.gridy = 0;
        panelOpcions.add(btnCrearPreguntaAccio, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnEsborrarPreguntaAccio, gbc);

        // Columna 2 (Metadata)
        gbc.gridx = 1; gbc.gridy = 0;
        panelOpcions.add(btnCanviarTitol, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnCanviarDescripcio, gbc); // Botó que canvia a la nova card de descripció

        // Columna 3 (Rols)
        gbc.gridx = 2; gbc.gridy = 0;
        panelOpcions.add(btnAssignarRol, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnDesassignarRol, gbc);

        panelWrapper.add(panelOpcions, BorderLayout.CENTER);

        // Botó Tornar Enrere a la part inferior
        JPanel panelTornar = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        panelTornar.setOpaque(false);
        btnTornarEnrerePrincipal.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelTornar.add(btnTornarEnrerePrincipal);
        panelWrapper.add(panelTornar, BorderLayout.SOUTH);

        return panelWrapper;
    }
    /**
     * Crea el panell per a la funcionalitat d'assignació de rol. (NOU)
     */
    private JPanel crearPanelAssignarRol() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(40, 50, 40, 50));

        // ---------------------------------------------
        // CENTRE: Formulari d'Assignació de Rol
        // ---------------------------------------------

        JPanel panelFormulari = new JPanel();
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setOpaque(false);

        // Títol
        JLabel lblTitol = new JLabel("Assignar Rol a Usuari", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFormulari.add(lblTitol);
        panelFormulari.add(Box.createVerticalStrut(30));

        // --- Grup 1: Username ---
        JLabel lblUsername = new JLabel("Nom d'Usuari (Username):", SwingConstants.LEFT);
        lblUsername.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblUsername);
        panelFormulari.add(Box.createVerticalStrut(5));

        txtUsername.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, txtUsername.getPreferredSize().height));
        panelFormulari.add(txtUsername);
        panelFormulari.add(Box.createVerticalStrut(20));

        // --- Grup 2: Rol ---
        JLabel lblRol = new JLabel("Selecciona el Rol a Assignar:", SwingConstants.LEFT);
        lblRol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblRol.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblRol);
        panelFormulari.add(Box.createVerticalStrut(5));

        cmbRol.setFont(new Font("SansSerif", Font.PLAIN, 16));
        cmbRol.setBackground(Color.WHITE);
        cmbRol.setMaximumSize(new Dimension(Integer.MAX_VALUE, cmbRol.getPreferredSize().height));
        panelFormulari.add(cmbRol);
        panelFormulari.add(Box.createVerticalGlue()); // Espai per empènyer els botons avall

        panelPrincipal.add(panelFormulari, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botons d'Acció
        // ---------------------------------------------

        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);

        // Estil dels botons
        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnAplicarCanviRol.setFont(btnFont);
        btnTornarRol.setFont(btnFont);

        panelBotons.add(btnTornarRol);
        panelBotons.add(btnAplicarCanviRol);

        JPanel panelSud = new JPanel(new BorderLayout());
        panelSud.setOpaque(false);
        panelSud.add(panelBotons, BorderLayout.SOUTH);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        return panelPrincipal;
    }

    // =========================================================================
    // 3. Creació de la CARD_CANVIAR_TITOL
    // =========================================================================

    private JPanel crearPanelCanviarTitol() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setOpaque(false);
        panelPrincipal.setBorder(new EmptyBorder(50, 150, 50, 150));

        JPanel panelContingut = new JPanel();
        panelContingut.setLayout(new BoxLayout(panelContingut, BoxLayout.Y_AXIS));
        panelContingut.setOpaque(false);

        // 1. Títol
        JLabel lblTitol = new JLabel("Modificar Títol de l'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContingut.add(lblTitol);
        panelContingut.add(Box.createVerticalStrut(25));

        // 2. Títol Actual (Informatiu)
        lblTitolActualTitolCard.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblTitolActualTitolCard.setForeground(new Color(100, 100, 100));
        lblTitolActualTitolCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelContingut.add(lblTitolActualTitolCard);
        panelContingut.add(Box.createVerticalStrut(15));

        // 3. Etiqueta del camp
        JLabel lblNouTitol = new JLabel("Nou Títol:", SwingConstants.LEFT);
        lblNouTitol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblNouTitol.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelContingut.add(lblNouTitol);
        panelContingut.add(Box.createVerticalStrut(5));

        // 4. Camp de text
        txtNouTitol.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtNouTitol.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtNouTitol.setMaximumSize(new Dimension(Integer.MAX_VALUE, txtNouTitol.getPreferredSize().height));
        panelContingut.add(txtNouTitol);
        panelContingut.add(Box.createVerticalStrut(30));

        panelPrincipal.add(panelContingut, BorderLayout.CENTER);

        // 5. Botons d'Acció
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);

        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnAplicarCanviTitol.setFont(btnFont);
        btnTornarEnrereTitol.setFont(btnFont);

        panelBotons.add(btnTornarEnrereTitol);
        panelBotons.add(btnAplicarCanviTitol);

        panelPrincipal.add(panelBotons, BorderLayout.SOUTH);

        return panelPrincipal;
    }

    // =========================================================================
    // 4. Creació de la CARD_CANVIAR_DESCRIPCIO (NOVA)
    // BASAT EN EL CODI DE VistaCanviarDescripcio
    // =========================================================================

    private JPanel crearPanelCanviarDescripcio() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setOpaque(false);
        panelPrincipal.setBorder(new EmptyBorder(50, 150, 50, 150));

        JPanel panelContingut = new JPanel();
        panelContingut.setLayout(new BoxLayout(panelContingut, BoxLayout.Y_AXIS));
        panelContingut.setOpaque(false);

        // 1. Títol
        JLabel lblTitol = new JLabel("Modificar Descripció de l'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContingut.add(lblTitol);
        panelContingut.add(Box.createVerticalStrut(25));

        // 2. Descripció Actual (Informatiu)
        lblDescripcioActualDescripcioCard.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblDescripcioActualDescripcioCard.setForeground(new Color(100, 100, 100));
        lblDescripcioActualDescripcioCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelContingut.add(lblDescripcioActualDescripcioCard);
        panelContingut.add(Box.createVerticalStrut(15));


        // 3. Etiqueta del camp
        JLabel lblNouDescripcio = new JLabel("Nova Descripció:", SwingConstants.LEFT);
        lblNouDescripcio.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblNouDescripcio.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelContingut.add(lblNouDescripcio);
        panelContingut.add(Box.createVerticalStrut(5));

        // 4. Àrea de text (amb ScrollPane)
        txtNovaDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtNovaDescripcio.setLineWrap(true);
        txtNovaDescripcio.setWrapStyleWord(true);
        txtNovaDescripcio.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding intern

        JScrollPane scrollPane = new JScrollPane(txtNovaDescripcio);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        scrollPane.setPreferredSize(new Dimension(scrollPane.getPreferredSize().width, 250)); // Augmentem la mida
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));

        panelContingut.add(scrollPane);
        panelContingut.add(Box.createVerticalStrut(30));

        panelPrincipal.add(panelContingut, BorderLayout.CENTER);

        // 5. Botons d'Acció
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);

        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnAplicarCanviDescripcio.setFont(btnFont);
        btnTornarEnrereDescripcio.setFont(btnFont);

        panelBotons.add(btnTornarEnrereDescripcio); // Cancel·lar / Tornar
        panelBotons.add(btnAplicarCanviDescripcio); // Aplicar el canvi

        panelPrincipal.add(panelBotons, BorderLayout.SOUTH);

        return panelPrincipal;
    }


    // =========================================================================
    // 5. Creació de la CARD_CREAR_PREGUNTA
    // (Mantenim el codi anterior per Creació, afegint els mètodes de panell)
    // =========================================================================

    private JPanel crearPanelCrearPregunta() {
        // ... (el mateix codi de creació de pregunta) ...
        JPanel panelWrapper = new JPanel(new BorderLayout());
        panelWrapper.setOpaque(false);
        panelWrapper.setBorder(new EmptyBorder(10, 50, 10, 50));

        JPanel panelContingut = new JPanel();
        panelContingut.setLayout(new BoxLayout(panelContingut, BoxLayout.Y_AXIS));
        panelContingut.setOpaque(false);
        panelContingut.setBorder(new EmptyBorder(0, 50, 0, 50));

        JLabel lblTitolCard = new JLabel("NOVA PREGUNTA", SwingConstants.CENTER);
        lblTitolCard.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitolCard.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelContingut.add(lblTitolCard);
        panelContingut.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- 1. Selecció (Tipus + Obligatòria) ---
        JPanel panelSeleccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 5));
        panelSeleccio.setOpaque(false);

        JLabel lblTipus = new JLabel("Tipus:", SwingConstants.RIGHT);
        lblTipus.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelSeleccio.add(lblTipus);

        cmbTipusPregunta.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cmbTipusPregunta.setPreferredSize(new Dimension(250, 35));
        panelSeleccio.add(cmbTipusPregunta);

        // Listener to switch between simple and options panel
        cmbTipusPregunta.addActionListener(e -> {
            String t = (String) cmbTipusPregunta.getSelectedItem();
            boolean showOpts = t.equals("PreguntaOrdenada")
                    || t.equals("PreguntaNoOrdenadaUnica")
                    || t.equals("PreguntaNoOrdenadaMultiple");
            if (showOpts) {
                cardLayoutCreacio.show(panelCardsCreacio, "Opcions");
            } else {
                cardLayoutCreacio.show(panelCardsCreacio, "Simple");
            }
        });


        chkObligatoria.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chkObligatoria.setOpaque(false);
        panelSeleccio.add(chkObligatoria);

        panelContingut.add(panelSeleccio);
        panelContingut.add(Box.createRigidArea(new Dimension(0, 25)));

        // --- 2. Camp de Text de la Pregunta ---
        JPanel panelTextPregunta = new JPanel(new BorderLayout(0, 5));
        panelTextPregunta.setOpaque(false);
        panelTextPregunta.setMaximumSize(new Dimension(800, 150));

        JLabel lblTextPregunta = new JLabel("Text de la Pregunta:");
        lblTextPregunta.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelTextPregunta.add(lblTextPregunta, BorderLayout.NORTH);

        JScrollPane scrollTextPregunta = new JScrollPane(txtAreaPregunta);
        txtAreaPregunta.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        scrollTextPregunta.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        panelTextPregunta.add(scrollTextPregunta, BorderLayout.CENTER);

        panelContingut.add(panelTextPregunta);
        panelContingut.add(Box.createRigidArea(new Dimension(0, 25)));

        // --- 3. Panells Dinàmics (CardLayout) ---
        cardLayoutCreacio = new CardLayout();
        panelCardsCreacio = new JPanel(cardLayoutCreacio);
        panelCardsCreacio.setOpaque(false);

        // Crida als mètodes de creació de panells interns (simulats aquí ja que no tenim el codi complet)
        panelSimple = crearPanelSimple();
        panelOpcions = crearPanelOpcions();

        panelCardsCreacio.add(panelSimple, "Simple");
        panelCardsCreacio.add(panelOpcions, "Opcions");

        panelContingut.add(panelCardsCreacio);

        // Botons d'acció al final de la card
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        panelBotons.setOpaque(false);

        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);
        btnCrearPreguntaSubmit.setFont(buttonFont);

        RoundJButtonRed btnTornarEnrereCreacio = new RoundJButtonRed("Cancel·lar", new Dimension(220, 45));
        btnTornarEnrereCreacio.setFont(buttonFont);

        btnTornarEnrereCreacio.addActionListener(e -> mostrarCard(CARD_ACCIONS));

        panelBotons.add(btnCrearPreguntaSubmit);
        panelBotons.add(btnTornarEnrereCreacio);

        panelContingut.add(Box.createRigidArea(new Dimension(0, 20)));
        panelContingut.add(panelBotons);

        panelWrapper.add(panelContingut, BorderLayout.CENTER);

        return panelWrapper;
    }

    // Mètodes de Creació de Pregunta (Falsos, per no trencar la compilació si el codi fos complet)
    private JPanel crearPanelSimple() { return new JPanel(); }
    private JPanel crearPanelOpcions() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219)),
                "Generador d'Opcions",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 14),
                new Color(52, 152, 219)
        ));

        // Panell que contindrà la llista d'opcions (vertical)
        panelLlistaOpcions = new JPanel();
        panelLlistaOpcions.setLayout(new BoxLayout(panelLlistaOpcions, BoxLayout.Y_AXIS));
        panelLlistaOpcions.setBackground(new Color(245, 245, 245));

        JScrollPane scrollOpcions = new JScrollPane(panelLlistaOpcions);
        scrollOpcions.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollOpcions.setBorder(BorderFactory.createEmptyBorder());

        panel.add(scrollOpcions, BorderLayout.CENTER);
        RoundJButton btnAfegirOpcio = new RoundJButton("afegir",new Dimension(150, 30));
        // Panell inferior per al botó d'afegir opció
        JPanel panelAfegir = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelAfegir.setOpaque(false);
        btnAfegirOpcio.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAfegirOpcio.setPreferredSize(new Dimension(150, 30));
        panelAfegir.add(btnAfegirOpcio);

        panel.add(panelAfegir, BorderLayout.SOUTH);
        afegirOpcioUI("Opció 1",false);
        afegirOpcioUI("Opció 2",true);
        btnAfegirOpcio.addActionListener(e -> afegirOpcioUI("NOVA Opcio",false));

        // Les opcions inicials s'afegiran a `netejarCamps()` o al final de `inicialitzarComponents()`

        return panel;
    }
    private void actualitzarCardLayoutCreacio() {
        // Implementació buida
    }
    private void afegirOpcioUI(String textInicial, boolean esInicial) {
        // Contenedor de la fila (texto + botón borrar)
        JPanel filaOpcio = new JPanel(new BorderLayout(5, 0));
        filaOpcio.setOpaque(false);
        filaOpcio.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        filaOpcio.setBorder(new EmptyBorder(5, 5, 5, 5));

        // Campo de texto
        JTextField txtOpcio = new JTextField(textInicial);
        txtOpcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtOpcio.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Botón borrar (igual que en VistaCrearPregunta)
        JButton btnEsborrar = new RoundJButtonRed("BORRAR", new Dimension(30, 30));
                btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 16));
                        btnEsborrar.setPreferredSize(new Dimension(30, 30));
        btnEsborrar.setMargin(new Insets(0, 0, 0, 0));

        // Listener para borrar la fila completa
        btnEsborrar.addActionListener(e -> {
            panelLlistaOpcions.remove(filaOpcio);
            panelLlistaOpcions.revalidate();
            panelLlistaOpcions.repaint();
        });

        // Añadimos elementos
        filaOpcio.add(txtOpcio, BorderLayout.CENTER);
        filaOpcio.add(btnEsborrar, BorderLayout.EAST);

        panelLlistaOpcions.add(filaOpcio);
        panelLlistaOpcions.revalidate();
        panelLlistaOpcions.repaint();
    }
    // Fi Mètodes de Creació de Pregunta

    // =========================================================================
    // 6. Creació de la CARD_ESBORRAR_PREGUNTA
    // =========================================================================

    private JPanel crearPanelEsborrarPregunta() {
        JPanel panelWrapper = new JPanel(new BorderLayout());
        panelWrapper.setOpaque(false);
        panelWrapper.setBorder(new EmptyBorder(10, 50, 10, 50));

        JPanel panelContingut = new JPanel(new BorderLayout());
        panelContingut.setOpaque(false);

        // --- Títol de la Card ---
        JLabel lblTitolCard = new JLabel("SELECCIONA LA PREGUNTA A ESBORRAR", SwingConstants.CENTER);
        lblTitolCard.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitolCard.setForeground(new Color(231, 76, 60)); // Color vermell per l'acció
        lblTitolCard.setBorder(new EmptyBorder(0, 0, 15, 0));
        panelContingut.add(lblTitolCard, BorderLayout.NORTH);

        // --- Llista Desplaçable de Preguntes ---
        panelLlistaPreguntesEsborrar = new JPanel();
        panelLlistaPreguntesEsborrar.setLayout(new BoxLayout(panelLlistaPreguntesEsborrar, BoxLayout.Y_AXIS));
        panelLlistaPreguntesEsborrar.setBackground(Color.WHITE);
        panelLlistaPreguntesEsborrar.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaPreguntesEsborrar);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        panelContingut.add(scrollPane, BorderLayout.CENTER);

        // --- Botó Tornar Enrere ---
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        panelSud.setOpaque(false);

        btnTornarEnrereEsborrar.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelSud.add(btnTornarEnrereEsborrar);

        panelContingut.add(panelSud, BorderLayout.SOUTH);

        panelWrapper.add(panelContingut, BorderLayout.CENTER);

        return panelWrapper;
    }


    // =========================================================================
    // 7. Mètodes de Suport (Canvi de Títol i Descripció)
    // =========================================================================

    /**
     * Actualitza totes les referències al nom de l'enquesta a la vista,
     * incloent el títol de la finestra i les etiquetes internes.
     * @param nouNom El nou nom de l'enquesta.
     */
    public void actualitzarNomEnquesta(String nouNom) {
        setTitle("Modificar Enquesta: " + nouNom);
        lblTitolEnquestaActual.setText(nouNom);
        lblTitolActualTitolCard.setText("Títol actual: " + nouNom);
        txtNouTitol.setText(nouNom); // Mantenir l'input actualitzat
        mostrarMissatgeConfirmacio("Títol de l'enquesta actualitzat correctament.");
        mostrarCard(CARD_ACCIONS);
    }

    /**
     * Actualitza totes les referències a la descripció de l'enquesta a la vista.
     * @param novaDescripcio La nova descripció de l'enquesta.
     */
    public void actualitzarDescripcioEnquesta(String novaDescripcio) {
        lblDescripcioActualDescripcioCard.setText("Descripció actual: " + novaDescripcio);
        txtNovaDescripcio.setText(novaDescripcio); // Mantenir l'input actualitzat
        mostrarMissatgeConfirmacio("Descripció de l'enquesta actualitzada correctament.");
        mostrarCard(CARD_ACCIONS);
    }


    // =========================================================================
    // 8. Mètodes de Suport (Esborrar Pregunta)
    // =========================================================================

    /**
     * Carrega la llista de preguntes al panell d'esborrament.
     */
    public void carregarPreguntesPerEsborrar() {
        panelLlistaPreguntesEsborrar.removeAll();

        List<PreguntaDTO> preguntes = ctrlVista.getPreguntesDeEnquestaActual();

        if (preguntes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("Aquesta enquesta no conté preguntes a esborrar.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(new Color(150, 150, 150));
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblNoTrobades);
            panelLlistaPreguntesEsborrar.add(wrapper);

        } else {
            for (PreguntaDTO pregunta : preguntes) {
                crearPanellPreguntaEsborrar(pregunta);
            }
        }

        panelLlistaPreguntesEsborrar.add(Box.createVerticalGlue());
        panelLlistaPreguntesEsborrar.revalidate();
        panelLlistaPreguntesEsborrar.repaint();
    }

    /**
     * Crea un component visual per a una pregunta amb la seva informació i botó d'esborrar.
     */
    private void crearPanellPreguntaEsborrar(PreguntaDTO pregunta) {
        JPanel panelPregunta = new JPanel(new BorderLayout(15, 0));
        panelPregunta.setOpaque(false);
        panelPregunta.setMaximumSize(new Dimension(850, 100));
        panelPregunta.setPreferredSize(new Dimension(850, 100));
        panelPregunta.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(8, 0, 8, 0),
                BorderFactory.createLineBorder(new Color(231, 76, 60), 1, true)
        ));

        // 1. Descripció (al centre)
        String opcionsHtml = "";
        if (pregunta.getOpcions() != null && !pregunta.getOpcions().isEmpty()) {
            opcionsHtml = "Opcions: " + String.join(", ", pregunta.getOpcions());
        }

        JLabel lblDescripcio = new JLabel("<html>"
                + "<b>Tipus:</b> " + pregunta.getTipus() + (pregunta.isObligatoria() ? " (Obligatòria)" : " (Opcional)") + "<br>"
                + "<b>Enunciat:</b> " + pregunta.getQuestion() + "<br>"
                + "<small style='color: #666;'>" + opcionsHtml + "</small>"
                + "</html>");
        lblDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcio.setBorder(new EmptyBorder(10, 15, 10, 15));
        panelPregunta.add(lblDescripcio, BorderLayout.CENTER);

        // 2. Botó d'Esborrar (a la dreta)
        RoundJButtonRed btnEsborrar = new RoundJButtonRed("Esborrar", new Dimension(150, 35));
        btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 14));

        btnEsborrar.addActionListener(e -> {
            // Usar una modal en lloc de JOptionPane
            // Implementació de modal simulada ja que JOptionPane està desaconsellat.
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Estàs segur que vols esborrar la pregunta:\n\"" + pregunta.getQuestion() + "\"?",
                    "Confirmar Esborrament",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                ctrlVista.esborrarPreguntaPulsat(pregunta.getIdPregunta(),pregunta.getQuestion());

            }
            mostrarCard(CARD_ESBORRAR_PREGUNTA);
        });

        JPanel panelBotoWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 30));
        panelBotoWrapper.setOpaque(false);
        panelBotoWrapper.add(btnEsborrar);

        panelPregunta.add(panelBotoWrapper, BorderLayout.EAST);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panelPregunta);

        panelLlistaPreguntesEsborrar.add(wrapper);
    }
    private JPanel crearPanelDesassignarRol() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(40, 50, 40, 50));

        // ---------------------------------------------
        // CENTRE: Formulari de Desassignació de Rol
        // ---------------------------------------------

        JPanel panelFormulari = new JPanel();
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setOpaque(false);

        // Títol
        JLabel lblTitol = new JLabel("Desassignar Rol a Usuari", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(231, 76, 60)); // Color vermell per desassignar
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFormulari.add(lblTitol);
        panelFormulari.add(Box.createVerticalStrut(30));

        // --- Grup 1: Username ---
        JLabel lblUsername = new JLabel("Nom d'Usuari (Username):", SwingConstants.LEFT);
        lblUsername.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblUsername);
        panelFormulari.add(Box.createVerticalStrut(5));

        txtUsernameDesassignar.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtUsernameDesassignar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtUsernameDesassignar.setMaximumSize(new Dimension(Integer.MAX_VALUE, txtUsernameDesassignar.getPreferredSize().height));
        panelFormulari.add(txtUsernameDesassignar);
        panelFormulari.add(Box.createVerticalStrut(20));

        // --- Grup 2: Rol ---
        JLabel lblRol = new JLabel("Selecciona el Rol a Desassignar:", SwingConstants.LEFT);
        lblRol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblRol.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblRol);
        panelFormulari.add(Box.createVerticalStrut(5));

        cmbRolDesassignar.setFont(new Font("SansSerif", Font.PLAIN, 16));
        cmbRolDesassignar.setBackground(Color.WHITE);
        cmbRolDesassignar.setMaximumSize(new Dimension(Integer.MAX_VALUE, cmbRolDesassignar.getPreferredSize().height));
        panelFormulari.add(cmbRolDesassignar);
        panelFormulari.add(Box.createVerticalGlue()); // Espai per empènyer els botons avall

        panelPrincipal.add(panelFormulari, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botons d'Acció
        // ---------------------------------------------

        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);

        // Estil dels botons
        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnAplicarDesassignar.setFont(btnFont);
        btnTornarDesassignar.setFont(btnFont);

        panelBotons.add(btnTornarDesassignar);
        panelBotons.add(btnAplicarDesassignar);

        JPanel panelSud = new JPanel(new BorderLayout());
        panelSud.setOpaque(false);
        panelSud.add(panelBotons, BorderLayout.SOUTH);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        return panelPrincipal;
    }


    // =========================================================================
    // 9. Mètodes de Suport Generals i Listeners
    // =========================================================================

    /**
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        // CARD_ACCIONS
        btnTornarEnrerePrincipal.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
        btnCanviarTitol.addActionListener(e -> mostrarCard(CARD_CANVIAR_TITOL));
        btnCanviarDescripcio.addActionListener(e -> mostrarCard(CARD_CANVIAR_DESCRIPCIO)); // NOU LISTENER
        btnCrearPreguntaAccio.addActionListener(e -> { netejarCamps(); mostrarCard(CARD_CREAR_PREGUNTA); });
        btnEsborrarPreguntaAccio.addActionListener(e -> mostrarCard(CARD_ESBORRAR_PREGUNTA));
        btnAssignarRol.addActionListener(e -> { // Listener per al NOU botó
            txtUsername.setText(""); // Netejar camp d'usuari
            cmbRol.setSelectedIndex(0); // Seleccionar Modificador per defecte
            mostrarCard(CARD_ASSIGNAR_ROL);
        });
        btnDesassignarRol.addActionListener(e -> { // Listener per al NOU botó Desassignar Rol
            txtUsernameDesassignar.setText(""); // Netejar camp d'usuari
            cmbRolDesassignar.setSelectedIndex(0); // Seleccionar Modificador per defecte
            mostrarCard(CARD_DESASSIGNAR_ROL);
        });

        // CARD_CANVIAR_TITOL
        btnTornarEnrereTitol.addActionListener(e -> mostrarCard(CARD_ACCIONS));
        btnAplicarCanviTitol.addActionListener(e -> modificarNomEnquestaPulsat(txtNouTitol.getText()));

        // CARD_CANVIAR_DESCRIPCIO (NOUS LISTENERS)
        btnTornarEnrereDescripcio.addActionListener(e -> mostrarCard(CARD_ACCIONS));
        btnAplicarCanviDescripcio.addActionListener(e -> aplicarCanviDescripcioPulsat(txtNovaDescripcio.getText()));
        btnAplicarCanviRol.addActionListener(e -> { // Listener per al NOU botó
            btnAplicarCanviRol(txtUsername.getText(),cmbRol.getSelectedItem().toString());
        });
        // CARD_ESBORRAR_PREGUNTA
        btnTornarEnrereEsborrar.addActionListener(e -> mostrarCard(CARD_ACCIONS));
        btnTornarRol.addActionListener(e -> {mostrarCard(CARD_ACCIONS);});
        btnCrearPreguntaSubmit.addActionListener(e -> {
            String tipus = (String) cmbTipusPregunta.getSelectedItem();
            String textPregunta = txtAreaPregunta.getText().trim();
            boolean esObligatoria = chkObligatoria.isSelected();
            ArrayList <String> opcions = new ArrayList<>();

            if (textPregunta.isEmpty()) {
                mostrarError("El text de la pregunta no pot ser buit.");
                return;
            }

            if (!("PreguntaNumerica".equals(tipus) || "PreguntaText".equals(tipus))) {
                opcions = obtenirOpcions();
                if (opcions.size() < 2) {
                    mostrarError("Les preguntes de selecció requereixen un mínim de dues opcions vàlides.");
                    return;
                }
            }

            ctrlVista.crearPreguntaPulsat(tipus, textPregunta, opcions, esObligatoria);
            // Netejar camps en èxit
            netejarCamps();
            mostrarMissatgeConfirmacio("PREGUNTA CREADA AMB EXIT!");
        });
        // Accions de la CARD_DESASSIGNAR_ROL (NOUS LISTENERS)
        btnAplicarDesassignar.addActionListener(e -> {
            String username = txtUsernameDesassignar.getText();
            String rol = (String) cmbRolDesassignar.getSelectedItem();
            ctrlVista.desassignarRolPulsat(username, rol);
            mostrarCard(CARD_ACCIONS);
        });
        btnTornarDesassignar.addActionListener(e -> mostrarCard(CARD_ACCIONS));
    }

    private void btnAplicarCanviRol(String txtUsername, String cmbRol) {

        ctrlVista.assignarRolPulsat(txtUsername, cmbRol);
        mostrarCard(CARD_ACCIONS);

    }
    /**
     * Recull les opcions de text del panell dinàmic (per a la Card Creació).
     */
    private ArrayList<String> obtenirOpcions() {
        ArrayList<String> opcions = new ArrayList<>();

        for (Component comp : panelLlistaOpcions.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel filaOpcio = (JPanel) comp;
                for (Component subComp : filaOpcio.getComponents()) {
                    if (subComp instanceof JTextField) {
                        String text = ((JTextField) subComp).getText().trim();
                        if (!text.isEmpty()) {
                            opcions.add(text);
                        }
                        break;
                    }
                }
            }
        }
        return opcions;
    }
    private void modificarNomEnquestaPulsat(String text) {
        ctrlVista.modificarNomEnquestaPulsat(text);
        actualitzarNomEnquesta(text);


    }

    private void aplicarCanviDescripcioPulsat(String text) {
        ctrlVista.aplicarCanviDescripcioPulsat(text);
        actualitzarDescripcioEnquesta(text);
        txtNovaDescripcio.setText(text);
        lblDescripcioActualDescripcioCard.setText("Descripció actual: " + text);

    }


    /**
     * Mostra la Card especificada al panell principal.
     * @param cardName El nom de la card a mostrar.
     */
    public void mostrarCard(String cardName) {
        // En cas de tornar a la card de títol, recarregar el valor actual
        if (cardName.equals(CARD_CANVIAR_TITOL)) {
            txtNouTitol.setText(ctrlVista.getEnquestaNom());
            lblTitolActualTitolCard.setText("Títol actual: " + ctrlVista.getEnquestaNom());
        }

        // En cas de canviar a la card de descripció, recarregar el valor actual
        if (cardName.equals(CARD_CANVIAR_DESCRIPCIO)) {
            String descripcioActual = ctrlVista.getDescripcioActual();
            txtNovaDescripcio.setText(descripcioActual);
            lblDescripcioActualDescripcioCard.setText("Descripció actual: " + descripcioActual);
        }

        cardLayout.show(panelCards, cardName);

        // Netejar missatge d'estat si tornem a la card d'accions
        if (cardName.equals(CARD_ACCIONS)) {
            lblMissatgeEstat.setText(" ");
        }

        // Si anem a la card d'esborrar, carreguem la llista
        if (cardName.equals(CARD_ESBORRAR_PREGUNTA)) {
            carregarPreguntesPerEsborrar();
        }
    }

    /**
     * Mostra un missatge d'error temporal a la part inferior de la vista.
     * @param missatge El missatge d'error.
     */
    public void mostrarError(String missatge) {
        lblMissatgeEstat.setForeground(Color.RED);
        lblMissatgeEstat.setText(missatge);
        Timer timer = new Timer(5000, e -> lblMissatgeEstat.setText(" "));
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Mostra un missatge de confirmació temporal.
     * @param missatge El missatge de confirmació.
     */
    public void mostrarMissatgeConfirmacio(String missatge) {
        lblMissatgeEstat.setForeground(new Color(39, 174, 96)); // Verd de confirmació
        lblMissatgeEstat.setText(missatge);
        Timer timer = new Timer(5000, e -> lblMissatgeEstat.setText(" "));
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Neteja tots els camps de creació de pregunta després de crear.
     */
    private void netejarCamps() {
        txtAreaPregunta.setText("");
        chkObligatoria.setSelected(false);
        cmbTipusPregunta.setSelectedIndex(0);

        panelLlistaOpcions.removeAll();
        afegirOpcioUI("Opció 1", true);
        afegirOpcioUI("Opció 2", true);

        actualitzarCardLayoutCreacio();

        panelCardsCreacio.revalidate();
        panelCardsCreacio.repaint();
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