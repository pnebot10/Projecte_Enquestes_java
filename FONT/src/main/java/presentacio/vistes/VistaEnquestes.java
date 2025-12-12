package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.List;

import dto.EnquestaDTO;
import presentacio.Controladors.CtrlVistaEnquestes;
/**
 * Vista de gestió d'enquestes de la capa de presentació.
 * <p>
 * Aquesta finestra permet visualitzar les enquestes disponibles i executar accions com
 * crear una enquesta nova (des de zero o a partir d'una plantilla), esborrar, modificar, importar una enquesta
 * des d'un fitxer extern i exportar una enquesta a un directori escollit.
 * <p>
 * La navegació de la vista es gestiona mitjançant un {@link CardLayout}, que va aleternant
 * entre diversos panells segons el mode actual (llista, detall d'exportació, importació,
 * menú de creació, etc.).
 */
public class VistaEnquestes extends JFrame {
    // Panells per alternar entre modes (Gestió amb CardLayout)
    /** Contenidor principal que agrupa totes les pantalles de la vista. */
    private JPanel panelCards;
    /** Card del mode llista: mostra totes les enquestes disponibles i les seves accions. */
    private JPanel panelLlistaEnquestes;
    /** Card del mode exportació: mostra el detall d'exportació i permet triar el directori de sortida. */
    private JPanel panelDetallExportacio;
    /** Card del mode importació: permet seleccionar un fitxer i confirmar la importació. */
    private JPanel panelImportacio;
    /** Card del mode menú de creació: ofereix les opcions de crear des de zero o des de plantilla. */
    private JPanel panelMenuCreacio;
    /** Card del mode assignar nom: permet introduir el nom i la descripció d'una enquesta abans de crear-la. */
    private JPanel panelAssignarNom;
    /** Card del mode seleccionar plantilla: permet escollir una plantilla per crear una enquesta. */
    private JPanel panelSeleccionarPlantilla;


  //botons
    /** Botó per iniciar la creació d'una enquesta nova des de zero. */
    private final RoundJButton btnCrearNova = new RoundJButton("Crear Nova Enquesta", new Dimension(200, 45));
    /** Botó per iniciar la creació d'una enquesta a partir d'una plantilla. */
    private final RoundJButton btnCrearPlantilla = new RoundJButton("Crear des de Plantilla", new Dimension(200, 45));
    /** Botó per importar una enquesta des d'un fitxer extern. */
    private final RoundJButton btnImportar = new RoundJButton("Importar Enquesta", new Dimension(200, 45));
    /** Botó per tornar al menú principal de l'aplicació. */
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar a menú principal", new Dimension(200, 45));

    // Títol i Layout Manager
    /** Etiqueta de títol principal de la pantalla. */
    private JLabel lblTitol;
    /** Gestor alternar entre les diferents cards de la vista. */
    private CardLayout cardLayout;

    // Variables per a l'EXPORTACIÓ
    /** Etiqueta que mostra el directori seleccionat per exportar l'enquesta. */
    private JLabel lblDirectoriSeleccionat;
    /** Botó per confirmar l'exportació un cop s'ha seleccionat el directori. */
    private RoundJButton btnConfirmarExportar;
    /** Directori seleccionat on s'exportarà l'enquesta (null si encara no s'ha triat). */
    private File directoriExportacioSeleccionat = null;

    // Variables per a l'IMPORTACIÓ
    /** Etiqueta que mostra el fitxer seleccionat per importar l'enquesta. */
    private JLabel lblFitxerImportSeleccionat;
    /** Botó per confirmar la importació un cop s'ha seleccionat el fitxer. */
    private RoundJButton btnConfirmarImportar;
    /** Fitxer seleccionat des d'on s'importarà l'enquesta (null si encara no s'ha triat). */
    private File fitxerImportSeleccionat = null;

    /** Identificador de la card de llista d'enquestes. */
    private static final String CARD_LLISTA = "LLISTA";
    /** Identificador de la card de detall d'exportació. */
    private static final String CARD_DETALL_EXPORTACIO = "DETALL_EXPORTACIO";
    /** Identificador de la card d'importació. */
    private static final String CARD_IMPORTACIO = "IMPORTACIO";
    /** Identificador de la card del menú de creació. */
    private static final String CARD_MENU_CREACIO = "MENU_CREACIO";
    /** Identificador de la card d'assignació de nom i descripció. */
    private static final String CARD_ASSIGNAR_NOM = "ASSIGNAR_NOM";
    /** Identificador de la card de selecció de plantilla. */
    private static final String CARD_SELECCIONAR_PLANTILLA = "SELECT_PLANTILLA";

    /** Constructor per defecte. */
    public VistaEnquestes() {
        setTitle("Gestió d'Enquestes");
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    /** Inicialitza i configura tots els components de la interfície d'usuari. */
    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setPreferredSize(new Dimension(950, 600));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        lblTitol = new JLabel("Gestió d'Enquestes i Plantilles", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        panelCards = new JPanel(cardLayout);
        panelCards.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // 1. Panell de Llista (Mode Llista)
        panelLlistaEnquestes = new JPanel();
        panelLlistaEnquestes.setLayout(new BoxLayout(panelLlistaEnquestes, BoxLayout.Y_AXIS));
        panelLlistaEnquestes.setBackground(Color.WHITE);
        panelLlistaEnquestes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaEnquestes);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        panelCards.add(scrollPane, CARD_LLISTA);

        // 2. Panell de Detall Exportació (Mode Detall)
        panelDetallExportacio = new JPanel(new BorderLayout());
        panelDetallExportacio.setBackground(Color.WHITE);
        panelCards.add(panelDetallExportacio, CARD_DETALL_EXPORTACIO);

        // 3. Panell d'Importació (NOU MODE)
        panelImportacio = new JPanel(new BorderLayout());
        panelImportacio.setBackground(Color.WHITE);
        panelCards.add(panelImportacio, CARD_IMPORTACIO);

        // 4. Panell de Menú Creació (Mode Menú)
        panelMenuCreacio = new JPanel(new BorderLayout());
        panelMenuCreacio.setBackground(Color.WHITE);
        panelCards.add(panelMenuCreacio, CARD_MENU_CREACIO);

        // 5. Panell d'Assignació de Nom (NOU)
        panelAssignarNom = new JPanel(new BorderLayout());
        panelAssignarNom.setBackground(Color.WHITE);
        panelCards.add(panelAssignarNom, CARD_ASSIGNAR_NOM);

        // 6. Panell seleccionar plantilla
        panelSeleccionarPlantilla = new JPanel(new BorderLayout());
        panelSeleccionarPlantilla.setBackground(Color.WHITE);
        panelCards.add(panelSeleccionarPlantilla, CARD_SELECCIONAR_PLANTILLA);

        panelPrincipal.add(panelCards, BorderLayout.CENTER);


        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panelSud.setOpaque(false);

        Font fontBoto = new Font("SansSerif", Font.BOLD, 14);

        btnCrearNova.setFont(fontBoto);
        // MODIFICAT: Ara el botó "Crear Nova" va directament al panell d'Assignar Nom
        btnCrearNova.addActionListener(e -> activarModeAssignarNom());
        panelSud.add(btnCrearNova);

        btnCrearPlantilla.setFont(fontBoto);
        panelSud.add(btnCrearPlantilla);

        btnImportar.setFont(fontBoto);
        panelSud.add(btnImportar);

        btnTornarEnrere.setFont(fontBoto);
        panelSud.add(btnTornarEnrere);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);


        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /** Assigna els listeners als components globals. */
    private void asignarListeners() {
        btnTornarEnrere.addActionListener(e -> CtrlVistaEnquestes.getInstance().tornarEnrerePulsat());

        // btnCrearNova listener modificat a inicialitzarComponents

        btnCrearPlantilla.addActionListener(e -> CtrlVistaEnquestes.getInstance().crearDesDePlantillaPulsat());

        // MODIFICAT: Ara el botó importar obre el panell intern d'importació
        btnImportar.addActionListener(e -> activarModeImportacio());
    }

    /** Crida al controlador per obtenir les enquestes i crea un botó per a cadascuna. */
    private void carregarEnquestes() {
        panelLlistaEnquestes.removeAll();

        List<EnquestaDTO> enquestes = CtrlVistaEnquestes.getInstance().obtenirEnquestesPerSeleccio();

        if (enquestes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("No s'han trobat enquestes. Utilitza les opcions de Creació o Importació.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(new Color(150, 150, 150));
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblNoTrobades);
            panelLlistaEnquestes.add(wrapper);

        } else {
            for (EnquestaDTO enquesta : enquestes) {
                crearBotoEnquesta(enquesta);
            }
        }

        panelLlistaEnquestes.add(Box.createVerticalGlue());
        panelLlistaEnquestes.revalidate();
        panelLlistaEnquestes.repaint();
    }

    /**
     Crea el botó per a una enquesta.
     @param enquesta l'enquesta per la qual es fa el botó.
     */
    private void crearBotoEnquesta(EnquestaDTO enquesta) {
        JPanel panelEnquesta = new JPanel(new BorderLayout(15, 0));
        panelEnquesta.setOpaque(false);
        panelEnquesta.setMaximumSize(new Dimension(850, 80));
        panelEnquesta.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0),
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1)
        ));

        // Descripció (a l'esquerra)
        // MODIFICAT: Utilitzem un estil en línia per fer la font de la descripció "súper petita" (10px)
        JLabel lblDescripcio = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><span style='font-size: 10px;'>" + enquesta.getDesc() + "</span></html>");
        lblDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcio.setPreferredSize(new Dimension(450, 60));
        lblDescripcio.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelEnquesta.add(lblDescripcio, BorderLayout.WEST);

        // Panell de Botons (a la dreta)
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotons.setOpaque(false);

        Dimension midaBotoAccio = new Dimension(100, 35);

        // 1. Botó Exportar
        RoundJButton btnExportar = new RoundJButton("Exportar", midaBotoAccio);
        btnExportar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnExportar.addActionListener(e -> {
            activarModeDetallExportacio(enquesta.getId(), enquesta.getNom());
        });
        panelBotons.add(btnExportar);

        // 2. Botó Modificar
        RoundJButton btnModificar = new RoundJButton("Modificar", midaBotoAccio);
        btnModificar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnModificar.addActionListener(e -> {
            CtrlVistaEnquestes.getInstance().enquestaSeleccionadaPulsat(enquesta.getId(), enquesta.getNom(),enquesta.getDesc());
        });
        panelBotons.add(btnModificar);

        // 3. Botó Esborrar
        if (CtrlVistaEnquestes.getInstance().potEsborrarEnquesta(enquesta.getId())) {
            RoundJButtonRed btnEsborrar = new RoundJButtonRed("Esborrar", midaBotoAccio);
            btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 13));
            btnEsborrar.addActionListener(e -> {
                CtrlVistaEnquestes.getInstance().enquestaEsborrarPulsat(enquesta.getId(), enquesta.getNom());
            });
            panelBotons.add(btnEsborrar);
        }

        panelEnquesta.add(panelBotons, BorderLayout.EAST);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panelEnquesta);

        panelLlistaEnquestes.add(wrapper);
    }

    /** Activa el mode de Llista d'enquestes. */
    public void activarModeLlista() {
        carregarEnquestes();
        cardLayout.show(panelCards, CARD_LLISTA);

        lblTitol.setText("Gestió d'Enquestes i Plantilles");
        btnCrearNova.setVisible(true);
        btnCrearPlantilla.setVisible(true);
        btnImportar.setVisible(true);
        // Assegurar que el botó de Tornar Enrere (global) es veu en mode llista si cal
        // Tot i que normalment s'amagaria si és la vista principal, es manté visible per si l'usuari el vol.

        pack();
    }

    /**
     Métode per mostar el menú de creació
     */
    public void activarModeMenuCreacio() {
        btnCrearNova.setVisible(false);
        btnCrearPlantilla.setVisible(false);
        btnImportar.setVisible(false);

        lblTitol.setText("Crear Enquesta");

        carregarVistaMenuCreacio();
        cardLayout.show(panelCards, CARD_MENU_CREACIO);

        pack();
    }

    /** Genera la vista menú creació */
    private void carregarVistaMenuCreacio() {
        panelMenuCreacio.removeAll();
        panelMenuCreacio.setLayout(new GridBagLayout());

        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));

        Dimension buttonSize = new Dimension(350, 60);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);
        int spacing = 20;

        RoundJButton btnEnquestaNovaMenu = new RoundJButton("Crear Enquesta Nova", buttonSize);
        btnEnquestaNovaMenu.setFont(buttonFont);
        btnEnquestaNovaMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        // MODIFICAT: Ara va al nou mode d'assignació de nom
        btnEnquestaNovaMenu.addActionListener(e -> activarModeAssignarNom());

        RoundJButton btnEnquestaPlantillaMenu = new RoundJButton("Crear Enquesta amb Plantilla", buttonSize);
        btnEnquestaPlantillaMenu.setFont(buttonFont);
        btnEnquestaPlantillaMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEnquestaPlantillaMenu.addActionListener(e -> CtrlVistaEnquestes.getInstance().crearDesDePlantillaPulsat());

        // Redirigeix al mode importació intern
        RoundJButton btnImportarMenu = new RoundJButton("Importar Enquesta", buttonSize);
        btnImportarMenu.setFont(buttonFont);
        btnImportarMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnImportarMenu.addActionListener(e -> activarModeImportacio());

        RoundJButtonRed btnTornarMenu = new RoundJButtonRed("Tornar a la Llista", buttonSize);
        btnTornarMenu.setFont(buttonFont);
        btnTornarMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnTornarMenu.addActionListener(e -> activarModeLlista());

        panelMenu.add(Box.createVerticalGlue());
        panelMenu.add(btnEnquestaNovaMenu);
        panelMenu.add(Box.createRigidArea(new Dimension(0, spacing)));
        panelMenu.add(btnEnquestaPlantillaMenu);
        panelMenu.add(Box.createRigidArea(new Dimension(0, spacing)));
        panelMenu.add(btnImportarMenu);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 60)));
        panelMenu.add(btnTornarMenu);
        panelMenu.add(Box.createVerticalGlue());

        panelMenuCreacio.add(panelMenu, new GridBagConstraints());
        panelMenuCreacio.revalidate();
        panelMenuCreacio.repaint();
    }


    /**
     * Activa el mode d'Assignació de Nom i Descripció per a una nova enquesta.
     */
    public void activarModeAssignarNom() {
        // Amagar botons globals
        btnCrearNova.setVisible(false);
        btnCrearPlantilla.setVisible(false);
        btnImportar.setVisible(false);
        lblTitol.setText("Creació nova enquesta");
        carregarVistaAssignarNom();
        cardLayout.show(panelCards, CARD_ASSIGNAR_NOM);
        pack();
    }

    /** Construeix el panell d'assignació de nom i descripció. */
    /** Construeix el panell d'assignació de nom i descripció. */
    /** Construeix el panell d'assignació de nom i descripció. */
    private void carregarVistaAssignarNom() {
        panelAssignarNom.removeAll();
        panelAssignarNom.setLayout(new BorderLayout());

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(new EmptyBorder(50, 50, 50, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Títol
        JLabel lblTitolAssignar = new JLabel("Detalls de la Nova Enquesta", SwingConstants.CENTER);
        lblTitolAssignar.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitolAssignar.setForeground(new Color(52, 152, 219));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelForm.add(lblTitolAssignar, gbc);

        gbc.gridwidth = 1;

        // Camp Nom
        JLabel lblNom = new JLabel("Nom de l'Enquesta (obligatori):");
        lblNom.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(lblNom, gbc);

        //camp més ample
        JTextField txtNomEnquesta = new JTextField(40);
        txtNomEnquesta.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtNomEnquesta.setPreferredSize(new Dimension(520, 35));
        gbc.gridx = 1; gbc.gridy = 1;
        panelForm.add(txtNomEnquesta, gbc);

        // Camp Descripció
        JLabel lblDescripcio = new JLabel("Descripció:");
        lblDescripcio.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(lblDescripcio, gbc);

        //descripció en multilinea amb scroll
        JTextArea txtDescripcioEnquesta = new JTextArea(6, 40);
        txtDescripcioEnquesta.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtDescripcioEnquesta.setLineWrap(true);
        txtDescripcioEnquesta.setWrapStyleWord(true);

        JScrollPane scrollDesc = new JScrollPane(txtDescripcioEnquesta);
        scrollDesc.setPreferredSize(new Dimension(520, 260));
        scrollDesc.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);

        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        panelForm.add(scrollDesc, gbc);
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Botó Crear Enquesta
        RoundJButton btnConfirmarCreacio = new RoundJButton("Crear Enquesta", new Dimension(250, 50));
        btnConfirmarCreacio.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnConfirmarCreacio.setEnabled(true);

        btnConfirmarCreacio.addActionListener(e -> {
            String nom = txtNomEnquesta.getText().trim();
            String descripcio = txtDescripcioEnquesta.getText().trim();
            if (!nom.isEmpty()) {
                CtrlVistaEnquestes.getInstance().crearNovaEnquesta(nom, descripcio);
                activarModeLlista();
            }else{
                JOptionPane.showMessageDialog(
                        this,
                        "El nom de l'enquesta és obligatori.",
                        "Error en la creació de l'enquesta",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
        });

        // Validació
        DocumentListener docListener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { validarFormulariAssignarNom(txtNomEnquesta, btnConfirmarCreacio); }
            @Override
            public void removeUpdate(DocumentEvent e) { validarFormulariAssignarNom(txtNomEnquesta, btnConfirmarCreacio); }
            @Override
            public void changedUpdate(DocumentEvent e) { validarFormulariAssignarNom(txtNomEnquesta, btnConfirmarCreacio); }
        };
        txtNomEnquesta.getDocument().addDocumentListener(docListener);

        JPanel panelBotonsAccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 30));
        panelBotonsAccio.setOpaque(false);
        panelBotonsAccio.add(btnConfirmarCreacio);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panelForm.add(panelBotonsAccio, gbc);
        panelAssignarNom.add(panelForm, BorderLayout.CENTER);

        panelAssignarNom.revalidate();
        panelAssignarNom.repaint();
    }



    /**
     Comprova si el text és vàlid
     @param btnConfirmar botó per confirmar l'assignació del nom.
     @param txtNom el text del nom.
     */
    private void validarFormulariAssignarNom(JTextField txtNom, RoundJButton btnConfirmar) {
        boolean hiHaNom = !txtNom.getText().trim().isEmpty();
        btnConfirmar.setEnabled(hiHaNom);
    }

    /** Activa el mode d'Importació d'Enquesta. */
    private void activarModeImportacio() {
        // Amagar botons globals
        btnCrearNova.setVisible(false);
        btnCrearPlantilla.setVisible(false);
        btnImportar.setVisible(false);

        lblTitol.setText("Importar Nova Enquesta");

        // Reset
        fitxerImportSeleccionat = null;

        carregarVistaImportacio();
        cardLayout.show(panelCards, CARD_IMPORTACIO);

        pack();
    }

    /** Construeix el panell d'importació (Selector de fitxer) */
    private void carregarVistaImportacio() {
        panelImportacio.removeAll();
        panelImportacio.setLayout(new BorderLayout());

        JPanel panelContingut = new JPanel(new GridBagLayout());
        panelContingut.setBackground(Color.WHITE);
        panelContingut.setBorder(new EmptyBorder(50, 100, 50, 100));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Títol
        JLabel lblTitolDetall = new JLabel("Selecciona el fitxer d'origen", SwingConstants.CENTER);
        lblTitolDetall.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitolDetall.setForeground(new Color(46, 204, 113)); // Verd
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelContingut.add(lblTitolDetall, gbc);

        gbc.gridwidth = 1;

        // Instrucció
        JLabel lblInstruccio = new JLabel("El fitxer ha de ser un arxiu de text (.txt) vàlid.", SwingConstants.CENTER);
        lblInstruccio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblInstruccio.setForeground(Color.GRAY);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        panelContingut.add(lblInstruccio, gbc);

        gbc.gridwidth = 1;

        // Selector de Fitxer
        JLabel lblFitxer = new JLabel("Fitxer:");
        lblFitxer.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        panelContingut.add(lblFitxer, gbc);

        JPanel panelPath = new JPanel(new BorderLayout(10, 0));
        panelPath.setOpaque(false);

        lblFitxerImportSeleccionat = new JLabel("Cap fitxer seleccionat");
        lblFitxerImportSeleccionat.setFont(new Font("Monospaced", Font.PLAIN, 13));
        lblFitxerImportSeleccionat.setForeground(Color.GRAY);
        lblFitxerImportSeleccionat.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        lblFitxerImportSeleccionat.setPreferredSize(new Dimension(300, 35));

        RoundJButton btnTriarFitxer = new RoundJButton("Triar Fitxer...", new Dimension(150, 35));
        btnTriarFitxer.addActionListener(e -> obrirSelectorDeFitxerImport());

        panelPath.add(lblFitxerImportSeleccionat, BorderLayout.CENTER);
        panelPath.add(btnTriarFitxer, BorderLayout.EAST);

        gbc.gridx = 1; gbc.gridy = 2;
        panelContingut.add(panelPath, gbc);

        // Botons Acció
        btnConfirmarImportar = new RoundJButton("Importar", new Dimension(250, 50));
        btnConfirmarImportar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnConfirmarImportar.setEnabled(false);
        btnConfirmarImportar.addActionListener(e -> {
            if (fitxerImportSeleccionat != null) {
                try {
                    CtrlVistaEnquestes.getInstance().importarEnquestaPulsat(fitxerImportSeleccionat); // Mètode del controlador
                    activarModeLlista();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error en importar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        RoundJButtonRed btnTornar = new RoundJButtonRed("Cancel·lar", new Dimension(250, 50));
        btnTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnTornar.addActionListener(e -> activarModeLlista());

        JPanel panelBotonsAccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 30));
        panelBotonsAccio.setOpaque(false);
        panelBotonsAccio.add(btnTornar);
        panelBotonsAccio.add(btnConfirmarImportar);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panelContingut.add(panelBotonsAccio, gbc);

        panelImportacio.add(panelContingut, BorderLayout.CENTER);
        panelImportacio.revalidate();
        panelImportacio.repaint();
    }

    /** Obre una finestra per seleccionar el fitxer per importar */
    private void obrirSelectorDeFitxerImport() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Selecciona el fitxer d'enquesta");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fitxers de text (*.txt)", "txt"));
        fileChooser.setAcceptAllFileFilterUsed(false);

        int userSelection = fileChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            fitxerImportSeleccionat = fileChooser.getSelectedFile();
            lblFitxerImportSeleccionat.setText(" " + fitxerImportSeleccionat.getName());
            lblFitxerImportSeleccionat.setForeground(new Color(44, 62, 80));
            btnConfirmarImportar.setEnabled(true);
        }
    }

    /**
     * Activa el mode de selecció de plantilla.
     * @param plantilles totes les plantilles que es podran seleccionar.
     */
    public void activarModeSeleccionarPlantilla(List<EnquestaDTO> plantilles) {
        // Amaguem botons globals
        btnCrearNova.setVisible(false);
        btnCrearPlantilla.setVisible(false);
        btnImportar.setVisible(false);

        lblTitol.setText("Seleccionar Plantilla");

        carregarVistaSeleccionarPlantilla(plantilles);
        cardLayout.show(panelCards, CARD_SELECCIONAR_PLANTILLA);

        pack();
    }

    /**
     * Genera la vista de selecció de plantilla
     * @param plantilles totes les plantilles que es podran seleccionar.
     */
    private void carregarVistaSeleccionarPlantilla(List<EnquestaDTO> plantilles) {
        panelSeleccionarPlantilla.removeAll();

        JPanel llista = new JPanel();
        llista.setLayout(new BoxLayout(llista, BoxLayout.Y_AXIS));
        llista.setBackground(Color.WHITE);
        llista.setBorder(new EmptyBorder(15, 15, 15, 15));

        if (plantilles.isEmpty()) {
            JLabel lbl = new JLabel("No hi ha plantilles disponibles.", SwingConstants.CENTER);
            lbl.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lbl.setForeground(new Color(150, 150, 150));
            JPanel wrap = new JPanel(new GridBagLayout());
            wrap.setBackground(Color.WHITE);
            wrap.add(lbl);
            llista.add(wrap);
        } else {
            for (EnquestaDTO plantilla : plantilles) {
                llista.add(crearPanelPlantilla(plantilla));
            }
        }

        llista.add(Box.createVerticalGlue());

        JScrollPane scroll = new JScrollPane(llista);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        panelSeleccionarPlantilla.setLayout(new BorderLayout());
        panelSeleccionarPlantilla.add(scroll, BorderLayout.CENTER);

        // Botó tornar a la llista
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        panelSud.setOpaque(false);
        RoundJButtonRed btnTornar = new RoundJButtonRed("Tornar enrere", new Dimension(200, 45));
        btnTornar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnTornar.addActionListener(e -> activarModeLlista());
        panelSud.add(btnTornar);

        panelSeleccionarPlantilla.add(panelSud, BorderLayout.SOUTH);

        panelSeleccionarPlantilla.revalidate();
        panelSeleccionarPlantilla.repaint();
    }

    /**
     * Crea el panel per cada plantilla
     * @param plantilla l'enquestaDTO que forma la plantilla seleccionada
     * @return Panel generat
     */
    private JPanel crearPanelPlantilla(EnquestaDTO plantilla) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0),
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1)
        ));
        panel.setMaximumSize(new Dimension(850, 140));

        // Esquerra: títol i preguntes
        JPanel panelText = new JPanel();
        panelText.setLayout(new BoxLayout(panelText, BoxLayout.Y_AXIS));
        panelText.setOpaque(false);
        panelText.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel lblNom = new JLabel(plantilla.getNom());
        lblNom.setFont(new Font("SansSerif", Font.BOLD, 16));

        // Recuperem les preguntes de la plantilla
        List<dto.PreguntaDTO> preguntes = plantilla.getPreguntes();
        StringBuilder sb = new StringBuilder("<html>");
        int idx = 1;
        for (dto.PreguntaDTO p : preguntes) {
            sb.append(idx++).append(". ").append(p.toString()).append("<br>");
        }
        if (preguntes.isEmpty()) {
            sb.append("<i>(Aquesta plantilla no té preguntes)</i>");
        }
        sb.append("</html>");

        JLabel lblPreguntes = new JLabel(sb.toString());
        lblPreguntes.setFont(new Font("SansSerif", Font.PLAIN, 12));

        panelText.add(lblNom);
        panelText.add(Box.createRigidArea(new Dimension(0, 5)));
        panelText.add(lblPreguntes);

        panel.add(panelText, BorderLayout.CENTER);

        // Dreta: botó Utilitzar
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotons.setOpaque(false);

        RoundJButton btnUsar = new RoundJButton("Utilitzar Plantilla", new Dimension(170, 40));
        btnUsar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnUsar.addActionListener(e -> CtrlVistaEnquestes.getInstance().plantillaSeleccionadaPulsat(plantilla.getId()));

        panelBotons.add(btnUsar);
        panel.add(panelBotons, BorderLayout.EAST);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panel);

        return wrapper;
    }

    /**
     * Activa el mode dels detalls d'exportació d'Enquesta.
     * @param enquestaid l'id de l'enquesta
     * @param nom el nom de l'enquesta
     */
    private void activarModeDetallExportacio(int enquestaid, String nom) {
        btnCrearNova.setVisible(false);
        btnCrearPlantilla.setVisible(false);
        btnImportar.setVisible(false);

        lblTitol.setText("Exportar Enquesta: " + nom);
        directoriExportacioSeleccionat = null;

        carregarVistaDetallExportacio(enquestaid, nom);
        cardLayout.show(panelCards, CARD_DETALL_EXPORTACIO);
        pack();
    }

    /**
     * Genera la vista de detall d'exportació
     * @param enquestaid l'id de l'enquesta
     * @param nom el nom de l'enquesta
     */
    private void carregarVistaDetallExportacio(int enquestaid, String nom) {
        panelDetallExportacio.removeAll();
        panelDetallExportacio.setLayout(new BorderLayout());

        JPanel panelContingut = new JPanel(new GridBagLayout());
        panelContingut.setBackground(Color.WHITE);
        panelContingut.setBorder(new EmptyBorder(50, 100, 50, 100));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblTitolDetall = new JLabel("Configuració d'Exportació", SwingConstants.CENTER);
        lblTitolDetall.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitolDetall.setForeground(new Color(52, 152, 219));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelContingut.add(lblTitolDetall, gbc);

        JLabel lblInfo = new JLabel("<html><b>Enquesta Seleccionada:</b> " + nom + "</html>", SwingConstants.CENTER);
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblInfo.setForeground(new Color(44, 62, 80));
        gbc.gridy = 1;
        panelContingut.add(lblInfo, gbc);

        gbc.gridwidth = 1;

        JLabel lblPath = new JLabel("Carpeta de destí:");
        lblPath.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        panelContingut.add(lblPath, gbc);

        JPanel panelPath = new JPanel(new BorderLayout(10, 0));
        panelPath.setOpaque(false);

        lblDirectoriSeleccionat = new JLabel("Cap carpeta seleccionada");
        lblDirectoriSeleccionat.setFont(new Font("Monospaced", Font.PLAIN, 13));
        lblDirectoriSeleccionat.setForeground(Color.GRAY);
        lblDirectoriSeleccionat.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        lblDirectoriSeleccionat.setPreferredSize(new Dimension(300, 35));

        RoundJButton btnTriarCarpeta = new RoundJButton("Triar Carpeta...", new Dimension(150, 35));
        btnTriarCarpeta.addActionListener(e -> obrirSelectorDeDirectoris());

        panelPath.add(lblDirectoriSeleccionat, BorderLayout.CENTER);
        panelPath.add(btnTriarCarpeta, BorderLayout.EAST);

        gbc.gridx = 1; gbc.gridy = 2;
        panelContingut.add(panelPath, gbc);

        String suggestedFileName = nom.replaceAll("[^a-zA-Z0-9_\\s-]", "").replaceAll("\\s+", "_");
        JTextField txtFileName = new JTextField(suggestedFileName);
        txtFileName.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtFileName.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        txtFileName.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { validarFormulariExportacio(txtFileName); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { validarFormulariExportacio(txtFileName); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { validarFormulariExportacio(txtFileName); }
        });

        JLabel lblFileName = new JLabel("Nom del Fitxer (sense extensió):");
        lblFileName.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 3;
        panelContingut.add(lblFileName, gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        panelContingut.add(txtFileName, gbc);

        btnConfirmarExportar = new RoundJButton("Confirmar Exportació", new Dimension(250, 50));
        btnConfirmarExportar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnConfirmarExportar.setEnabled(false);
        btnConfirmarExportar.addActionListener(e -> {
            if (directoriExportacioSeleccionat != null) {
                String directori = directoriExportacioSeleccionat.getAbsolutePath();
                String fitxer = txtFileName.getText();
                CtrlVistaEnquestes.getInstance().exportarEnquestaPulsat(enquestaid, nom, directori, fitxer);
                activarModeLlista();
            }
        });

        RoundJButtonRed btnTornar = new RoundJButtonRed("Tornar a la Llista", new Dimension(250, 50));
        btnTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnTornar.addActionListener(e -> activarModeLlista());

        JPanel panelBotonsAccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 30));
        panelBotonsAccio.setOpaque(false);
        panelBotonsAccio.add(btnTornar);
        panelBotonsAccio.add(btnConfirmarExportar);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panelContingut.add(panelBotonsAccio, gbc);

        panelDetallExportacio.add(panelContingut, BorderLayout.CENTER);
        panelDetallExportacio.revalidate();
        panelDetallExportacio.repaint();
    }

    /** Obre el selector de directoris*/
    private void obrirSelectorDeDirectoris() {
        JFileChooser dirChooser = new JFileChooser();
        dirChooser.setDialogTitle("Selecciona la carpeta de destí");
        dirChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        dirChooser.setAcceptAllFileFilterUsed(false);

        int userSelection = dirChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            directoriExportacioSeleccionat = dirChooser.getSelectedFile();
            lblDirectoriSeleccionat.setText(" " + directoriExportacioSeleccionat.getAbsolutePath());
            lblDirectoriSeleccionat.setForeground(new Color(44, 62, 80));

            // Per revalidar el botó d'exportar si s'està en el mode de detall
            Component[] components = panelDetallExportacio.getComponents();
            if (components.length > 0 && components[0] instanceof JPanel) {
                // Buscar el camp de text per revalidar
                for (Component comp : ((JPanel) components[0]).getComponents()) {
                    if (comp instanceof JTextField) {
                        validarFormulariExportacio((JTextField) comp);
                        break;
                    }
                }
            } else {
                btnConfirmarExportar.setEnabled(true);
            }
        }
    }

    /**
     * Comprova si un formulari d'exportació és vàliid
     * @param txtNom nom formulari exportació
     */
    private void validarFormulariExportacio(JTextField txtNom) {
        boolean hiHaDirectori = (directoriExportacioSeleccionat != null);
        boolean hiHaNom = !txtNom.getText().trim().isEmpty();
        btnConfirmarExportar.setEnabled(hiHaDirectori && hiHaNom);
    }

    /**Fa visible la vista*/
    public void ferVisible() {
        activarModeLlista();
        setVisible(true);
    }

    /**Fa invisible la vista*/
    public void ferInvisible() {
        setVisible(false);
    }
}