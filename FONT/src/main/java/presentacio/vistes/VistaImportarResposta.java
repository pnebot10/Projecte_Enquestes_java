package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.List;

import dto.EnquestaDTO;
import presentacio.Controladors.CtrlVistaImportarResposta;

public class VistaImportarResposta extends JFrame {

    private final CtrlVistaImportarResposta ctrlVista;

    // Gestor de pantalles (CardLayout)
    private CardLayout cardLayout;
    private JPanel panelContenidor;

    // --- COMPONENTS PANELL 1: SELECCIÓ ENQUESTA ---
    private JPanel panelSeleccioEnquesta;
    private JPanel panelLlistaEnquestesItems;
    private final RoundJButtonRed btnTornarMenu = new RoundJButtonRed("Tornar al Menú", new Dimension(250, 40));

    // --- COMPONENTS PANELL 2: IMPORTAR FITXER ---
    private JPanel panelImportacio;
    private JLabel lblSubtitolImport;
    private JLabel lblFitxerSeleccionat;
    private RoundJButton btnAccioImportar;
    private final RoundJButtonRed btnTornarAEnquestes = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    // Estat
    private int idEnquestaSeleccionada = -1;
    private File fitxerSeleccionat = null;

    // Constants per als noms de les "Cartes"
    private static final String CARD_SELECCIO = "SELECCIO";
    private static final String CARD_IMPORT = "IMPORT";

    public VistaImportarResposta(CtrlVistaImportarResposta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Importar Respostes");
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicialitzarComponents();

        setPreferredSize(new Dimension(900, 650));
        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        cardLayout = new CardLayout();
        panelContenidor = new JPanel(cardLayout);

        // Inicialitzem les dues pantalles
        inicialitzarPanelSeleccioEnquesta();
        inicialitzarPanelImportacio();

        panelContenidor.add(panelSeleccioEnquesta, CARD_SELECCIO);
        panelContenidor.add(panelImportacio, CARD_IMPORT);

        this.setContentPane(panelContenidor);
    }

    // =================================================================================
    // PANTALLA 1: SELECCIÓ D'ENQUESTA (Estil idèntic a l'anterior)
    // =================================================================================
    private void inicialitzarPanelSeleccioEnquesta() {
        panelSeleccioEnquesta = new JPanel(new BorderLayout());
        panelSeleccioEnquesta.setBackground(new Color(240, 245, 250));
        panelSeleccioEnquesta.setBorder(new EmptyBorder(25, 25, 25, 25));

        // NORD
        JLabel lblTitol = new JLabel("Selecciona Enquesta per Importar", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelSeleccioEnquesta.add(lblTitol, BorderLayout.NORTH);

        // CENTRE
        panelLlistaEnquestesItems = new JPanel();
        panelLlistaEnquestesItems.setLayout(new BoxLayout(panelLlistaEnquestesItems, BoxLayout.Y_AXIS));
        panelLlistaEnquestesItems.setBackground(Color.WHITE);
        panelLlistaEnquestesItems.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaEnquestesItems);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panelSeleccioEnquesta.add(scrollPane, BorderLayout.CENTER);

        // SUD
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);
        btnTornarMenu.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
        panelSud.add(btnTornarMenu);
        panelSeleccioEnquesta.add(panelSud, BorderLayout.SOUTH);
    }

    // =================================================================================
    // PANTALLA 2: SELECCIÓ DE FITXER
    // =================================================================================
    private void inicialitzarPanelImportacio() {
        panelImportacio = new JPanel(new BorderLayout());
        panelImportacio.setBackground(new Color(240, 245, 250));
        panelImportacio.setBorder(new EmptyBorder(25, 25, 25, 25));

        // --- NORD: TÍTOLS ---
        JLabel lblTitol = new JLabel("Importar Fitxer de Respostes", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(46, 204, 113)); // Verd (Acció constructiva)
        lblTitol.setBorder(new EmptyBorder(0, 0, 10, 0));

        lblSubtitolImport = new JLabel("Enquesta: ...", SwingConstants.CENTER);
        lblSubtitolImport.setFont(new Font("SansSerif", Font.ITALIC, 18));
        lblSubtitolImport.setForeground(new Color(52, 152, 219));

        JPanel panelCapcalera = new JPanel(new BorderLayout());
        panelCapcalera.setOpaque(false);
        panelCapcalera.add(lblTitol, BorderLayout.NORTH);
        panelCapcalera.add(lblSubtitolImport, BorderLayout.CENTER);
        panelImportacio.add(panelCapcalera, BorderLayout.NORTH);


        // --- CENTRE: AREA DE SELECCIÓ DE FITXER ---
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        // Icona o Text informatiu
        JLabel lblInstruccio = new JLabel("Selecciona un fitxer de text (.txt) amb les respostes:");
        lblInstruccio.setFont(new Font("SansSerif", Font.PLAIN, 16));
        panelCentral.add(lblInstruccio, gbc);

        // Botó "Triar Fitxer"
        gbc.gridy++;
        RoundJButton btnTriarFitxer = new RoundJButton("Triar Fitxer...", new Dimension(200, 45));
        btnTriarFitxer.addActionListener(e -> obrirSelectorDeFitxers());
        panelCentral.add(btnTriarFitxer, gbc);

        // Label per mostrar el nom del fitxer
        gbc.gridy++;
        lblFitxerSeleccionat = new JLabel("Cap fitxer seleccionat");
        lblFitxerSeleccionat.setFont(new Font("Monospaced", Font.BOLD, 14));
        lblFitxerSeleccionat.setForeground(Color.GRAY);
        panelCentral.add(lblFitxerSeleccionat, gbc);

        panelImportacio.add(panelCentral, BorderLayout.CENTER);


        // --- SUD: BOTONS D'ACCIÓ ---
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        panelSud.setOpaque(false);

        // Botó Tornar
        btnTornarAEnquestes.addActionListener(e -> mostrarPantallaSeleccioEnquesta());

        // Botó Importar (Inicialment desactivat)
        btnAccioImportar = new RoundJButton("Importar Dades", new Dimension(200, 45));
        btnAccioImportar.setEnabled(false); // Desactivat fins que es triï fitxer
        btnAccioImportar.addActionListener(e -> executarImportacio());

        panelSud.add(btnTornarAEnquestes);
        panelSud.add(btnAccioImportar);

        panelImportacio.add(panelSud, BorderLayout.SOUTH);
    }

    // =================================================================================
    // LÒGICA VISUAL I NAVEGACIÓ
    // =================================================================================

    public void ferVisible() {
        carregarLlistaEnquestes();
        cardLayout.show(panelContenidor, CARD_SELECCIO);
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
    }

    private void mostrarPantallaSeleccioEnquesta() {
        // Resetegem l'estat de la pantalla d'importació
        fitxerSeleccionat = null;
        lblFitxerSeleccionat.setText("Cap fitxer seleccionat");
        lblFitxerSeleccionat.setForeground(Color.GRAY);
        btnAccioImportar.setEnabled(false);

        // Tornem a la llista
        carregarLlistaEnquestes();
        cardLayout.show(panelContenidor, CARD_SELECCIO);
    }

    /**
     * Navega a la pantalla 2 preparant-la per l'enquesta triada.
     */
    private void prepararPantallaImportacio(int idEnquesta, String nomEnquesta) {
        this.idEnquestaSeleccionada = idEnquesta;
        this.lblSubtitolImport.setText("Enquesta: " + nomEnquesta);

        cardLayout.show(panelContenidor, CARD_IMPORT);
    }

    // =================================================================================
    // LÒGICA DE FITXERS I IMPORTACIÓ
    // =================================================================================

    private void obrirSelectorDeFitxers() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Selecciona el fitxer de respostes");
        // Filtre per només acceptar .txt
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fitxers de text (*.txt)", "txt"));
        fileChooser.setAcceptAllFileFilterUsed(false);

        int userSelection = fileChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            fitxerSeleccionat = fileChooser.getSelectedFile();

            // Actualitzem la UI
            lblFitxerSeleccionat.setText(fitxerSeleccionat.getName());
            lblFitxerSeleccionat.setForeground(new Color(52, 152, 219)); // Blau

            // Habilitem el botó d'importar
            btnAccioImportar.setEnabled(true);
        }
    }

    private void executarImportacio() {
        if (fitxerSeleccionat != null && idEnquestaSeleccionada != -1) {
            try {
                // Deleguem al controlador l'acció final
                ctrlVista.importarFitxerPulsat(idEnquestaSeleccionada, fitxerSeleccionat);

                // Feedback d'èxit (si el controlador no llença excepció)
                JOptionPane.showMessageDialog(this, "Importació completada correctament!", "Èxit", JOptionPane.INFORMATION_MESSAGE);
                mostrarPantallaSeleccioEnquesta(); // Tornem a l'inici

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en importar el fitxer:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // =================================================================================
    // HELPERS (LLISTA ENQUESTES) - Reutilitzat
    // =================================================================================

    private void carregarLlistaEnquestes() {
        panelLlistaEnquestesItems.removeAll();
        List<EnquestaDTO> enquestes = ctrlVista.obtenirEnquestesPerSeleccio();

        if (enquestes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("No s'han trobat enquestes.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            panelLlistaEnquestesItems.add(lblNoTrobades);
        } else {
            for (EnquestaDTO enquesta : enquestes) {
                crearBotoEnquesta(enquesta);
            }
        }
        panelLlistaEnquestesItems.add(Box.createVerticalGlue());
        panelLlistaEnquestesItems.revalidate();
        panelLlistaEnquestesItems.repaint();
    }

    private void crearBotoEnquesta(EnquestaDTO enquesta) {
        JPanel panelItem = new JPanel(new BorderLayout(15, 0));
        panelItem.setOpaque(false);
        panelItem.setMaximumSize(new Dimension(800, 70));
        panelItem.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0),
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1)
        ));

        JLabel lblInfo = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblInfo.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelItem.add(lblInfo, BorderLayout.CENTER);

        // Botó per seleccionar l'enquesta i anar a la pantalla de fitxers
        RoundJButton btnSeleccionar = new RoundJButton("Seleccionar", new Dimension(120, 35));
        btnSeleccionar.addActionListener(e -> prepararPantallaImportacio(enquesta.getId(), enquesta.getNom()));

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setOpaque(false);
        btnWrapper.add(btnSeleccionar);
        panelItem.add(btnWrapper, BorderLayout.EAST);

        panelLlistaEnquestesItems.add(panelItem);
    }
}