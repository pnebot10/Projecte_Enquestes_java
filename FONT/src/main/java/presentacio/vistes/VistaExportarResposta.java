package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

import dto.EnquestaDTO;
import presentacio.Controladors.CtrlVistaExportarResposta;

public class VistaExportarResposta extends JFrame {

    private final CtrlVistaExportarResposta ctrlVista;

    // Gestor de pantalles (CardLayout)
    private CardLayout cardLayout;
    private JPanel panelContenidor;

    // --- COMPONENTS PANELL 1: SELECCIÓ ENQUESTA ---
    private JPanel panelSeleccioEnquesta;
    private JPanel panelLlistaEnquestesItems;
    private final RoundJButtonRed btnTornarMenu = new RoundJButtonRed("Tornar al Menú", new Dimension(250, 40));

    // --- COMPONENTS PANELL 2: EXPORTAR ---
    private JPanel panelExportacio;
    private JLabel lblSubtitolExport;

    // Camps per l'exportació
    private JTextField txtNomFitxer;
    private JLabel lblDirectoriSeleccionat;
    private RoundJButton btnAccioExportar;
    private final RoundJButtonRed btnTornarAEnquestes = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    // Estat
    private int idEnquestaSeleccionada = -1;
    private File directoriSeleccionat = null;

    // Constants per als noms de les "Cartes"
    private static final String CARD_SELECCIO = "SELECCIO";
    private static final String CARD_EXPORT = "EXPORT";

    public VistaExportarResposta(CtrlVistaExportarResposta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Exportar Respostes");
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
        inicialitzarPanelExportacio();

        panelContenidor.add(panelSeleccioEnquesta, CARD_SELECCIO);
        panelContenidor.add(panelExportacio, CARD_EXPORT);

        this.setContentPane(panelContenidor);
    }

    // =================================================================================
    // PANTALLA 1: SELECCIÓ D'ENQUESTA (Igual que a Importar)
    // =================================================================================
    private void inicialitzarPanelSeleccioEnquesta() {
        panelSeleccioEnquesta = new JPanel(new BorderLayout());
        panelSeleccioEnquesta.setBackground(new Color(240, 245, 250));
        panelSeleccioEnquesta.setBorder(new EmptyBorder(25, 25, 25, 25));

        // NORD
        JLabel lblTitol = new JLabel("Selecciona Enquesta per Exportar", SwingConstants.CENTER);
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
    // PANTALLA 2: CONFIGURACIÓ DE L'EXPORTACIÓ
    // =================================================================================
    private void inicialitzarPanelExportacio() {
        panelExportacio = new JPanel(new BorderLayout());
        panelExportacio.setBackground(new Color(240, 245, 250));
        panelExportacio.setBorder(new EmptyBorder(25, 25, 25, 25));

        // --- NORD: TÍTOLS ---
        JLabel lblTitol = new JLabel("Configuració de l'Exportació", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(230, 126, 34)); // Taronja per diferenciar d'Importar
        lblTitol.setBorder(new EmptyBorder(0, 0, 10, 0));

        lblSubtitolExport = new JLabel("Enquesta: ...", SwingConstants.CENTER);
        lblSubtitolExport.setFont(new Font("SansSerif", Font.ITALIC, 18));
        lblSubtitolExport.setForeground(new Color(52, 152, 219));

        JPanel panelCapcalera = new JPanel(new BorderLayout());
        panelCapcalera.setOpaque(false);
        panelCapcalera.add(lblTitol, BorderLayout.NORTH);
        panelCapcalera.add(lblSubtitolExport, BorderLayout.CENTER);
        panelExportacio.add(panelCapcalera, BorderLayout.NORTH);


        // --- CENTRE: FORMULARI DE NOM I CARPETA ---
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // 1. Camp NOM DEL FITXER
        JLabel lblNomFitxer = new JLabel("Nom del fitxer de sortida (sense extensió):");
        lblNomFitxer.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelCentral.add(lblNomFitxer, gbc);

        gbc.gridy++;
        txtNomFitxer = new JTextField(20);
        txtNomFitxer.setFont(new Font("SansSerif", Font.PLAIN, 14));
        // Afegim un listener simple per activar el botó si hi ha text i carpeta
        txtNomFitxer.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { validarFormulari(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { validarFormulari(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { validarFormulari(); }
        });
        panelCentral.add(txtNomFitxer, gbc);

        gbc.gridy++;
        panelCentral.add(Box.createVerticalStrut(20), gbc); // Espai separador

        // 2. Selecció de CARPETA
        gbc.gridy++;
        JLabel lblDirectori = new JLabel("Carpeta de destí:");
        lblDirectori.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelCentral.add(lblDirectori, gbc);

        gbc.gridy++;
        // Panell horitzontal per label + botó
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

        panelCentral.add(panelPath, gbc);

        panelExportacio.add(panelCentral, BorderLayout.CENTER);


        // --- SUD: BOTONS D'ACCIÓ ---
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        panelSud.setOpaque(false);

        // Botó Tornar
        btnTornarAEnquestes.addActionListener(e -> mostrarPantallaSeleccioEnquesta());

        // Botó Exportar (Inicialment desactivat)
        btnAccioExportar = new RoundJButton("Exportar Dades", new Dimension(200, 45));
        btnAccioExportar.setEnabled(false);
        btnAccioExportar.addActionListener(e -> executarExportacio());

        panelSud.add(btnTornarAEnquestes);
        panelSud.add(btnAccioExportar);

        panelExportacio.add(panelSud, BorderLayout.SOUTH);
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
        // Resetegem l'estat
        directoriSeleccionat = null;
        lblDirectoriSeleccionat.setText("Cap carpeta seleccionada");
        lblDirectoriSeleccionat.setForeground(Color.GRAY);
        txtNomFitxer.setText("");
        validarFormulari();

        // Tornem a la llista
        carregarLlistaEnquestes();
        cardLayout.show(panelContenidor, CARD_SELECCIO);
    }

    private void prepararPantallaExportacio(int idEnquesta, String nomEnquesta) {
        this.idEnquestaSeleccionada = idEnquesta;
        this.lblSubtitolExport.setText("Enquesta: " + nomEnquesta);
        cardLayout.show(panelContenidor, CARD_EXPORT);
    }

    // =================================================================================
    // LÒGICA DE FITXERS I EXPORTACIÓ
    // =================================================================================

    private void obrirSelectorDeDirectoris() {
        JFileChooser dirChooser = new JFileChooser();
        dirChooser.setDialogTitle("Selecciona la carpeta de destí");
        // CONFIGURACIÓ CLAU: NOMÉS DIRECTORIS
        dirChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        dirChooser.setAcceptAllFileFilterUsed(false);

        int userSelection = dirChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            directoriSeleccionat = dirChooser.getSelectedFile();

            // Actualitzem la UI
            lblDirectoriSeleccionat.setText(" " + directoriSeleccionat.getAbsolutePath()); // Espai per estètica
            lblDirectoriSeleccionat.setForeground(new Color(44, 62, 80)); // Color fosc

            validarFormulari();
        }
    }

    /**
     * Comprova si tenim carpeta i nom de fitxer per habilitar el botó.
     */
    private void validarFormulari() {
        boolean hiHaText = !txtNomFitxer.getText().trim().isEmpty();
        boolean hiHaCarpeta = (directoriSeleccionat != null);
        btnAccioExportar.setEnabled(hiHaText && hiHaCarpeta);
    }

    private void executarExportacio() {
        if (directoriSeleccionat != null && idEnquestaSeleccionada != -1) {
            String nomFitxer = txtNomFitxer.getText().trim();

            // Validació simple del nom (evitar caràcters il·legals podria fer-se aquí)
            if (nomFitxer.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Has d'escriure un nom per al fitxer.", "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }


            try {
                // Deleguem al controlador passant PATH (String) i NOM (String)
                ctrlVista.exportarFitxerPulsat(idEnquestaSeleccionada, directoriSeleccionat.getAbsolutePath(), nomFitxer);

                JOptionPane.showMessageDialog(this, "Exportació completada correctament a:\n" + directoriSeleccionat.getAbsolutePath(), "Èxit", JOptionPane.INFORMATION_MESSAGE);
                mostrarPantallaSeleccioEnquesta();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en exportar:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // =================================================================================
    // HELPERS (LLISTA ENQUESTES)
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

        // Botó per seleccionar l'enquesta i anar a la pantalla d'exportació
        RoundJButton btnSeleccionar = new RoundJButton("Seleccionar", new Dimension(120, 35));
        btnSeleccionar.addActionListener(e -> prepararPantallaExportacio(enquesta.getId(), enquesta.getNom()));

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setOpaque(false);
        btnWrapper.add(btnSeleccionar);
        panelItem.add(btnWrapper, BorderLayout.EAST);

        panelLlistaEnquestesItems.add(panelItem);
    }
}