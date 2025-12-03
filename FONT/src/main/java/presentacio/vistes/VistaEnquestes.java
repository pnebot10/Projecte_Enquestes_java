package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

import dto.EnquestaDTO;
import presentacio.Controladors.CtrlVistaEnquestes;

// NOTA: S'assumeix que RoundJButton i RoundJButtonRed estan definits i són accessibles.

public class VistaEnquestes extends JFrame {

    private final CtrlVistaEnquestes ctrlVista;

    // Panells per alternar entre modes (Gestió amb CardLayout)
    private JPanel panelCards;
    private JPanel panelLlistaEnquestes;      // El panell on es crea la llista (Mode Llista)
    private JPanel panelDetallExportacio;    // El panell que contindrà la info d'exportació (Mode Detall Exportació)
    private JPanel panelMenuCreacio;         // NOSTRE NOU PANELL: Menú de creació integrada

    // Components de control global (SUD)
    private final RoundJButton btnCrearNova = new RoundJButton("Crear Nova Enquesta", new Dimension(200, 45));
    private final RoundJButton btnCrearPlantilla = new RoundJButton("Crear des de Plantilla", new Dimension(200, 45));
    private final RoundJButton btnImportar = new RoundJButton("Importar Enquesta", new Dimension(200, 45));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45)); // Aquest sempre torna a la vista anterior (Menú Principal)

    // Títol i Layout Manager
    private JLabel lblTitol;
    private CardLayout cardLayout;

    private static final String CARD_LLISTA = "LLISTA";
    private static final String CARD_DETALL_EXPORTACIO = "DETALL_EXPORTACIO";
    private static final String CARD_MENU_CREACIO = "MENU_CREACIO"; // NOVA TARGETA

    /**
     * Constructor.
     * @param ctrl El controlador de presentació.
     */
    public VistaEnquestes(CtrlVistaEnquestes ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Gestió d'Enquestes");
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setPreferredSize(new Dimension(950, 600));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // ---------------------------------------------
        // NORD: Títol
        // ---------------------------------------------
        lblTitol = new JLabel("Gestió d'Enquestes i Plantilles", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: CardLayout per alternar vistes
        // ---------------------------------------------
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

        // 3. Panell de Menú Creació (Nou Mode)
        panelMenuCreacio = new JPanel(new BorderLayout());
        panelMenuCreacio.setBackground(Color.WHITE);
        panelCards.add(panelMenuCreacio, CARD_MENU_CREACIO);

        panelPrincipal.add(panelCards, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botons d'Accions Globals (S'amaguen/es mostren segons el mode)
        // ---------------------------------------------
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panelSud.setOpaque(false);

        Font fontBoto = new Font("SansSerif", Font.BOLD, 14);

        btnCrearNova.setFont(fontBoto);
        panelSud.add(btnCrearNova);

        btnCrearPlantilla.setFont(fontBoto);
        panelSud.add(btnCrearPlantilla);

        btnImportar.setFont(fontBoto);
        panelSud.add(btnImportar);

        btnTornarEnrere.setFont(fontBoto);
        panelSud.add(btnTornarEnrere);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // ---------------------------------------------
        // Assignar Listeners Globals
        // ---------------------------------------------
        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /**
     * Assigna els listeners als components globals.
     */
    private void asignarListeners() {
        // Aquest botó sempre torna a la vista anterior (Menú Principal)
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());

        // El botó "Crear Nova Enquesta" ara activa el menú intern de creació
        btnCrearNova.addActionListener(e -> activarModeMenuCreacio());

        // Els altres botons globals mantenen l'acció de saltar a la vista externa (si la tenen)
        btnCrearPlantilla.addActionListener(e -> ctrlVista.crearDesDePlantillaPulsat());
        btnImportar.addActionListener(e -> ctrlVista.importarEnquestaPulsat());
    }

    /**
     * Crida al controlador per obtenir les enquestes i crea un botó per a cadascuna.
     */
    private void carregarEnquestes() {
        panelLlistaEnquestes.removeAll();

        List<EnquestaDTO> enquestes = ctrlVista.obtenirEnquestesPerSeleccio();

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
     * Crea un component visual per a una enquesta seleccionable, amb botons d'acció.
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
        JLabel lblDescripcio = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcio.setPreferredSize(new Dimension(450, 60));
        lblDescripcio.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelEnquesta.add(lblDescripcio, BorderLayout.WEST);

        // Panell de Botons (a la dreta)
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotons.setOpaque(false);

        Dimension midaBotoAccio = new Dimension(100, 35);

        // 1. Botó Exportar (Activa el mode de detall d'exportació)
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
            ctrlVista.enquestaSeleccionadaPulsat(enquesta.getId(), enquesta.getNom());
        });
        panelBotons.add(btnModificar);

        // 3. Botó Esborrar
        RoundJButtonRed btnEsborrar = new RoundJButtonRed("Esborrar", midaBotoAccio);
        btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnEsborrar.addActionListener(e -> {
            ctrlVista.enquestaEsborrarPulsat(enquesta.getId(), enquesta.getNom());
        });
        panelBotons.add(btnEsborrar);


        panelEnquesta.add(panelBotons, BorderLayout.EAST);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panelEnquesta);

        panelLlistaEnquestes.add(wrapper);
    }

    /**
     * Activa el mode de Llista d'enquestes (per defecte), fent visibles els botons globals.
     */
    public void activarModeLlista() {
        // 1. Canviar el contingut central
        carregarEnquestes(); // Recarregar la llista de botons
        cardLayout.show(panelCards, CARD_LLISTA); // Mostrar el panell de llista

        // 2. FER VISIBLES els botons globals de Creació/Importació
        lblTitol.setText("Gestió d'Enquestes i Plantilles");
        btnCrearNova.setVisible(true);
        btnCrearPlantilla.setVisible(true);
        btnImportar.setVisible(true);

        pack();
    }

    // =========================================================
    // NOU MODE: MENÚ DE CREACIÓ
    // =========================================================

    /**
     * Activa el mode Menú Creació, amagant els botons globals de creació/importació.
     */
    public void activarModeMenuCreacio() {
        // 1. AMAGAR els botons globals de Creació/Importació
        btnCrearNova.setVisible(false);
        btnCrearPlantilla.setVisible(false);
        btnImportar.setVisible(false);

        // 2. Actualitzar el títol
        lblTitol.setText("Crear Enquesta");

        // 3. Carregar i mostrar el panell del menú
        carregarVistaMenuCreacio();
        cardLayout.show(panelCards, CARD_MENU_CREACIO);

        pack();
    }

    /**
     * Carrega el panell amb els botons de Creació Nova i Plantilla (basat en l'antiga VistaCrearEnquesta).
     */
    private void carregarVistaMenuCreacio() {
        panelMenuCreacio.removeAll();
        // Utilitzem GridBagLayout per centrar el BoxLayout que conté els botons verticalment
        panelMenuCreacio.setLayout(new GridBagLayout());

        // Panell intern que conté els botons (simulant la VistaCrearEnquesta)
        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));

        // Estil i mida per als botons
        Dimension buttonSize = new Dimension(350, 60);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);
        int spacing = 30;

        // 1. Botó Crear Enquesta Nova (Acció final)
        RoundJButton btnEnquestaNovaMenu = new RoundJButton("Crear Enquesta Nova", buttonSize);
        btnEnquestaNovaMenu.setFont(buttonFont);
        btnEnquestaNovaMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEnquestaNovaMenu.addActionListener(e -> {
            // Crida al controlador per iniciar la creació de la nova enquesta
            ctrlVista.crearNovaEnquestaPulsat();
        });

        // 2. Botó Crear Enquesta amb Plantilla (Acció final)
        RoundJButton btnEnquestaPlantillaMenu = new RoundJButton("Crear Enquesta amb Plantilla", buttonSize);
        btnEnquestaPlantillaMenu.setFont(buttonFont);
        btnEnquestaPlantillaMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEnquestaPlantillaMenu.addActionListener(e -> {
            // Crida al controlador per iniciar la creació des de plantilla
            ctrlVista.crearDesDePlantillaPulsat();
        });

        // 3. Botó Tornar Enrere (Torna a la llista de gestió)
        RoundJButtonRed btnTornarMenu = new RoundJButtonRed("Tornar a la Llista", buttonSize);
        btnTornarMenu.setFont(buttonFont);
        btnTornarMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnTornarMenu.addActionListener(e -> activarModeLlista());

        panelMenu.add(Box.createVerticalGlue());
        panelMenu.add(btnEnquestaNovaMenu);
        panelMenu.add(Box.createRigidArea(new Dimension(0, spacing)));
        panelMenu.add(btnEnquestaPlantillaMenu);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 60))); // Separació
        panelMenu.add(btnTornarMenu);
        panelMenu.add(Box.createVerticalGlue());

        // Afegir el panell de menú centrat al panell de la targeta
        panelMenuCreacio.add(panelMenu, new GridBagConstraints());

        panelMenuCreacio.revalidate();
        panelMenuCreacio.repaint();
    }

    // =========================================================
    // MODE: DETALL EXPORTACIÓ (LÒGICA ANTERIOR)
    // =========================================================

    /**
     * Activa el mode de Detall d'Exportació, amagant els botons de Creació/Importació.
     */
    private void activarModeDetallExportacio(int enquestaid, String nom) {
        // 1. AMAGAR els botons globals de Creació/Importació (SOL·LICITAT PER L'USUARI)
        btnCrearNova.setVisible(false);
        btnCrearPlantilla.setVisible(false);
        btnImportar.setVisible(false);

        // 2. Actualitzar el títol
        lblTitol.setText("Exportar Enquesta: " + nom);

        // 3. Carregar i mostrar el panell de detall
        carregarVistaDetallExportacio(enquestaid, nom);
        cardLayout.show(panelCards, CARD_DETALL_EXPORTACIO);

        pack(); // Reajustar la mida
    }

    /**
     * Carrega la vista de detall d'exportació (inputs de path/nom) DINS del panell
     * panelDetallExportacio.
     */
    private void carregarVistaDetallExportacio(int enquestaid, String nom) {
        panelDetallExportacio.removeAll();
        panelDetallExportacio.setLayout(new BorderLayout());

        // Panell Central per als Inputs
        JPanel panelContingut = new JPanel(new GridBagLayout());
        panelContingut.setBackground(Color.WHITE);
        panelContingut.setBorder(new EmptyBorder(50, 100, 50, 100));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Títol del Detall
        JLabel lblTitolDetall = new JLabel("Configuració d'Exportació", SwingConstants.CENTER);
        lblTitolDetall.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitolDetall.setForeground(new Color(52, 152, 219));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelContingut.add(lblTitolDetall, gbc);

        // Informació de l'enquesta
        JLabel lblInfo = new JLabel("<html><b>Enquesta Seleccionada:</b> " + nom + "</html>", SwingConstants.CENTER);
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblInfo.setForeground(new Color(44, 62, 80));
        gbc.gridy = 1;
        panelContingut.add(lblInfo, gbc);

        gbc.gridwidth = 1;

        // ------------------------------------
        // Path (Directori)
        // ------------------------------------
        JTextField txtPath = new JTextField(System.getProperty("user.home") + "/Desktop");
        txtPath.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtPath.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));

        JLabel lblPath = new JLabel("Ruta del Directori (Path):");
        lblPath.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        panelContingut.add(lblPath, gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        panelContingut.add(txtPath, gbc);

        // ------------------------------------
        // Nom del Fitxer
        // ------------------------------------
        String suggestedFileName = nom.replaceAll("[^a-zA-Z0-9_\\s-]", "").replaceAll("\\s+", "_");
        JTextField txtFileName = new JTextField(suggestedFileName);
        txtFileName.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtFileName.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));

        JLabel lblFileName = new JLabel("Nom del Fitxer (sense extensió):");
        lblFileName.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 3;
        panelContingut.add(lblFileName, gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        panelContingut.add(txtFileName, gbc);

        // ------------------------------------
        // Botons d'Acció Específics
        // ------------------------------------
        RoundJButton btnConfirmarExportar = new RoundJButton("Confirmar Exportació", new Dimension(250, 50));
        btnConfirmarExportar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnConfirmarExportar.addActionListener(e -> {
            String directori = txtPath.getText();
            String fitxer = txtFileName.getText();
            ctrlVista.exportarEnquestaPulsat(enquestaid, nom, directori, fitxer);
            activarModeLlista(); // Tornar a la llista després de l'acció
        });

        RoundJButtonRed btnTornar = new RoundJButtonRed("Tornar a la Llista", new Dimension(250, 50));
        btnTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnTornar.addActionListener(e -> activarModeLlista()); // Tornar a la llista sense fer res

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

    // =========================================================
    // MÈTODES DE VISIBILITAT
    // =========================================================


    /**
     * Fa visible la vista i assegura que es mostra el mode llista.
     */
    public void ferVisible() {
        activarModeLlista();
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}