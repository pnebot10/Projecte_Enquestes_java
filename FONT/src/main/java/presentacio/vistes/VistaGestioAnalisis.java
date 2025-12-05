package presentacio.vistes;

import dto.EnquestaDTO;
import presentacio.Controladors.CtrlVistaGestioAnalisis;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.util.List;

/**
 * Vista unificada per a la gestió d'anàlisis:
 * - Menú d'anàlisi
 * - Seleccionar enquesta
 * - Configurar anàlisi
 * - Mostrar resultats
 */
public class VistaGestioAnalisis extends JFrame {

    private final CtrlVistaGestioAnalisis ctrlVista;

    // Cards
    private static final String CARD_MENU = "MENU";
    private static final String CARD_SELECCIO = "SELECCIO";
    private static final String CARD_CONFIG = "CONFIG";
    private static final String CARD_RESULTATS = "RESULTATS";

    private CardLayout cardLayout;
    private JPanel panelCards;

    // --- Components del MENÚ ---
    private RoundJButton btnMenuMostrarAnalisis;
    private RoundJButton btnMenuCrearAnalisis;
    private RoundJButtonRed btnMenuTornar;

    // --- Components de SELECCIÓ D'ENQUESTA ---
    private JPanel panelLlistaEnquestes;
    private RoundJButtonRed btnSeleccioTornar;

    // --- Components de CONFIGURACIÓ D'ANÀLISI ---
    private JLabel lblConfigTitolEnquesta;
    private JComboBox<String> cmbMetrica;
    private JComboBox<String> cmbCriteriClusters;
    private JSpinner spNumClusters;
    private JPanel panelSpinnerWrapper;
    private RoundJButtonRed btnConfigTornar;
    private RoundJButton btnConfigCrearAnalisi;

    // --- Components de RESULTATS ---
    private JLabel lblResultatsTitol;
    private JComboBox<String> cmbVisualitzacio;
    private JTextArea txtResultat;
    private RoundJButton btnResultatsTornar;

    // Opcions de visualització (mateixes que a VistaMostrarAnalisi antiga)
    public static final String OPCIO_ANALISI_COMPLET = "Anàlisi Complet (Membres, Perfils, Representant, Qualitat)";
    public static final String OPCIO_MEMBRES = "Membres dels Clusters";
    public static final String OPCIO_REPRESENTANTS = "Usuaris Representatius de cada Cluster";
    public static final String OPCIO_PERFILS = "Perfils dels Clusters";
    public static final String OPCIO_QUALITAT = "Qualitat del Clustering";

    private final String[] OPCIONS_VISUALITZACIO = {
            OPCIO_ANALISI_COMPLET,
            OPCIO_MEMBRES,
            OPCIO_REPRESENTANTS,
            OPCIO_PERFILS,
            OPCIO_QUALITAT
    };

    public VistaGestioAnalisis(CtrlVistaGestioAnalisis ctrlVista) {
        this.ctrlVista = ctrlVista;

        setTitle("Gestió d'Anàlisis d'Enquestes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        cardLayout = new CardLayout();
        panelCards = new JPanel(cardLayout);

        panelCards.add(crearPanellMenu(), CARD_MENU);
        panelCards.add(crearPanellSeleccioEnquesta(), CARD_SELECCIO);
        panelCards.add(crearPanellConfigAnalisi(), CARD_CONFIG);
        panelCards.add(crearPanellResultats(), CARD_RESULTATS);

        setContentPane(panelCards);
    }

    // =========================================================
    // PANELL MENÚ
    // =========================================================
    private JPanel crearPanellMenu() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Nord
        JPanel panelNorte = new JPanel(new GridBagLayout());
        panelNorte.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();

        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        spacer.setPreferredSize(new Dimension(120, 30));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.WEST;
        panelNorte.add(spacer, gbc);

        JLabel lblTitol = new JLabel("ANÀLISI D'ENQUESTES", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        panelNorte.add(lblTitol, gbc);

        btnMenuTornar = new RoundJButtonRed("Tornar", new Dimension(120, 30));
        btnMenuTornar.setFont(new Font("SansSerif", Font.PLAIN, 12));

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.EAST;
        panelNorte.add(btnMenuTornar, gbc);

        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // Centre
        JPanel panelCentre = new JPanel();
        panelCentre.setOpaque(false);
        panelCentre.setLayout(new GridBagLayout());

        GridBagConstraints gbcCentre = new GridBagConstraints();
        gbcCentre.gridx = 0;
        gbcCentre.gridy = 0;
        gbcCentre.insets = new Insets(15, 0, 15, 0);
        gbcCentre.fill = GridBagConstraints.NONE;
        gbcCentre.anchor = GridBagConstraints.CENTER;

        btnMenuCrearAnalisis = new RoundJButton("Crear Anàlisi", new Dimension(250, 60));
        btnMenuCrearAnalisis.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelCentre.add(btnMenuCrearAnalisis, gbcCentre);

        gbcCentre.gridy = 1;
        btnMenuMostrarAnalisis = new RoundJButton("Veure Anàlisis", new Dimension(250, 60));
        btnMenuMostrarAnalisis.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelCentre.add(btnMenuMostrarAnalisis, gbcCentre);

        panelPrincipal.add(panelCentre, BorderLayout.CENTER);

        // Listener botons
        btnMenuTornar.addActionListener(e -> ctrlVista.menuTornarPremut());
        btnMenuCrearAnalisis.addActionListener(e -> ctrlVista.menuCrearAnalisiPremut());
        btnMenuMostrarAnalisis.addActionListener(e -> ctrlVista.menuVeureAnalisisPremut());

        return panelPrincipal;
    }

    // =========================================================
    // PANELL SELECCIÓ ENQUESTA
    // =========================================================
    private JPanel crearPanellSeleccioEnquesta() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Nord: títol
        JLabel lblTitol = new JLabel("Selecció d'Enquesta per Analitzar", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // Centre: llista d'enquestes
        panelLlistaEnquestes = new JPanel();
        // Utilitzem BoxLayout per apilar verticalment els botons
        panelLlistaEnquestes.setLayout(new BoxLayout(panelLlistaEnquestes, BoxLayout.Y_AXIS));
        panelLlistaEnquestes.setBackground(Color.WHITE);
        panelLlistaEnquestes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaEnquestes);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Scroll més suau

        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        // Sud: tornar enrere
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);

        btnSeleccioTornar = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));
        btnSeleccioTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelSud.add(btnSeleccioTornar);
        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        btnSeleccioTornar.addActionListener(e -> ctrlVista.seleccioTornarEnrerePremut());

        return panelPrincipal;
    }

    /**
     * Actualitza la llista de botons d'enquestes.
     */
    public void mostrarEnquestes(List<EnquestaDTO> enquestes) {
        // Neteja l'antic contingut
        panelLlistaEnquestes.removeAll();

        if (enquestes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("No s'han trobat enquestes per analitzar. Assegureu-vos que tenen respostes.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(new Color(150, 150, 150));

            // Centrar el missatge al panell de la llista
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblNoTrobades);

            // Per utilitzar BoxLayout, afegim un wrapper amb GridBagLayout per centrar
            panelLlistaEnquestes.add(Box.createVerticalGlue());
            panelLlistaEnquestes.add(wrapper);
            panelLlistaEnquestes.add(Box.createVerticalGlue());


        } else {
            // 2. Crea un botó per a cada enquesta
            for (EnquestaDTO enquesta : enquestes) {
                crearBotoEnquesta(enquesta);
            }
            // 3. Afegir un 'glue' al final per empènyer els botons cap a dalt
            panelLlistaEnquestes.add(Box.createVerticalGlue());
        }


        // Actualitzar la UI
        panelLlistaEnquestes.revalidate();
        panelLlistaEnquestes.repaint();
    }

    /**
     * Crea un component visual per a una enquesta seleccionable.
     * @param enquesta L'EnquestaDTO a representar.
     */
    private void crearBotoEnquesta(EnquestaDTO enquesta) {
        JPanel panelEnquesta = new JPanel(new BorderLayout(15, 0));
        panelEnquesta.setOpaque(false);
        panelEnquesta.setMaximumSize(new Dimension(700, 80));
        panelEnquesta.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0), // Margen superior/inferior
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1) // Separador visual
        ));

        // Descripció (a l'esquerra)
        JLabel lblDescripcio = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcio.setPreferredSize(new Dimension(500, 60));
        lblDescripcio.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelEnquesta.add(lblDescripcio, BorderLayout.WEST);

        // Botó de Selecció (a la dreta)
        String botoText = "Analitzar"; // El text de l'acció

        RoundJButton btnSeleccionar = new RoundJButton(botoText, new Dimension(120,35));
        btnSeleccionar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSeleccionar.setPreferredSize(new Dimension(90, 20));

        // Listener per a la selecció
        btnSeleccionar.addActionListener(e -> {
            // Crida al controlador amb l'ID de l'enquesta
            ctrlVista.enquestaSeleccionadaPremut(enquesta.getId(), enquesta.getNom());
        });

        JPanel panelBotoWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotoWrapper.setOpaque(false);
        panelBotoWrapper.add(btnSeleccionar);

        panelEnquesta.add(panelBotoWrapper, BorderLayout.EAST);

        // Assegurar-se que el panell de l'enquesta s'alinea a l'esquerra i s'expandeix
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panelEnquesta);

        panelLlistaEnquestes.add(wrapper);
    }

    // =========================================================
    // PANELL CONFIGURACIÓ ANÀLISI
    // =========================================================
    private JPanel crearPanellConfigAnalisi() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(10, 30, 10, 30)); // menys marge vertical

        // Nord
        lblConfigTitolEnquesta = new JLabel("Configurar Paràmetres d'Anàlisi - TOT noOBLIGATORI", SwingConstants.CENTER);
        lblConfigTitolEnquesta.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblConfigTitolEnquesta.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblConfigTitolEnquesta, BorderLayout.NORTH);

        // Centre: opcions
        JPanel panelConfig = new JPanel();
        panelConfig.setLayout(new BoxLayout(panelConfig, BoxLayout.Y_AXIS));
        panelConfig.setOpaque(false);
        panelConfig.setBorder(new EmptyBorder(20, 0, 20, 0));

        // ----- Mètrica -----
        JPanel panelMetrica = crearPanelOpcio("Mètrica de Distància:");
        cmbMetrica = new JComboBox<>(new String[]{
                "distancia euclediana",
                "distancia manhattan"
        });
        cmbMetrica.setSelectedItem("distancia euclediana");
        panelMetrica.add(cmbMetrica);

        // ----- Criteri -----
        JPanel panelCriteri = crearPanelOpcio("Criteri de Selecció de Clústers:");
        cmbCriteriClusters = new JComboBox<>(new String[]{
                "nombre optim de clusters",
                "nombre de clusters específic",
                "nombre de clusters amb millor qualitat"
        });
        panelCriteri.add(cmbCriteriClusters);

        // Spinner
        panelSpinnerWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelSpinnerWrapper.setOpaque(false);
        JLabel lblNumClusters = new JLabel("Nombre de clústers:");
        spNumClusters = new JSpinner(new SpinnerNumberModel(2, 2, 50, 1));
        spNumClusters.setPreferredSize(new Dimension(60, 25));
        panelSpinnerWrapper.add(lblNumClusters);
        panelSpinnerWrapper.add(spNumClusters);
        panelSpinnerWrapper.setVisible(false);
        panelCriteri.add(panelSpinnerWrapper);

        // IMPORTANT: afegim NOMÉS una vegada
        panelMetrica.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelCriteri.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelConfig.add(panelMetrica);
        panelConfig.add(Box.createVerticalStrut(5)); // separació petita
        panelConfig.add(panelCriteri);

        panelPrincipal.add(panelConfig, BorderLayout.CENTER);

        // Sud: botons
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);

        btnConfigTornar = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));
        btnConfigCrearAnalisi = new RoundJButton("Crear Anàlisi", new Dimension(200, 45));
        btnConfigTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnConfigCrearAnalisi.setFont(new Font("SansSerif", Font.BOLD, 16));

        panelSud.add(btnConfigTornar);
        panelSud.add(btnConfigCrearAnalisi);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // Listeners
        cmbCriteriClusters.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String seleccionat = (String) cmbCriteriClusters.getSelectedItem();
                panelSpinnerWrapper.setVisible("nombre de clusters específic".equals(seleccionat));
                panelSpinnerWrapper.revalidate();
                panelSpinnerWrapper.repaint();
            }
        });

        btnConfigTornar.addActionListener(e -> ctrlVista.configTornarEnrerePremut());
        btnConfigCrearAnalisi.addActionListener(e -> {
            String metrica = (String) cmbMetrica.getSelectedItem();
            String criteri = (String) cmbCriteriClusters.getSelectedItem();
            Integer numClusters = null;
            if ("nombre de clusters específic".equals(criteri)) {
                numClusters = (Integer) spNumClusters.getValue();
            }
            ctrlVista.crearAnalisiPremut(metrica, criteri, numClusters);
        });

        return panelPrincipal;
    }

    private JPanel crearPanelOpcio(String etiqueta) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        panel.setOpaque(false);

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));

        panel.add(lbl);
        return panel;
    }

    public void actualitzarTitolConfig(String nomEnquesta) {
        lblConfigTitolEnquesta.setText("Configurar Paràmetres d'Anàlisi - " + nomEnquesta);
    }

    // =========================================================
    // PANELL RESULTATS
    // =========================================================
    private JPanel crearPanellResultats() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Nord
        JPanel panelNord = new JPanel(new BorderLayout(15, 10));
        panelNord.setOpaque(false);

        lblResultatsTitol = new JLabel("Resultats del Clustering", SwingConstants.CENTER);
        lblResultatsTitol.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblResultatsTitol.setForeground(new Color(52, 152, 219));
        panelNord.add(lblResultatsTitol, BorderLayout.NORTH);

        JPanel panelSeleccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelSeleccio.setOpaque(false);

        panelSeleccio.add(new JLabel("Selecciona Què Mostrar:"));
        cmbVisualitzacio = new JComboBox<>(OPCIONS_VISUALITZACIO);
        cmbVisualitzacio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panelSeleccio.add(cmbVisualitzacio);

        panelNord.add(panelSeleccio, BorderLayout.CENTER);
        panelPrincipal.add(panelNord, BorderLayout.NORTH);

        // Centre
        txtResultat = new JTextArea();
        txtResultat.setEditable(false);
        txtResultat.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtResultat.setBackground(Color.WHITE);
        txtResultat.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(txtResultat);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        // Sud
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);
        btnResultatsTornar = new RoundJButton("Tornar Enrere", new Dimension(200, 45));
        btnResultatsTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelSud.add(btnResultatsTornar);
        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // Listeners
        cmbVisualitzacio.addActionListener(e ->
                ctrlVista.opcioVisualitzacioCanviada((String) cmbVisualitzacio.getSelectedItem()));

        btnResultatsTornar.addActionListener(e -> ctrlVista.resultatsTornarEnrerePremut());

        return panelPrincipal;
    }

    public void actualitzarTitolResultats(String nomEnquesta) {
        lblResultatsTitol.setText("Resultats del Clustering per a " + nomEnquesta);
    }

    public void mostrarResultat(String text) {
        txtResultat.setText(text);
        txtResultat.setCaretPosition(0);
    }

    // =========================================================
    // Navegació entre cartes
    // =========================================================
    public void mostrarMenu() {
        cardLayout.show(panelCards, CARD_MENU);
    }

    public void mostrarSeleccioEnquesta() {
        cardLayout.show(panelCards, CARD_SELECCIO);
    }

    public void mostrarConfigAnalisi() {
        cardLayout.show(panelCards, CARD_CONFIG);
    }

    public void mostrarResultatsAnalisi() {
        cardLayout.show(panelCards, CARD_RESULTATS);
    }

    // Helpers ferVisible / ferInvisible com la resta de vistes
    public void ferVisible() {
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
    }
}
