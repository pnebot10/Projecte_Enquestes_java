package presentacio.vistes;

import dto.EnquestaDTO;
import presentacio.Controladors.CtrlVistaGestioAnalisis;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.util.List;

/**
 * Vista unificada per a la gestió d'anàlisis d'enquestes.
 */
public class VistaGestioAnalisis extends JFrame {
    /** Nom de la targeta del menú principal. */
    private static final String CARD_MENU = "MENU";
    /** Nom de la targeta de selecció d'enquesta. */
    private static final String CARD_SELECCIO = "SELECCIO";
    /** Nom de la targeta de configuració de paràmetres d'anàlisi. */
    private static final String CARD_CONFIG = "CONFIG";
    /** Nom de la targeta de visualització de resultats d'anàlisi. */
    private static final String CARD_RESULTATS = "RESULTATS";
    /** Gestor de disposició que permet canviar entre les diferents pantalles de la vista. */
    private CardLayout cardLayout;
    /** Panell contenidor de totes les pantalles (cards). */
    private JPanel panelCards;

    //elements del menu inicial analisi enquesta
    /** Botó per accedir a la creació d'un nou anàlisi. */
    private RoundJButton btnMenuMostrarAnalisis;
    /** Botó per visualitzar anàlisis ja existents. */
    private RoundJButton btnMenuCrearAnalisis;
    /** Botó per tornar al menú general de l'aplicació. */
    private RoundJButtonRed btnMenuTornar;

    //elements de la seleccio de l'enquesta
    /** Panell que conté la llista d'enquestes disponibles per analitzar. */
    private JPanel panelLlistaEnquestes;
    /** Botó per tornar enrere des de la pantalla de selecció d'enquesta al menú d'anàlisi. */
    private RoundJButtonRed btnSeleccioTornar;

    //elements de la configuracio d'analisi
    /** Etiqueta de títol que indica per quina enquesta s'està configurant l'anàlisi. */
    private JLabel lblConfigTitolEnquesta;
    /** ComboBox per seleccionar la mètrica de distància a utilitzar al clustering. */
    private JComboBox<String> cmbMetrica;
    /** ComboBox per seleccionar el criteri de selecció/nombre de clusters. */
    private JComboBox<String> cmbCriteriClusters;
    /** Spinner per especificar el nombre de clusters quan el criteri escolli és "nombre de clusters específic" */
    private JSpinner spNumClusters;
    /** Panell que conté el spinner i la seva etiqueta*/
    private JPanel panelSpinner;
    /** Botó per tornar enrere des de la configuració d'anàlisi a la selecció d'enquestes. */
    private RoundJButtonRed btnConfigTornar;
    /** Botó per confirmar la configuració i crear l'anàlisi al domini. */
    private RoundJButton btnConfigCrearAnalisi;

    //elements dels resultats
    /** Etiqueta de títol que indica els resultats del clustering i el nom de l'enquesta. */
    private JLabel lblResultatsTitol;
    /** ComboBox per seleccionar el mode de visualització dels resultats (membres, perfils, qualitat...). */
    private JComboBox<String> cmbVisualitzacio;
    /** Àrea de text on es mostren els resultats de l'anàlisi en format textual. */
    private JTextArea txtResultat;
    /** Botó per tornar des de la pantalla de resultats al menú d'anàlisi. */
    private RoundJButton btnResultatsTornar;

    // Opcions de visualització abalisi
    /** Opció de visualització: mostra l'anàlisi complet*/
    public static final String OPCIO_ANALISI_COMPLET = "Anàlisi Complet (Membres, Perfils, Representant, Qualitat)";
    /** Opció de visualització: només els membres dels clusters. */
    public static final String OPCIO_MEMBRES = "Membres dels Clusters";
    /** Opció de visualització: usuaris representatius de cada cluster. */
    public static final String OPCIO_REPRESENTANTS = "Usuaris Representatius de cada Cluster";
    /** Opció de visualització: perfils agregats dels clusters. */
    public static final String OPCIO_PERFILS = "Perfils dels Clusters";
    /** Opció de visualització: qualitat del clustering. */
    public static final String OPCIO_QUALITAT = "Qualitat del Clustering";
    /** Vector amb totes les opcions de visualització disponibles,*/
    private final String[] OPCIONS_VISUALITZACIO = {
            OPCIO_ANALISI_COMPLET,
            OPCIO_MEMBRES,
            OPCIO_REPRESENTANTS,
            OPCIO_PERFILS,
            OPCIO_QUALITAT
    };

    /**
     * Crea una nova instància de la vista de gestió d'anàlisis.
     */
    public VistaGestioAnalisis() {
        setTitle("Gestió d'Anàlisis d'Enquestes");
        //setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Inicialitza els components principals i configura el {@link CardLayout}
     * amb els diferents panells (menú, selecció, configuració i resultats).
     */
    private void inicialitzarComponents() {
        cardLayout = new CardLayout();
        panelCards = new JPanel(cardLayout);

        panelCards.add(crearPanellMenu(), CARD_MENU);
        panelCards.add(crearPanellSeleccioEnquesta(), CARD_SELECCIO);
        panelCards.add(crearPanellConfigAnalisi(), CARD_CONFIG);
        panelCards.add(crearPanellResultats(), CARD_RESULTATS);

        setContentPane(panelCards);
    }

    //menu inicial
    /**
     * Crea el panell principal del menú d'anàlisi amb les opcions
     * de crear un nou anàlisi o visualitzar-ne un d'existent.
     *
     * @return panell del menú d'anàlisi.
     */
    private JPanel crearPanellMenu() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel panelaux = new JPanel(new GridBagLayout());
        panelaux.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();

        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        spacer.setPreferredSize(new Dimension(120, 30));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.WEST;
        panelaux.add(spacer, gbc);

        JLabel lblTitol = new JLabel("ANÀLISI D'ENQUESTES", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        panelaux.add(lblTitol, gbc);

        btnMenuTornar = new RoundJButtonRed("Tornar", new Dimension(120, 30));
        btnMenuTornar.setFont(new Font("SansSerif", Font.PLAIN, 12));

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.EAST;
        panelaux.add(btnMenuTornar, gbc);

        panelPrincipal.add(panelaux, BorderLayout.NORTH);

        JPanel panelcentral = new JPanel();
        panelcentral.setOpaque(false);
        panelcentral.setLayout(new GridBagLayout());

        GridBagConstraints gbcCentral = new GridBagConstraints();
        gbcCentral.gridx = 0;
        gbcCentral.gridy = 0;
        gbcCentral.insets = new Insets(15, 0, 15, 0);
        gbcCentral.fill = GridBagConstraints.NONE;
        gbcCentral.anchor = GridBagConstraints.CENTER;

        btnMenuCrearAnalisis = new RoundJButton("Crear Anàlisi", new Dimension(250, 60));
        btnMenuCrearAnalisis.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelcentral.add(btnMenuCrearAnalisis, gbcCentral);

        gbcCentral.gridy = 1;
        btnMenuMostrarAnalisis = new RoundJButton("Veure Anàlisis", new Dimension(250, 60));
        btnMenuMostrarAnalisis.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelcentral.add(btnMenuMostrarAnalisis, gbcCentral);

        panelPrincipal.add(panelcentral, BorderLayout.CENTER);

        //listener
        btnMenuTornar.addActionListener(e -> CtrlVistaGestioAnalisis.getInstance().menuTornarPremut());
        btnMenuCrearAnalisis.addActionListener(e -> CtrlVistaGestioAnalisis.getInstance().menuCrearAnalisiPremut());
        btnMenuMostrarAnalisis.addActionListener(e -> CtrlVistaGestioAnalisis.getInstance().menuVeureAnalisisPremut());

        return panelPrincipal;
    }

    //seleccio enquesta
    /**
     * Crea el panell per seleccionar una enquesta sobre la qual fer o veure l'anàlisi.
     *
     * @return panell de selecció d'enquesta.
     */
    private JPanel crearPanellSeleccioEnquesta() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel lblTitol = new JLabel("Selecció d'Enquesta per Analitzar", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        panelLlistaEnquestes = new JPanel();
        panelLlistaEnquestes.setLayout(new BoxLayout(panelLlistaEnquestes, BoxLayout.Y_AXIS));
        panelLlistaEnquestes.setBackground(Color.WHITE);
        panelLlistaEnquestes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane aux = new JScrollPane(panelLlistaEnquestes);
        aux.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        aux.getVerticalScrollBar().setUnitIncrement(16); // Scroll més suau
        panelPrincipal.add(aux, BorderLayout.CENTER);

        JPanel panellfinal = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panellfinal.setOpaque(false);
        btnSeleccioTornar = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));
        btnSeleccioTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        panellfinal.add(btnSeleccioTornar);
        panelPrincipal.add(panellfinal, BorderLayout.SOUTH);

        //listener
        btnSeleccioTornar.addActionListener(e -> CtrlVistaGestioAnalisis.getInstance().seleccioTornarEnrerePremut());
        return panelPrincipal;
    }

    /**
     * Actualitza la llista de botons d'enquestes.
     * @param enquestes les enquestes que es volen mostrar
     */
    public void mostrarEnquestes(List<EnquestaDTO> enquestes) {
        // Neteja l'antic contingut
        panelLlistaEnquestes.removeAll();

        if (enquestes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("No s'han trobat enquestes per analitzar. Assegureu-vos que tenen respostes.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(new Color(150, 150, 150));

            // Centrar el missatge al panell de la llista
            JPanel aux = new JPanel(new GridBagLayout());
            aux.setBackground(Color.WHITE);
            aux.add(lblNoTrobades);
            panelLlistaEnquestes.add(Box.createVerticalGlue());
            panelLlistaEnquestes.add(aux);
            panelLlistaEnquestes.add(Box.createVerticalGlue());
        } else {
            // Crea un botó per a cada enquesta
            for (EnquestaDTO enquesta : enquestes) {
                crearBotoEnquesta(enquesta);
            }
            // Afegir un glue al final per empenyer els botons cap a dalt
            panelLlistaEnquestes.add(Box.createVerticalGlue());
        }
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

        // Descripció
        JLabel lblDescripcio = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcio.setPreferredSize(new Dimension(500, 60));
        lblDescripcio.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelEnquesta.add(lblDescripcio, BorderLayout.WEST);

        // Botó de Selecció
        String botoText = "Analitzar";

        RoundJButton btnSeleccionar = new RoundJButton(botoText, new Dimension(120,35));
        btnSeleccionar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSeleccionar.setPreferredSize(new Dimension(90, 20));

        // Listener per a la selecció
        btnSeleccionar.addActionListener(e -> {
            CtrlVistaGestioAnalisis.getInstance().enquestaSeleccionadaPremut(enquesta.getId(), enquesta.getNom());
        });

        JPanel panelBoto = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBoto.setOpaque(false);
        panelBoto.add(btnSeleccionar);

        panelEnquesta.add(panelBoto, BorderLayout.EAST);

        // Assegurar-se que el panell de l'enquesta s'alinea a l'esquerra i s'expandeix
        JPanel aux = new JPanel(new FlowLayout(FlowLayout.CENTER));
        aux.setOpaque(false);
        aux.add(panelEnquesta);
        panelLlistaEnquestes.add(aux);
    }

  // configuracio analisi

    /**
     * Crea el panell de configuració de l'anàlisi, on es defineixen
     * la mètrica de distància, el criteri de selecció de clústers
     * i, opcionalment, el nombre de clústers.
     *
     * @return panell de configuració de l'anàlisi.
     */
    private JPanel crearPanellConfigAnalisi() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(10, 30, 10, 30)); // menys marge vertical

        lblConfigTitolEnquesta = new JLabel("Configurar Paràmetres d'Anàlisi - TOT noOBLIGATORI", SwingConstants.CENTER);
        lblConfigTitolEnquesta.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblConfigTitolEnquesta.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblConfigTitolEnquesta, BorderLayout.NORTH);

        JPanel panelConfig = new JPanel();
        panelConfig.setLayout(new BoxLayout(panelConfig, BoxLayout.Y_AXIS));
        panelConfig.setOpaque(false);
        panelConfig.setBorder(new EmptyBorder(20, 0, 20, 0));

        //metrica
        JPanel panelMetrica = crearPanelOpcio("Mètrica de Distància:");
        cmbMetrica = new JComboBox<>(new String[]{
                "distancia euclediana",
                "distancia manhattan"
        });
        cmbMetrica.setSelectedItem("distancia euclediana");
        panelMetrica.add(cmbMetrica);

        //criteri
        JPanel panelCriteri = crearPanelOpcio("Criteri de Selecció de Clústers:");
        cmbCriteriClusters = new JComboBox<>(new String[]{
                "nombre optim de clusters",
                "nombre de clusters específic",
                "nombre de clusters amb millor qualitat"
        });
        panelCriteri.add(cmbCriteriClusters);

        panelSpinner = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelSpinner.setOpaque(false);
        JLabel lblNumClusters = new JLabel("Nombre de clústers:");
        spNumClusters = new JSpinner(new SpinnerNumberModel(2, 2, 50, 1));
        spNumClusters.setPreferredSize(new Dimension(60, 25));
        panelSpinner.add(lblNumClusters);
        panelSpinner.add(spNumClusters);
        panelSpinner.setVisible(false);
        panelCriteri.add(panelSpinner);

        panelMetrica.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelCriteri.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelConfig.add(panelMetrica);
        panelConfig.add(Box.createVerticalStrut(5)); // separació petita
        panelConfig.add(panelCriteri);

        panelPrincipal.add(panelConfig, BorderLayout.CENTER);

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
                panelSpinner.setVisible("nombre de clusters específic".equals(seleccionat));
                panelSpinner.revalidate();
                panelSpinner.repaint();
            }
        });

        btnConfigTornar.addActionListener(e -> CtrlVistaGestioAnalisis.getInstance().configTornarEnrerePremut());
        btnConfigCrearAnalisi.addActionListener(e -> {
            String metrica = (String) cmbMetrica.getSelectedItem();
            String criteri = (String) cmbCriteriClusters.getSelectedItem();
            Integer numClusters = null;
            if ("nombre de clusters específic".equals(criteri)) {
                numClusters = (Integer) spNumClusters.getValue();
            }
            CtrlVistaGestioAnalisis.getInstance().crearAnalisiPremut(metrica, criteri, numClusters);
        });

        return panelPrincipal;
    }

    /**
     * Crea un panell auxiliar per mostrar una etiqueta d'opció.
     *
     * @param etiqueta text de l'etiqueta a mostrar.
     * @return panell amb l'etiqueta corresponent.
     */
    private JPanel crearPanelOpcio(String etiqueta) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        panel.setOpaque(false);

        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));

        panel.add(lbl);
        return panel;
    }

    /**
     * Actualitza el títol del panell de configuració per incloure
     * el nom de l'enquesta seleccionada.
     *
     * @param nomEnquesta nom de l'enquesta que s'està analitzant.
     */
    public void actualitzarTitolConfig(String nomEnquesta) {
        lblConfigTitolEnquesta.setText("Configurar Paràmetres d'Anàlisi - " + nomEnquesta);
    }

    //resultats

    /**
     * Crea el panell de visualització dels resultats del clustering
     * sobre l'enquesta seleccionada.
     *
     * @return panell de resultats.
     */
    private JPanel crearPanellResultats() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel panelaux = new JPanel(new BorderLayout(15, 10));
        panelaux.setOpaque(false);

        lblResultatsTitol = new JLabel("Resultats del Clustering", SwingConstants.CENTER);
        lblResultatsTitol.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblResultatsTitol.setForeground(new Color(52, 152, 219));
        panelaux.add(lblResultatsTitol, BorderLayout.NORTH);

        JPanel panelSeleccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelSeleccio.setOpaque(false);

        panelSeleccio.add(new JLabel("Selecciona Què Mostrar:"));
        cmbVisualitzacio = new JComboBox<>(OPCIONS_VISUALITZACIO);
        cmbVisualitzacio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panelSeleccio.add(cmbVisualitzacio);

        panelaux.add(panelSeleccio, BorderLayout.CENTER);
        panelPrincipal.add(panelaux, BorderLayout.NORTH);

        txtResultat = new JTextArea();
        txtResultat.setEditable(false);
        txtResultat.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtResultat.setBackground(Color.WHITE);
        txtResultat.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane s = new JScrollPane(txtResultat);
        s.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        panelPrincipal.add(s, BorderLayout.CENTER);

        JPanel panelbaix = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelbaix.setOpaque(false);
        btnResultatsTornar = new RoundJButton("Tornar Enrere", new Dimension(200, 45));
        btnResultatsTornar.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelbaix.add(btnResultatsTornar);
        panelPrincipal.add(panelbaix, BorderLayout.SOUTH);

        // Listeners
        cmbVisualitzacio.addActionListener(e ->
                CtrlVistaGestioAnalisis.getInstance().opcioVisualitzacioCanviada((String) cmbVisualitzacio.getSelectedItem()));

        btnResultatsTornar.addActionListener(e -> CtrlVistaGestioAnalisis.getInstance().resultatsTornarEnrerePremut());

        return panelPrincipal;
    }

    /**
     * Actualitza el títol del panell de resultats per incloure
     * el nom de l'enquesta sobre la qual s'ha fet el clustering.
     *
     * @param nomEnquesta nom de l'enquesta analitzada.
     */
    public void actualitzarTitolResultats(String nomEnquesta) {
        lblResultatsTitol.setText("Resultats del Clustering per a " + nomEnquesta);
    }

    /**
     * Mostra el text de resultats generat pel controlador (membres,
     * perfils, representants, qualitat, etc.).
     *
     * @param text text complet dels resultats a mostrar a la zona central.
     */
    public void mostrarResultat(String text) {
        txtResultat.setText(text);
        txtResultat.setCaretPosition(0);
    }

    // navagacio entre cards
    /** Mostra el menú principal d'anàlisi. */
    public void mostrarMenu() {
        cardLayout.show(panelCards, CARD_MENU);
    }
    /** Mostra el panell de selecció d'enquesta.*/
    public void mostrarSeleccioEnquesta() {
        cardLayout.show(panelCards, CARD_SELECCIO);
    }
    /** Mostra el panell de configuració de l'anàlisi.*/
    public void mostrarConfigAnalisi() {
        cardLayout.show(panelCards, CARD_CONFIG);
    }
    /** Mostra el panell de resultats del clustering.*/
    public void mostrarResultatsAnalisi() {
        cardLayout.show(panelCards, CARD_RESULTATS);
    }
    /** Fa visible la finestra de gestió d'anàlisi.*/
    public void ferVisible() {
        setVisible(true);
    }
    /** Oculta la finestra de gestió d'anàlisi.*/
    public void ferInvisible() {
        setVisible(false);
    }
}
