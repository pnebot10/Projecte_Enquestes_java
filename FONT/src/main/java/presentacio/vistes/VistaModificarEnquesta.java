package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import presentacio.Controladors.CtrlVistaModificarEnquesta;
import dto.PreguntaDTO;

/**
 * Vista de la capa de presentació que permet modificar una enquesta seleccionada.
 * <p>
 * La interfície s’organitza mitjançant un {@link CardLayout} per canviar entre diferents pantalles:
 * accions principals, creació de preguntes, esborrament de preguntes, canvi de títol, canvi de descripció
 * i gestió de rols (assignació i desassignació).
 * <p>
 * Aquesta vista delega les accions de l’usuari al controlador
 * {@link presentacio.Controladors.CtrlVistaModificarEnquesta}.
 */
public class VistaModificarEnquesta extends JFrame {

    /** Panell contenidor de totes les pantalles (cards) de la vista. */
    private JPanel panelCards;

    /** Gestor de disposició que permet canviar entre les diferents pantalles (cards). */
    private CardLayout cardLayout;

    /** Nom de la card d’accions principals. */
    private static final String CARD_ACCIONS = "Accions";

    /** Nom de la card de creació de pregunta. */
    private static final String CARD_CREAR_PREGUNTA = "CrearPregunta";

    /** Nom de la card d’esborrament de pregunta. */
    private static final String CARD_ESBORRAR_PREGUNTA = "EsborrarPregunta";

    /** Nom de la card de canvi de títol. */
    private static final String CARD_CANVIAR_TITOL = "CanviarTitol";

    /** Nom de la card de canvi de descripció. */
    private static final String CARD_CANVIAR_DESCRIPCIO = "CanviarDescripcio";

    /** Nom de la card d’assignació de rol. */
    private static final String CARD_ASSIGNAR_ROL = "AssignarRol";

    /** Nom de la card de desassignació de rol. */
    private static final String CARD_DESASSIGNAR_ROL = "DesassignarRol";

    /** Etiqueta inferior per mostrar missatges d’estat (errors o confirmacions). */
    private final JLabel lblMissatgeEstat = new JLabel(" ");

    /** Etiqueta que mostra el títol de l’enquesta actual dins la vista. */
    private JLabel lblTitolEnquestaActual;

    /** Botó per accedir a l’esborrament de preguntes. */
    private final RoundJButton btnEsborrarPreguntaAccio = new RoundJButton("Esborrar Pregunta", new Dimension(300, 50));

    /** Botó per accedir a la creació de preguntes. */
    private final RoundJButton btnCrearPreguntaAccio = new RoundJButton("Crear Pregunta", new Dimension(300, 50));

    /** Botó per accedir al canvi de títol. */
    private final RoundJButton btnCanviarTitol = new RoundJButton("Canviar Títol", new Dimension(300, 50));

    /** Botó per accedir al canvi de descripció. */
    private final RoundJButton btnCanviarDescripcio = new RoundJButton("Canviar Descripció", new Dimension(300, 50));

    /** Botó per accedir a l’assignació de rol. */
    private final RoundJButton btnAssignarRol = new RoundJButton("Assignar Rol", new Dimension(300, 50));

    /** Botó per accedir a la desassignació de rol. */
    private final RoundJButton btnDesassignarRol = new RoundJButton("Desassignar Rol", new Dimension(300, 50));

    /** Botó per tornar enrere (acció crítica/vermella). */
    private final RoundJButtonRed btnTornarEnrerePrincipal = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    //Components de la CARD_ASSIGNAR_ROL

    /** Camp per introduir el nom d’usuari en l’assignació de rol. */
    private final JTextField txtUsername = new JTextField(30);

    /** Selector del rol a assignar. */
    private final JComboBox<String> cmbRol;

    /** Botó per aplicar l’assignació de rol. */
    private final RoundJButton btnAplicarCanviRol = new RoundJButton("Assignar Rol", new Dimension(200, 40));

    /** Botó per tornar enrere des de l’assignació de rol. */
    private final RoundJButtonRed btnTornarRol = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 40));

    //Components de la CARD_CANVIAR_TITOL

    /** Camp per introduir el nou títol de l’enquesta. */
    private final JTextField txtNouTitol = new JTextField(40);

    /** Botó per aplicar el canvi de títol. */
    private final RoundJButton btnAplicarCanviTitol = new RoundJButton("Aplicar Canvi", new Dimension(200, 45));

    /** Botó per cancel·lar i tornar enrere en el canvi de títol. */
    private final RoundJButtonRed btnTornarEnrereTitol = new RoundJButtonRed("Cancel·lar", new Dimension(200, 45));

    /** Etiqueta informativa amb el títol actual a la card de canvi de títol. */
    private JLabel lblTitolActualTitolCard;

    //Components de la CARD_CANVIAR_DESCRIPCIO

    /** Àrea per introduir la nova descripció de l’enquesta. */
    private final JTextArea txtNovaDescripcio = new JTextArea(10, 60);

    /** Botó per aplicar el canvi de descripció. */
    private final RoundJButton btnAplicarCanviDescripcio = new RoundJButton("Aplicar Canvi", new Dimension(200, 45));

    /** Botó per cancel·lar i tornar enrere en el canvi de descripció. */
    private final RoundJButtonRed btnTornarEnrereDescripcio = new RoundJButtonRed("Cancel·lar", new Dimension(200, 45));

    /** Etiqueta informativa amb la descripció actual a la card de canvi de descripció. */
    private JLabel lblDescripcioActualDescripcioCard;

    /** Àrea de text no editable que mostra la descripció actual de l’enquesta. */
    private final JTextArea txtDescripcioActual = new JTextArea(8, 60);

    //Components de la CARD_CREAR_PREGUNTA

    /** Tipus de preguntes disponibles per crear. */
    private final String[] TIPUS_PREGUNTES = {
            "PreguntaNumerica",
            "PreguntaText",
            "PreguntaOrdenada",
            "PreguntaNoOrdenadaUnica",
            "PreguntaNoOrdenadaMultiple"
    };

    /** Selector del tipus de pregunta. */
    private final JComboBox<String> cmbTipusPregunta = new JComboBox<>(TIPUS_PREGUNTES);

    /** Àrea de text per escriure l’enunciat de la pregunta. */
    private final JTextArea txtAreaPregunta = new JTextArea(3, 40);

    /** Check per indicar si la pregunta és obligatòria. */
    private final JCheckBox chkObligatoria = new JCheckBox("Pregunta Obligatòria");

    /** Botó per confirmar la creació de la pregunta. */
    private final RoundJButton btnCrearPreguntaSubmit = new RoundJButton("Crear Pregunta", new Dimension(220, 45));

    /** Panell de cards intern per al subformulari de creació (simple/opcions). */
    private JPanel panelCardsCreacio;

    /** Layout del subformulari de creació (simple/opcions). */
    private CardLayout cardLayoutCreacio;

    /** Panell per a preguntes simples (sense opcions). */
    private JPanel panelSimple;

    /** Panell per a preguntes amb opcions. */
    private JPanel panelOpcions;

    /** Panell que conté la llista dinàmica d’opcions. */
    private JPanel panelLlistaOpcions;

    //Components de la CARD_ESBORRAR_PREGUNTA

    /** Panell que conté la llista de preguntes que es poden esborrar. */
    private JPanel panelLlistaPreguntesEsborrar;

    /** Botó per cancel·lar i tornar enrere a la card d’accions. */
    private final RoundJButtonRed btnTornarEnrereEsborrar = new RoundJButtonRed("Cancel·lar", new Dimension(220, 45));

    //Components de la CARD_DESASSIGNAR_ROL

    /** Camp per introduir el nom d’usuari en la desassignació de rol. */
    private final JTextField txtUsernameDesassignar = new JTextField(30);

    /** Selector del rol a desassignar. */
    private final JComboBox<String> cmbRolDesassignar;

    /** Botó per aplicar la desassignació de rol. */
    private final RoundJButtonRed btnAplicarDesassignar = new RoundJButtonRed("Desassignar Rol", new Dimension(200, 40));

    /** Botó per tornar enrere des de la desassignació de rol. */
    private final RoundJButton btnTornarDesassignar = new RoundJButton("Tornar Enrere", new Dimension(200, 40));

    /**
     * Construeix la vista de modificació d’enquesta i inicialitza tots els components gràfics.
     * <p>
     * Carrega la informació inicial de l’enquesta actual (títol i descripció) des del controlador
     * {@link presentacio.Controladors.CtrlVistaModificarEnquesta}.
     */
    public VistaModificarEnquesta() {
        this.lblTitolEnquestaActual = new JLabel(CtrlVistaModificarEnquesta.getInstance().getEnquestaNom(), SwingConstants.CENTER);

        String[] rols = {"MODIFICADOR", "RESPONENT"};
        this.cmbRolDesassignar = new JComboBox<>(rols);
        this.cmbRol = new JComboBox<>(rols);

        setTitle("Modificar Enquesta: " + CtrlVistaModificarEnquesta.getInstance().getEnquestaNom());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setPreferredSize(new Dimension(950, 750));

        this.lblTitolActualTitolCard = new JLabel("Títol actual: " + CtrlVistaModificarEnquesta.getInstance().getEnquestaNom(), SwingConstants.LEFT);
        this.lblDescripcioActualDescripcioCard = new JLabel("Descripció actual: " + CtrlVistaModificarEnquesta.getInstance().getDescripcioActual(), SwingConstants.LEFT);
        inicialitzarComponents();
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Inicialitza i configura els components principals de la interfície.
     * <p>
     * Crea el panell principal, defineix el {@link CardLayout}, afegeix totes les cards disponibles
     * i assigna els listeners dels botons.
     */
    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        cardLayout = new CardLayout();
        panelCards = new JPanel(cardLayout);
        panelCards.setOpaque(false);

        JPanel panelAccions = crearPanelAccions();
        panelCards.add(panelAccions, CARD_ACCIONS);

        JPanel panelCanviarTitol = crearPanelCanviarTitol();
        panelCards.add(panelCanviarTitol, CARD_CANVIAR_TITOL);

        JPanel panelCanviarDescripcio = crearPanelCanviarDescripcio();
        panelCards.add(panelCanviarDescripcio, CARD_CANVIAR_DESCRIPCIO);

        JPanel panelCrearPregunta = crearPanelCrearPregunta();
        panelCards.add(panelCrearPregunta, CARD_CREAR_PREGUNTA);

        JPanel panelEsborrarPregunta = crearPanelEsborrarPregunta();
        panelCards.add(panelEsborrarPregunta, CARD_ESBORRAR_PREGUNTA);

        JPanel panelAssignarRol = crearPanelAssignarRol();
        panelCards.add(panelAssignarRol, CARD_ASSIGNAR_ROL);

        JPanel panelDesassignarRol = crearPanelDesassignarRol();
        panelCards.add(panelDesassignarRol, CARD_DESASSIGNAR_ROL);

        panelPrincipal.add(panelCards, BorderLayout.CENTER);
        panelPrincipal.add(crearpaneltitol(), BorderLayout.NORTH);

        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        lblMissatgeEstat.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblMissatgeEstat.setHorizontalAlignment(SwingConstants.CENTER);
        panelSud.add(lblMissatgeEstat);
        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        this.setContentPane(panelPrincipal);

        mostrarCard(CARD_ACCIONS);
        asignarListeners();

        afegirOpcioUI("Opció 1", true);
        afegirOpcioUI("Opció 2", true);
    }

    /**
     * Crea el panell superior amb el títol general de la pantalla i el nom de l’enquesta actual.
     *
     * @return panell superior amb informació de context
     */
    private JPanel crearpaneltitol() {
        JPanel panellsuperior = new JPanel(new BorderLayout());
        panellsuperior.setOpaque(false);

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

        panellsuperior.add(titolsWrapper, BorderLayout.CENTER);
        panellsuperior.add(Box.createHorizontalStrut(200), BorderLayout.WEST);
        panellsuperior.add(Box.createHorizontalStrut(200), BorderLayout.EAST);

        return panellsuperior;
    }

    /**
     * Crea la card d’accions principals.
     * <p>
     * Inclou els botons per crear/esborrar preguntes, canviar títol/descripció i gestionar rols,
     * així com el botó per tornar enrere.
     *
     * @return panell corresponent a la card d’accions
     */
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

        gbc.gridx = 0; gbc.gridy = 0;
        panelOpcions.add(btnCrearPreguntaAccio, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnEsborrarPreguntaAccio, gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        panelOpcions.add(btnCanviarTitol, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnCanviarDescripcio, gbc);

        gbc.gridx = 2; gbc.gridy = 0;
        panelOpcions.add(btnAssignarRol, gbc);

        gbc.gridy = 1;
        panelOpcions.add(btnDesassignarRol, gbc);

        panelWrapper.add(panelOpcions, BorderLayout.CENTER);

        JPanel panelTornar = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        panelTornar.setOpaque(false);
        btnTornarEnrerePrincipal.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelTornar.add(btnTornarEnrerePrincipal);
        panelWrapper.add(panelTornar, BorderLayout.SOUTH);

        return panelWrapper;
    }

    /**
     * Crea el panell per a la funcionalitat d'assignació de rol.
     *
     * @return panell d’assignació de rol
     */
    private JPanel crearPanelAssignarRol() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(40, 50, 40, 50));

        JPanel panelFormulari = new JPanel();
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setOpaque(false);

        JLabel lblTitol = new JLabel("Assignar Rol a Usuari", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFormulari.add(lblTitol);
        panelFormulari.add(Box.createVerticalStrut(30));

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

        JLabel lblRol = new JLabel("Selecciona el Rol a Assignar:", SwingConstants.LEFT);
        lblRol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblRol.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblRol);
        panelFormulari.add(Box.createVerticalStrut(5));

        cmbRol.setFont(new Font("SansSerif", Font.PLAIN, 16));
        cmbRol.setBackground(Color.WHITE);
        cmbRol.setMaximumSize(new Dimension(Integer.MAX_VALUE, cmbRol.getPreferredSize().height));
        panelFormulari.add(cmbRol);
        panelFormulari.add(Box.createVerticalGlue());

        panelPrincipal.add(panelFormulari, BorderLayout.CENTER);

        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);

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

    /**
     * Crea i retorna el panell per modificar el títol de l’enquesta.
     *
     * @return panell de canvi de títol
     */
    private JPanel crearPanelCanviarTitol() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setOpaque(false);
        panelPrincipal.setBorder(new EmptyBorder(50, 150, 50, 150));

        JPanel panelContingut = new JPanel(new GridBagLayout());
        panelContingut.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(0, 0, 0, 0);

        JLabel lblTitol = new JLabel("Modificar Títol de l'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        gbc.gridy = 0;
        panelContingut.add(lblTitol, gbc);

        gbc.gridy = 1;
        panelContingut.add(Box.createVerticalStrut(25), gbc);

        lblTitolActualTitolCard.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblTitolActualTitolCard.setForeground(new Color(100, 100, 100));

        String titolActual = CtrlVistaModificarEnquesta.getInstance().getEnquestaNom();
        lblTitolActualTitolCard.setText(
                "<html><body style='width:600px'>"
                        + "<b>Títol actual:</b><br>"
                        + titolActual
                        + "</body></html>"
        );

        gbc.gridy = 2;
        panelContingut.add(lblTitolActualTitolCard, gbc);
        gbc.gridy = 3;
        panelContingut.add(Box.createVerticalStrut(15), gbc);

        JLabel lblNouTitol = new JLabel("Nou Títol:");
        lblNouTitol.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridy = 4;
        panelContingut.add(lblNouTitol, gbc);

        gbc.gridy = 5;
        panelContingut.add(Box.createVerticalStrut(5), gbc);

        txtNouTitol.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtNouTitol.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtNouTitol.setMaximumSize(new Dimension(Integer.MAX_VALUE, txtNouTitol.getPreferredSize().height));
        gbc.gridy = 6;
        panelContingut.add(txtNouTitol, gbc);

        gbc.gridy = 7;
        panelContingut.add(Box.createVerticalStrut(30), gbc);
        panelPrincipal.add(panelContingut, BorderLayout.CENTER);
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


    /**
     * Crea i retorna el panell per modificar la descripció de l’enquesta.
     *
     * @return panell de canvi de descripció
     */
    private JPanel crearPanelCanviarDescripcio() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setOpaque(false);
        panelPrincipal.setBorder(new EmptyBorder(50, 150, 50, 150));

        JPanel panelContingut = new JPanel(new GridBagLayout());
        panelContingut.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(0, 0, 0, 0);

        JLabel lblTitol = new JLabel("Modificar Descripció de l'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panelContingut.add(lblTitol, gbc);

        gbc.gridy = 1;
        panelContingut.add(Box.createVerticalStrut(25), gbc);

        JLabel lblDescActual = new JLabel("Descripció actual:");
        lblDescActual.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 14));
        lblDescActual.setForeground(new Color(100, 100, 100));
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        panelContingut.add(lblDescActual, gbc);

        gbc.gridy = 3;
        panelContingut.add(Box.createVerticalStrut(6), gbc);

        String descActual = CtrlVistaModificarEnquesta.getInstance().getDescripcioActual();
        if (descActual == null) descActual = "";

        txtDescripcioActual.setFont(new Font("SansSerif", Font.ITALIC, 14));
        txtDescripcioActual.setForeground(new Color(100, 100, 100));
        txtDescripcioActual.setBackground(new Color(245, 245, 245));
        txtDescripcioActual.setEditable(false);
        txtDescripcioActual.setFocusable(false);
        txtDescripcioActual.setLineWrap(true);
        txtDescripcioActual.setWrapStyleWord(true);
        txtDescripcioActual.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtDescripcioActual.setText(descActual);
        txtDescripcioActual.setCaretPosition(0);

        JScrollPane scrollActual = new JScrollPane(txtDescripcioActual);
        scrollActual.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        scrollActual.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollActual.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollActual.setPreferredSize(new Dimension(600, 180));
        scrollActual.getVerticalScrollBar().setUnitIncrement(16);
        scrollActual.getVerticalScrollBar().setPreferredSize(new Dimension(14, Integer.MAX_VALUE));

        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 0.0;
        scrollActual.setPreferredSize(new Dimension(600, 10));
        scrollActual.setMinimumSize(new Dimension(600, 10));

        gbc.weighty = 0.35;          // li donem pes perquè no quedi aixafat
        gbc.fill = GridBagConstraints.BOTH;
        gbc.ipady = 120;

        panelContingut.add(scrollActual, gbc);
        gbc.ipady = 0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 5;
        panelContingut.add(Box.createVerticalStrut(15), gbc);

        JLabel lblNouDescripcio = new JLabel("Nova Descripció:");
        lblNouDescripcio.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridy = 6;
        panelContingut.add(lblNouDescripcio, gbc);

        gbc.gridy = 7;
        panelContingut.add(Box.createVerticalStrut(5), gbc);

        txtNovaDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtNovaDescripcio.setLineWrap(true);
        txtNovaDescripcio.setWrapStyleWord(true);
        txtNovaDescripcio.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtNovaDescripcio.setText(descActual);

        JScrollPane scrollNova = new JScrollPane(txtNovaDescripcio);
        scrollNova.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        scrollNova.setPreferredSize(new Dimension(600, 120));
        scrollNova.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollNova.getVerticalScrollBar().setPreferredSize(new Dimension(14, Integer.MAX_VALUE));

        gbc.gridy = 8;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        panelContingut.add(scrollNova, gbc);

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0.0;

        gbc.gridy = 9;
        panelContingut.add(Box.createVerticalStrut(30), gbc);

        panelPrincipal.add(panelContingut, BorderLayout.CENTER);

        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);
        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnAplicarCanviDescripcio.setFont(btnFont);
        btnTornarEnrereDescripcio.setFont(btnFont);
        panelBotons.add(btnTornarEnrereDescripcio);
        panelBotons.add(btnAplicarCanviDescripcio);
        panelPrincipal.add(panelBotons, BorderLayout.SOUTH);

        return panelPrincipal;
    }


    /**
     * Crea i retorna el panell per a la creació de preguntes.
     *
     * @return panell de creació de preguntes
     */
    private JPanel crearPanelCrearPregunta() {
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

        JPanel panelSeleccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 5));
        panelSeleccio.setOpaque(false);

        JLabel lblTipus = new JLabel("Tipus:", SwingConstants.RIGHT);
        lblTipus.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelSeleccio.add(lblTipus);

        cmbTipusPregunta.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cmbTipusPregunta.setPreferredSize(new Dimension(250, 35));
        panelSeleccio.add(cmbTipusPregunta);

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

        cardLayoutCreacio = new CardLayout();
        panelCardsCreacio = new JPanel(cardLayoutCreacio);
        panelCardsCreacio.setOpaque(false);

        panelSimple = crearPanelSimple();
        panelOpcions = crearPanelOpcions();

        panelCardsCreacio.add(panelSimple, "Simple");
        panelCardsCreacio.add(panelOpcions, "Opcions");

        panelContingut.add(panelCardsCreacio);

        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        panelBotons.setOpaque(false);

        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);
        btnCrearPreguntaSubmit.setFont(buttonFont);

        RoundJButtonRed btnTornarEnrereCreacio = new RoundJButtonRed("Tornar Enrere", new Dimension(220, 45));
        btnTornarEnrereCreacio.setFont(buttonFont);
        btnTornarEnrereCreacio.addActionListener(e -> mostrarCard(CARD_ACCIONS));

        panelBotons.add(btnCrearPreguntaSubmit);
        panelBotons.add(btnTornarEnrereCreacio);

        panelContingut.add(Box.createRigidArea(new Dimension(0, 20)));
        panelContingut.add(panelBotons);

        panelWrapper.add(panelContingut, BorderLayout.CENTER);

        return panelWrapper;
    }

    /**
     * Crea el panell base per a la creació de preguntes sense opcions (numèriques o de text).
     *
     * @return panell simple de creació de pregunta
     */
    private JPanel crearPanelSimple() {
        return new JPanel();
    }

    /**
     * Crea i retorna el panell per a les opcions de preguntes de selecció/ordenació.
     *
     * @return panell d’opcions
     */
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

        panelLlistaOpcions = new JPanel();
        panelLlistaOpcions.setLayout(new BoxLayout(panelLlistaOpcions, BoxLayout.Y_AXIS));
        panelLlistaOpcions.setBackground(new Color(245, 245, 245));

        JScrollPane scrollOpcions = new JScrollPane(panelLlistaOpcions);
        scrollOpcions.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollOpcions.setBorder(BorderFactory.createEmptyBorder());

        panel.add(scrollOpcions, BorderLayout.CENTER);

        RoundJButton btnAfegirOpcio = new RoundJButton("afegir", new Dimension(150, 30));
        JPanel panelAfegir = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelAfegir.setOpaque(false);
        btnAfegirOpcio.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAfegirOpcio.setPreferredSize(new Dimension(150, 30));
        panelAfegir.add(btnAfegirOpcio);

        panel.add(panelAfegir, BorderLayout.SOUTH);

        afegirOpcioUI("Opció 1", false);
        afegirOpcioUI("Opció 2", true);
        btnAfegirOpcio.addActionListener(e -> afegirOpcioUI("NOVA Opcio", false));

        return panel;
    }

    /**
     * Actualitza la card visible dins el sub-panell de creació de preguntes.
     * <p>
     * Nota: aquest mètode queda preparat per a futures ampliacions de la lògica de canvi de cards.
     */
    private void actualitzarCardLayoutCreacio() {
    }

    /**
     * Afegeix un camp d’opció a la llista d’opcions de la interfície.
     *
     * @param textInicial text inicial del camp
     * @param esInicial indica si és una opció carregada per defecte a l’inici
     */
    private void afegirOpcioUI(String textInicial, boolean esInicial) {
        JPanel filaOpcio = new JPanel(new BorderLayout(5, 0));
        filaOpcio.setOpaque(false);
        filaOpcio.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        filaOpcio.setBorder(new EmptyBorder(5, 5, 5, 5));

        JTextField txtOpcio = new JTextField(textInicial);
        txtOpcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtOpcio.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        JButton btnEsborrar = new RoundJButtonRed("BORRAR", new Dimension(30, 30));
        btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnEsborrar.setPreferredSize(new Dimension(30, 30));
        btnEsborrar.setMargin(new Insets(0, 0, 0, 0));

        btnEsborrar.addActionListener(e -> {
            panelLlistaOpcions.remove(filaOpcio);
            panelLlistaOpcions.revalidate();
            panelLlistaOpcions.repaint();
        });

        filaOpcio.add(txtOpcio, BorderLayout.CENTER);
        filaOpcio.add(btnEsborrar, BorderLayout.EAST);

        panelLlistaOpcions.add(filaOpcio);
        panelLlistaOpcions.revalidate();
        panelLlistaOpcions.repaint();
    }

    /**
     * Crea i retorna el panell per a l'esborrament de preguntes.
     *
     * @return panell d'esborrament de preguntes
     */
    private JPanel crearPanelEsborrarPregunta() {
        JPanel panelWrapper = new JPanel(new BorderLayout());
        panelWrapper.setOpaque(false);
        panelWrapper.setBorder(new EmptyBorder(10, 50, 10, 50));

        JPanel panelContingut = new JPanel(new BorderLayout());
        panelContingut.setOpaque(false);

        JLabel lblTitolCard = new JLabel("SELECCIONA LA PREGUNTA A ESBORRAR", SwingConstants.CENTER);
        lblTitolCard.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitolCard.setForeground(new Color(231, 76, 60));
        lblTitolCard.setBorder(new EmptyBorder(0, 0, 15, 0));
        panelContingut.add(lblTitolCard, BorderLayout.NORTH);

        panelLlistaPreguntesEsborrar = new JPanel();
        panelLlistaPreguntesEsborrar.setLayout(new BoxLayout(panelLlistaPreguntesEsborrar, BoxLayout.Y_AXIS));
        panelLlistaPreguntesEsborrar.setBackground(Color.WHITE);
        panelLlistaPreguntesEsborrar.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaPreguntesEsborrar);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        panelContingut.add(scrollPane, BorderLayout.CENTER);

        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        panelSud.setOpaque(false);

        btnTornarEnrereEsborrar.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelSud.add(btnTornarEnrereEsborrar);

        panelContingut.add(panelSud, BorderLayout.SOUTH);

        panelWrapper.add(panelContingut, BorderLayout.CENTER);

        return panelWrapper;
    }

    /**
     * Actualitza totes les referències al nom de l'enquesta a la vista,
     * incloent el títol de la finestra i les etiquetes internes.
     *
     * @param nouNom nou nom de l'enquesta
     */
    public void actualitzarNomEnquesta(String nouNom) {
        setTitle("Modificar Enquesta: " + nouNom);
        lblTitolEnquestaActual.setText(nouNom);
        lblTitolActualTitolCard.setText("Títol actual: " + nouNom);
        txtNouTitol.setText(nouNom);
        mostrarMissatgeConfirmacio("Títol de l'enquesta actualitzat correctament.");
        mostrarCard(CARD_ACCIONS);
    }

    /**
     * Actualitza totes les referències a la descripció de l'enquesta a la vista.
     *
     * @param novaDescripcio nova descripció de l'enquesta
     */
    public void actualitzarDescripcioEnquesta(String novaDescripcio) {
        if (novaDescripcio == null) novaDescripcio = "";
        txtDescripcioActual.setText(novaDescripcio);
        txtDescripcioActual.setCaretPosition(0);
        txtNovaDescripcio.setText(novaDescripcio);
        mostrarMissatgeConfirmacio("Descripció de l'enquesta actualitzada correctament.");
        mostrarCard(CARD_ACCIONS);
    }



    /**
     * Carrega la llista de preguntes al panell d'esborrament.
     * <p>
     * Si no hi ha preguntes, mostra un missatge informatiu.
     */
    public void carregarPreguntesPerEsborrar() {
        panelLlistaPreguntesEsborrar.removeAll();

        List<PreguntaDTO> preguntes = CtrlVistaModificarEnquesta.getInstance().getPreguntesDeEnquestaActual();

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
     * Crea el component visual d’una pregunta dins la llista d’esborrament, mostrant-ne la informació
     * i afegint un botó per executar l’acció d’esborrar.
     *
     * @param pregunta DTO de la pregunta que es mostrarà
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

        RoundJButtonRed btnEsborrar = new RoundJButtonRed("Esborrar", new Dimension(150, 35));
        btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 14));

        btnEsborrar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Estàs segur que vols esborrar la pregunta:\n\"" + pregunta.getQuestion() + "\"?",
                    "Confirmar Esborrament",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                CtrlVistaModificarEnquesta.getInstance().esborrarPreguntaPulsat(
                        pregunta.getIdPregunta()
                );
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

    /**
     * Crea i retorna el panell per desassignar un rol a un usuari a l'enquesta.
     *
     * @return panell de desassignació de rol
     */
    private JPanel crearPanelDesassignarRol() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(40, 50, 40, 50));

        JPanel panelFormulari = new JPanel();
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setOpaque(false);

        JLabel lblTitol = new JLabel("Desassignar Rol a Usuari", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(231, 76, 60));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFormulari.add(lblTitol);
        panelFormulari.add(Box.createVerticalStrut(30));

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

        JLabel lblRol = new JLabel("Selecciona el Rol a Desassignar:", SwingConstants.LEFT);
        lblRol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblRol.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblRol);
        panelFormulari.add(Box.createVerticalStrut(5));

        cmbRolDesassignar.setFont(new Font("SansSerif", Font.PLAIN, 16));
        cmbRolDesassignar.setBackground(Color.WHITE);
        cmbRolDesassignar.setMaximumSize(new Dimension(Integer.MAX_VALUE, cmbRolDesassignar.getPreferredSize().height));
        panelFormulari.add(cmbRolDesassignar);
        panelFormulari.add(Box.createVerticalGlue());

        panelPrincipal.add(panelFormulari, BorderLayout.CENTER);

        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);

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

    /**
     * Assigna els listeners als components de la interfície.
     */
    private void asignarListeners() {
        btnTornarEnrerePrincipal.addActionListener(e -> CtrlVistaModificarEnquesta.getInstance().tornarEnrerePulsat());
        btnCanviarTitol.addActionListener(e -> mostrarCard(CARD_CANVIAR_TITOL));
        btnCanviarDescripcio.addActionListener(e -> mostrarCard(CARD_CANVIAR_DESCRIPCIO));
        btnCrearPreguntaAccio.addActionListener(e -> { netejarCamps(); mostrarCard(CARD_CREAR_PREGUNTA); });
        btnEsborrarPreguntaAccio.addActionListener(e -> mostrarCard(CARD_ESBORRAR_PREGUNTA));

        btnAssignarRol.addActionListener(e -> {
            txtUsername.setText("");
            cmbRol.setSelectedIndex(0);
            mostrarCard(CARD_ASSIGNAR_ROL);
        });

        btnDesassignarRol.addActionListener(e -> {
            txtUsernameDesassignar.setText("");
            cmbRolDesassignar.setSelectedIndex(0);
            mostrarCard(CARD_DESASSIGNAR_ROL);
        });

        btnTornarEnrereTitol.addActionListener(e -> mostrarCard(CARD_ACCIONS));
        btnAplicarCanviTitol.addActionListener(e -> {
            CtrlVistaModificarEnquesta.getInstance().modificarNomEnquestaPulsat(txtNouTitol.getText());
            actualitzarNomEnquesta(txtNouTitol.getText());
        });

        btnTornarEnrereDescripcio.addActionListener(e -> mostrarCard(CARD_ACCIONS));
        btnAplicarCanviDescripcio.addActionListener(e -> {
            CtrlVistaModificarEnquesta.getInstance().aplicarCanviDescripcioPulsat(txtNovaDescripcio.getText());
            actualitzarDescripcioEnquesta(txtNovaDescripcio.getText());
            txtNovaDescripcio.setText(txtNovaDescripcio.getText());
            Object o = lblDescripcioActualDescripcioCard.getClientProperty("descAreaActual");
            if (o instanceof JTextArea) {
                ((JTextArea) o).setText(txtNovaDescripcio.getText());
                ((JTextArea) o).setCaretPosition(0);
            }
        });

        btnAplicarCanviRol.addActionListener(e -> {
            CtrlVistaModificarEnquesta.getInstance().assignarRolPulsat(txtUsername.getText(), cmbRol.getSelectedItem().toString());
            mostrarCard(CARD_ACCIONS);
        });

        btnTornarEnrereEsborrar.addActionListener(e -> mostrarCard(CARD_ACCIONS));
        btnTornarRol.addActionListener(e -> mostrarCard(CARD_ACCIONS));

        btnCrearPreguntaSubmit.addActionListener(e -> {
            String tipus = (String) cmbTipusPregunta.getSelectedItem();
            String textPregunta = txtAreaPregunta.getText().trim();
            boolean esObligatoria = chkObligatoria.isSelected();
            ArrayList<String> opcions = new ArrayList<>();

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

            CtrlVistaModificarEnquesta.getInstance().crearPreguntaPulsat(tipus, textPregunta, opcions, esObligatoria);
            netejarCamps();
            mostrarMissatgeConfirmacio("PREGUNTA CREADA AMB EXIT!");
        });

        btnAplicarDesassignar.addActionListener(e -> {
            String username = txtUsernameDesassignar.getText();
            String rol = (String) cmbRolDesassignar.getSelectedItem();
            CtrlVistaModificarEnquesta.getInstance().desassignarRolPulsat(username, rol);
            mostrarCard(CARD_ACCIONS);
        });

        btnTornarDesassignar.addActionListener(e -> mostrarCard(CARD_ACCIONS));
    }

    /**
     * Obté les opcions introduïdes al panell dinàmic d’opcions.
     *
     * @return llista d’opcions vàlides (no buides)
     */
    private ArrayList<String> obtenirOpcions() {
        ArrayList<String> opcions = new ArrayList<>();

        for (Component comp : panelLlistaOpcions.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel filaOpcio = (JPanel) comp;
                for (Component subComp : filaOpcio.getComponents()) {
                    if (subComp instanceof JTextField) {
                        String text = ((JTextField) subComp).getText().trim();
                        if (!text.isEmpty()) opcions.add(text);
                        break;
                    }
                }
            }
        }
        return opcions;
    }

    /**
     * Mostra la card indicada al panell principal.
     * <p>
     * En funció de la card, es recarrega informació dinàmica (títol/descripció) o es carrega la llista
     * de preguntes a esborrar.
     *
     * @param cardName nom de la card a mostrar
     */
    public void mostrarCard(String cardName) {
        if (cardName.equals(CARD_CANVIAR_TITOL)) {
            txtNouTitol.setText(CtrlVistaModificarEnquesta.getInstance().getEnquestaNom());
            String titol = CtrlVistaModificarEnquesta.getInstance().getEnquestaNom();
            lblTitolActualTitolCard.setText(
                    "<html><body style='width:600px'><b>Títol actual:</b><br>" + (titol == null ? "" : titol) + "</body></html>"
            );
        }

        if (cardName.equals(CARD_CANVIAR_DESCRIPCIO)) {
            String descripcioActual = CtrlVistaModificarEnquesta.getInstance().getDescripcioActual();
            if (descripcioActual == null) descripcioActual = "";
            txtNovaDescripcio.setText(descripcioActual);
            txtDescripcioActual.setText(descripcioActual);
            txtDescripcioActual.setCaretPosition(0);
        }

        cardLayout.show(panelCards, cardName);

        if (cardName.equals(CARD_ACCIONS)) {
            lblMissatgeEstat.setText(" ");
        }

        if (cardName.equals(CARD_ESBORRAR_PREGUNTA)) {
            carregarPreguntesPerEsborrar();
        }
    }


    /**
     * Mostra un missatge d'error temporal a la part inferior de la vista.
     *
     * @param missatge text de l’error a mostrar
     */
    public void mostrarError(String missatge) {
        lblMissatgeEstat.setForeground(Color.RED);
        lblMissatgeEstat.setText(missatge);
        Timer timer = new Timer(5000, e -> lblMissatgeEstat.setText(" "));
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Mostra un missatge de confirmació temporal a la part inferior de la vista.
     *
     * @param missatge text de confirmació a mostrar
     */
    public void mostrarMissatgeConfirmacio(String missatge) {
        lblMissatgeEstat.setForeground(new Color(39, 174, 96));
        lblMissatgeEstat.setText(missatge);
        Timer timer = new Timer(5000, e -> lblMissatgeEstat.setText(" "));
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Neteja els camps utilitzats en la creació de preguntes i reinicialitza les opcions per defecte.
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
     * <p>
     * Abans de mostrar-la, comprova si l’usuari pot gestionar rols per tal d’ensenyar o amagar
     * els botons d’assignació i desassignació.
     */
    public void ferVisible() {
        String nom = CtrlVistaModificarEnquesta.getInstance().getEnquestaNom();
        String desc = CtrlVistaModificarEnquesta.getInstance().getDescripcioActual();

        setTitle("Modificar Enquesta: " + nom);
        lblTitolEnquestaActual.setText(nom);
        lblTitolActualTitolCard.setText("Títol actual: " + nom);
        if (desc == null) desc = "";
        txtDescripcioActual.setText(desc);
        txtDescripcioActual.setCaretPosition(0);

        boolean pot = CtrlVistaModificarEnquesta.getInstance().potGestionarRols();
        btnAssignarRol.setVisible(pot);
        btnDesassignarRol.setVisible(pot);
        String nenq = CtrlVistaModificarEnquesta.getInstance().getEnquestaNom();
        lblTitolEnquestaActual.setText(nenq);
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}
