package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;

import dto.EnquestaDTO;
import dto.PreguntaDTO;
import presentacio.Controladors.CtrlVistaRespostes;

/**
 * Vista unificada per a la gestió de Respostes.
 * Estil basat en VistaEnquestes: Llista directa sense menú previ.
 */
public class VistaRespostes extends JFrame {

    private final CtrlVistaRespostes ctrlVista;

    // --- GESTIÓ DE PANTALLES (CardLayout) ---
    private CardLayout cardLayout;
    private JPanel panelContenidor;

    // TARGETES (CARDS)
    private static final String CARD_LLISTA = "LLISTA"; // Pantalla Principal
    private static final String CARD_SELECCIO_PREGUNTA = "SELECCIO_PREGUNTA"; // Per Modificar/Esborrar respostes concretes
    private static final String CARD_EDICIO_MODIFICAR = "EDICIO_MODIFICAR";   // Edició puntual d'una resposta
    private static final String CARD_RESPONDRE_SEQ = "RESPONDRE_SEQ";         // Respondre enquesta seqüencialment
    private static final String CARD_IMPORT = "IMPORT";
    private static final String CARD_EXPORT = "EXPORT";

    // --- ESTAT DE LA VISTA ---
    private enum ModeOperacio {
        RESPONDRE, MODIFICAR, ESBORRAR, IMPORTAR, EXPORTAR
    }
    private ModeOperacio modeActual; // Per saber si estem modificant o esborrant a la llista de preguntes
    private int idEnquestaSeleccionada = -1;
    private String nomEnquestaSeleccionada = "";

    // Dades per Respondre Seqüencialment
    private List<PreguntaDTO> preguntesSessio;
    private int indexPreguntaActual = 0;

    // Dades per Modificar
    private PreguntaDTO preguntaEnEdicio;

    // --- COMPONENTS UI ---

    // 1. LLISTA PRINCIPAL
    private JPanel panelLlistaEnquestes; // Contenidor del scroll
    private JPanel panelLlistaEnquestesItems; // Contenidor intern dels items
    private JLabel lblTitol;

    // 2. SELECCIÓ PREGUNTA (Modificar/Esborrar)
    private JPanel panelSeleccioPregunta;
    private JPanel panelLlistaPreguntesItems;
    private JLabel lblSubtitolPregunta;

    // 3. EDICIÓ PUNTUAL (Modificar)
    private JPanel panelEdicioModificar;
    private JPanel panelInputModificar;
    private JLabel lblEnunciatModificar;

    // 4. RESPONDRE SEQÜENCIAL
    private JPanel panelRespondreSeq;
    private JLabel lblProgresSeq;
    private JLabel lblEnunciatSeq;
    private JPanel panelInputSeq;
    private RoundJButton btnSeguentSeq;
    private RoundJButtonRed btnAnteriorSeq;

    // 5. IMPORTAR
    private JPanel panelImport;
    private JLabel lblSubtitolImport;
    private JLabel lblFitxerImport;
    private RoundJButton btnConfirmarImport;
    private File fitxerSeleccionatImport;

    // 6. EXPORTAR
    private JPanel panelExport;
    private JLabel lblSubtitolExport;
    private JTextField txtNomFitxerExport;
    private JLabel lblDirectoriExport;
    private RoundJButton btnConfirmarExport;
    private File directoriSeleccionatExport;

    // REFERÈNCIES ALS INPUTS DINÀMICS (Reutilitzats)
    private JTextArea inputAreaText;
    private JTextField inputCampText;
    private ButtonGroup inputGrupRadios;
    private List<JCheckBox> inputLlistaChecks;

    // Botó Global
    private final RoundJButtonRed btnTornarEnrereGlobal = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    public VistaRespostes(CtrlVistaRespostes ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Gestió de Respostes");
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicialitzarComponents();

        setPreferredSize(new Dimension(1100, 750));
        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // NORD: Títol
        lblTitol = new JLabel("Gestió de Respostes", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // CENTRE: CardLayout
        cardLayout = new CardLayout();
        panelContenidor = new JPanel(cardLayout);
        panelContenidor.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Inicialització de panells
        inicialitzarPanelLlistaEnquestes();
        inicialitzarPanelSeleccioPregunta();
        inicialitzarPanelEdicioModificar();
        inicialitzarPanelRespondreSequencial();
        inicialitzarPanelImport();
        inicialitzarPanelExport();

        // Afegir cards
        panelContenidor.add(panelLlistaEnquestes, CARD_LLISTA);
        panelContenidor.add(panelSeleccioPregunta, CARD_SELECCIO_PREGUNTA);
        panelContenidor.add(panelEdicioModificar, CARD_EDICIO_MODIFICAR);
        panelContenidor.add(panelRespondreSeq, CARD_RESPONDRE_SEQ);
        panelContenidor.add(panelImport, CARD_IMPORT);
        panelContenidor.add(panelExport, CARD_EXPORT);

        panelPrincipal.add(panelContenidor, BorderLayout.CENTER);

        // SUD: Botó Global Tornar Enrere
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        btnTornarEnrereGlobal.addActionListener(e -> accioTornarEnrereGlobal());
        panelSud.add(btnTornarEnrereGlobal);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        this.setContentPane(panelPrincipal);
    }

    /**
     * Gestió del botó "Tornar Enrere" global.
     */
    private void accioTornarEnrereGlobal() {
        // Si estem al panell de la llista principal, sortim al menú principal
        if (panelLlistaEnquestes.isVisible()) {
            ctrlVista.tornarEnrerePulsat();
        }
        // Si estem editant una resposta concreta, tornem a la llista de preguntes
        else if (panelEdicioModificar.isVisible()) {
            cardLayout.show(panelContenidor, CARD_SELECCIO_PREGUNTA);
        }
        // En qualsevol altre cas (Respondre, Importar, Exportar, Llista Preguntes), tornem a la llista d'enquestes
        else {
            activarModeLlista();
        }
    }

    // =================================================================================
    // 1. PANELL LLISTA ENQUESTES (PANTALLA PRINCIPAL)
    // =================================================================================
    private void inicialitzarPanelLlistaEnquestes() {
        panelLlistaEnquestesItems = new JPanel();
        panelLlistaEnquestesItems.setLayout(new BoxLayout(panelLlistaEnquestesItems, BoxLayout.Y_AXIS));
        panelLlistaEnquestesItems.setBackground(Color.WHITE);
        panelLlistaEnquestesItems.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaEnquestesItems);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        panelLlistaEnquestes = new JPanel(new BorderLayout());
        panelLlistaEnquestes.add(scrollPane, BorderLayout.CENTER);
    }

    public void activarModeLlista() {
        lblTitol.setText("Gestió de Respostes");
        carregarLlistaEnquestes();
        cardLayout.show(panelContenidor, CARD_LLISTA);
    }

    private void carregarLlistaEnquestes() {
        panelLlistaEnquestesItems.removeAll();
        List<EnquestaDTO> enquestes = ctrlVista.obtenirEnquestesPerSeleccio();

        if (enquestes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("No hi ha enquestes disponibles.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(Color.GRAY);

            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblNoTrobades);
            panelLlistaEnquestesItems.add(wrapper);
        } else {
            for (EnquestaDTO e : enquestes) {
                crearItemEnquesta(e);
            }
        }
        panelLlistaEnquestesItems.add(Box.createVerticalGlue());
        panelLlistaEnquestesItems.revalidate();
        panelLlistaEnquestesItems.repaint();
    }

    private void crearItemEnquesta(EnquestaDTO enquesta) {
        JPanel panelItem = new JPanel(new BorderLayout(15, 0));
        panelItem.setOpaque(false);
        panelItem.setMaximumSize(new Dimension(1000, 85));
        panelItem.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0),
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1)
        ));

        // Info Enquesta
        JLabel lblInfo = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblInfo.setPreferredSize(new Dimension(300, 60));
        lblInfo.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelItem.add(lblInfo, BorderLayout.WEST);

        // Botons d'Acció per Fila
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 10));
        panelBotons.setOpaque(false);

        Dimension dimBoto = new Dimension(110, 35);
        Font fontBoto = new Font("SansSerif", Font.BOLD, 11);

        // 1. RESPONDRE
        RoundJButton btnRespondre = new RoundJButton("Respondre", dimBoto);
        btnRespondre.setFont(fontBoto);
        btnRespondre.setBackground(new Color(46, 204, 113)); // Verd
        btnRespondre.addActionListener(e -> prepararRespondreEnquesta(enquesta));
        panelBotons.add(btnRespondre);

        // 2. MODIFICAR
        RoundJButton btnModificar = new RoundJButton("Modificar", dimBoto);
        btnModificar.setFont(fontBoto);
        btnModificar.addActionListener(e -> prepararSeleccioPregunta(enquesta, ModeOperacio.MODIFICAR));
        panelBotons.add(btnModificar);

        // 3. IMPORTAR
        RoundJButton btnImportar = new RoundJButton("Importar", dimBoto);
        btnImportar.setFont(fontBoto);
        btnImportar.setBackground(new Color(155, 89, 182)); // Lila
        btnImportar.addActionListener(e -> prepararPantallaImport(enquesta));
        panelBotons.add(btnImportar);

        // 4. EXPORTAR
        RoundJButton btnExportar = new RoundJButton("Exportar", dimBoto);
        btnExportar.setFont(fontBoto);
        btnExportar.setBackground(new Color(243, 156, 18)); // Taronja
        btnExportar.addActionListener(e -> prepararPantallaExport(enquesta));
        panelBotons.add(btnExportar);

        // 5. ESBORRAR (MOUT AL FINAL)
        RoundJButtonRed btnEsborrar = new RoundJButtonRed("Esborrar", dimBoto);
        btnEsborrar.setFont(fontBoto);
        btnEsborrar.addActionListener(e -> prepararSeleccioPregunta(enquesta, ModeOperacio.ESBORRAR));
        panelBotons.add(btnEsborrar);

        panelItem.add(panelBotons, BorderLayout.CENTER);
        panelLlistaEnquestesItems.add(panelItem);
    }

    // =================================================================================
    // 2. RESPONDRE SEQÜENCIAL
    // =================================================================================
    private void inicialitzarPanelRespondreSequencial() {
        panelRespondreSeq = new JPanel(new BorderLayout());
        panelRespondreSeq.setBackground(Color.WHITE);
        panelRespondreSeq.setBorder(new EmptyBorder(20, 50, 20, 50));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        lblProgresSeq = new JLabel("Pregunta X de Y", SwingConstants.CENTER);
        lblProgresSeq.setForeground(Color.GRAY);
        lblEnunciatSeq = new JLabel("...", SwingConstants.CENTER);
        lblEnunciatSeq.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblEnunciatSeq.setBorder(new EmptyBorder(10, 0, 20, 0));
        header.add(lblProgresSeq, BorderLayout.NORTH);
        header.add(lblEnunciatSeq, BorderLayout.CENTER);
        panelRespondreSeq.add(header, BorderLayout.NORTH);

        // Input
        panelInputSeq = new JPanel();
        panelInputSeq.setLayout(new BoxLayout(panelInputSeq, BoxLayout.Y_AXIS));
        panelInputSeq.setBackground(Color.WHITE);
        panelRespondreSeq.add(new JScrollPane(panelInputSeq), BorderLayout.CENTER);

        // Nav
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        navPanel.setOpaque(false);
        btnAnteriorSeq = new RoundJButtonRed("Anterior", new Dimension(150, 45));
        btnSeguentSeq = new RoundJButton("Següent", new Dimension(150, 45));

        btnAnteriorSeq.addActionListener(e -> navegarPregunta(-1));
        btnSeguentSeq.addActionListener(e -> navegarPregunta(1));

        navPanel.add(btnAnteriorSeq);
        navPanel.add(btnSeguentSeq);
        panelRespondreSeq.add(navPanel, BorderLayout.SOUTH);
    }

    private void prepararRespondreEnquesta(EnquestaDTO enquesta) {
        this.idEnquestaSeleccionada = enquesta.getId();
        this.nomEnquestaSeleccionada = enquesta.getNom();
        this.modeActual = ModeOperacio.RESPONDRE;

        // Obtenim les preguntes
        List<PreguntaDTO> preguntesTmp = ctrlVista.obtenirPreguntesEnquesta(idEnquestaSeleccionada);

        if (preguntesTmp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aquesta enquesta no té preguntes.", "Informació", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // VALIDACIÓ: Comprovem si alguna pregunta ja té resposta
        for (PreguntaDTO p : preguntesTmp) {
            if (p.getRespostaUsuari() != null && !p.getRespostaUsuari().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ja s'ha respost l'enquesta prèviament", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Aturem l'execució, no deixem respondre
            }
        }

        // Si tot és correcte, procedim
        this.preguntesSessio = preguntesTmp;
        this.indexPreguntaActual = 0;

        lblTitol.setText("Respondre: " + nomEnquestaSeleccionada);
        cargarPreguntaSequencial();
        cardLayout.show(panelContenidor, CARD_RESPONDRE_SEQ);
    }

    private void cargarPreguntaSequencial() {
        PreguntaDTO p = preguntesSessio.get(indexPreguntaActual);
        lblProgresSeq.setText("Pregunta " + (indexPreguntaActual + 1) + " de " + preguntesSessio.size());
        lblEnunciatSeq.setText("<html><center>" + p.getQuestion() + "</center></html>");
        generarComponentsInput(panelInputSeq, p);

        btnAnteriorSeq.setEnabled(indexPreguntaActual > 0);
        btnSeguentSeq.setText(indexPreguntaActual == preguntesSessio.size() - 1 ? "Finalitzar" : "Següent");
    }

    private void navegarPregunta(int direccio) {
        String resp = llegirInputDinamic();
        PreguntaDTO pActual = preguntesSessio.get(indexPreguntaActual);

        // --- VALIDACIONS (només si anem endavant) ---
        if (direccio > 0) {
            // 1. Validació Obligatorietat
            if (pActual.isObligatoria() && resp.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Aquesta pregunta és obligatòria.", "Alerta", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2. Validació Format Numèric
            if (!resp.isEmpty() && pActual.getTipus().equalsIgnoreCase("NUMERIC")) {
                try {
                    Double.parseDouble(resp);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "La resposta ha de ser un valor numèric (ex: 5 o 5.5).", "Format Incorrecte", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            }
        }

        pActual.setRespostaUsuari(resp);

        if (direccio > 0 && indexPreguntaActual == preguntesSessio.size() - 1) {
            finalitzarEnquesta();
        } else {
            indexPreguntaActual += direccio;
            cargarPreguntaSequencial();
        }
    }

    private void finalitzarEnquesta() {
        try {
            ctrlVista.guardarRespostesEnquesta(idEnquestaSeleccionada, preguntesSessio);
            JOptionPane.showMessageDialog(this, "Respostes guardades correctament!");
            activarModeLlista();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en guardar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // =================================================================================
    // 3. SELECCIÓ PREGUNTA (MODIFICAR / ESBORRAR)
    // =================================================================================
    private void inicialitzarPanelSeleccioPregunta() {
        panelSeleccioPregunta = new JPanel(new BorderLayout());
        panelSeleccioPregunta.setBackground(Color.WHITE);
        panelSeleccioPregunta.setBorder(new EmptyBorder(15, 15, 15, 15));

        lblSubtitolPregunta = new JLabel("...", SwingConstants.CENTER);
        lblSubtitolPregunta.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblSubtitolPregunta.setForeground(new Color(230, 126, 34));
        panelSeleccioPregunta.add(lblSubtitolPregunta, BorderLayout.NORTH);

        panelLlistaPreguntesItems = new JPanel();
        panelLlistaPreguntesItems.setLayout(new BoxLayout(panelLlistaPreguntesItems, BoxLayout.Y_AXIS));
        panelLlistaPreguntesItems.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(panelLlistaPreguntesItems);
        scroll.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        panelSeleccioPregunta.add(scroll, BorderLayout.CENTER);
    }

    private void prepararSeleccioPregunta(EnquestaDTO enquesta, ModeOperacio mode) {
        this.idEnquestaSeleccionada = enquesta.getId();
        this.nomEnquestaSeleccionada = enquesta.getNom();
        this.modeActual = mode;

        String accio = (mode == ModeOperacio.MODIFICAR) ? "Modificar" : "Esborrar";
        lblTitol.setText(accio + " Respostes: " + nomEnquestaSeleccionada);
        lblSubtitolPregunta.setText("Selecciona la pregunta");

        List<PreguntaDTO> preguntes = ctrlVista.obtenirPreguntesEnquesta(idEnquestaSeleccionada);
        panelLlistaPreguntesItems.removeAll();

        boolean hiHaItemsVisibles = false;

        if (preguntes == null || preguntes.isEmpty()) {
            panelLlistaPreguntesItems.add(new JLabel("Aquesta enquesta no té preguntes."));
        } else {
            for (PreguntaDTO p : preguntes) {
                // FILTRE: Si estem en mode ESBORRAR, amaguem les que no tenen resposta
                if (mode == ModeOperacio.ESBORRAR) {
                    boolean teResposta = (p.getRespostaUsuari() != null && !p.getRespostaUsuari().isEmpty());
                    if (!teResposta) continue; // Saltem aquesta pregunta
                }

                crearItemPregunta(p);
                hiHaItemsVisibles = true;
            }

            // Si després de filtrar no queda res (per esborrar)
            if (!hiHaItemsVisibles && mode == ModeOperacio.ESBORRAR) {
                JLabel lblNoRespostes = new JLabel("No hi ha cap resposta registrada per esborrar.", SwingConstants.CENTER);
                lblNoRespostes.setFont(new Font("SansSerif", Font.ITALIC, 16));
                lblNoRespostes.setForeground(Color.GRAY);
                JPanel wrapper = new JPanel(new GridBagLayout());
                wrapper.setBackground(Color.WHITE);
                wrapper.add(lblNoRespostes);
                panelLlistaPreguntesItems.add(wrapper);
            }
        }
        panelLlistaPreguntesItems.add(Box.createVerticalGlue());
        panelLlistaPreguntesItems.revalidate();
        panelLlistaPreguntesItems.repaint();

        cardLayout.show(panelContenidor, CARD_SELECCIO_PREGUNTA);
    }

    private void crearItemPregunta(PreguntaDTO p) {
        JPanel panelItem = new JPanel(new BorderLayout(15, 0));
        panelItem.setOpaque(false);
        panelItem.setMaximumSize(new Dimension(900, 100));
        panelItem.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0), BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1)));

        StringBuilder sb = new StringBuilder("<html><b>").append(p.getQuestion()).append("</b>");
        if (p.getRespostaUsuari() != null && !p.getRespostaUsuari().isEmpty()) {
            sb.append("<br><span style='color:#2ecc71'>Resposta: ").append(p.getRespostaUsuari()).append("</span>");
        } else {
            sb.append("<br><span style='color:gray'>(Sense resposta)</span>");
        }
        sb.append("</html>");

        JLabel lbl = new JLabel(sb.toString());
        lbl.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelItem.add(lbl, BorderLayout.CENTER);

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setOpaque(false);

        if (modeActual == ModeOperacio.MODIFICAR) {
            RoundJButton btnMod = new RoundJButton("Modificar", new Dimension(100, 35));
            btnMod.addActionListener(e -> prepararEdicioModificar(p));
            btnWrapper.add(btnMod);
        } else if (modeActual == ModeOperacio.ESBORRAR) {
            RoundJButtonRed btnDel = new RoundJButtonRed("Esborrar", new Dimension(100, 35));
            btnDel.addActionListener(e -> accioEsborrarResposta(p));
            btnWrapper.add(btnDel);
        }

        panelItem.add(btnWrapper, BorderLayout.EAST);
        panelLlistaPreguntesItems.add(panelItem);
    }

    // =================================================================================
    // 4. EDICIÓ PUNTUAL (MODIFICAR)
    // =================================================================================
    private void inicialitzarPanelEdicioModificar() {
        panelEdicioModificar = new JPanel(new BorderLayout());
        panelEdicioModificar.setBackground(Color.WHITE);
        panelEdicioModificar.setBorder(new EmptyBorder(20, 50, 20, 50));

        lblEnunciatModificar = new JLabel("", SwingConstants.CENTER);
        lblEnunciatModificar.setFont(new Font("SansSerif", Font.BOLD, 20));
        panelEdicioModificar.add(lblEnunciatModificar, BorderLayout.NORTH);

        panelInputModificar = new JPanel(); // Contenidor dinàmic
        panelInputModificar.setLayout(new BoxLayout(panelInputModificar, BoxLayout.Y_AXIS));
        panelInputModificar.setBackground(Color.WHITE);
        panelEdicioModificar.add(new JScrollPane(panelInputModificar), BorderLayout.CENTER);

        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        RoundJButton btnGuardar = new RoundJButton("Guardar Canvis", new Dimension(200, 45));
        btnGuardar.addActionListener(e -> accioGuardarModificacio());
        panelSud.add(btnGuardar);
        panelEdicioModificar.add(panelSud, BorderLayout.SOUTH);
    }

    private void prepararEdicioModificar(PreguntaDTO p) {
        this.preguntaEnEdicio = p;
        lblEnunciatModificar.setText(p.getQuestion());
        generarComponentsInput(panelInputModificar, p);
        cardLayout.show(panelContenidor, CARD_EDICIO_MODIFICAR);
    }

    private void accioGuardarModificacio() {
        String resp = llegirInputDinamic();
        if (preguntaEnEdicio.isObligatoria() && resp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aquesta pregunta és obligatòria.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            ctrlVista.guardarModificacioResposta(idEnquestaSeleccionada, preguntaEnEdicio.getIdPregunta(), resp);
            JOptionPane.showMessageDialog(this, "Modificat correctament.");
            // Recarregar llista per veure canvis
            prepararSeleccioPregunta(new EnquestaDTO(idEnquestaSeleccionada, nomEnquestaSeleccionada, ""), ModeOperacio.MODIFICAR);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void accioEsborrarResposta(PreguntaDTO p) {
        if (JOptionPane.showConfirmDialog(this, "Segur que vols esborrar la resposta?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                ctrlVista.esborrarResposta(idEnquestaSeleccionada, p.getIdPregunta());
                // Recarregar
                prepararSeleccioPregunta(new EnquestaDTO(idEnquestaSeleccionada, nomEnquestaSeleccionada, ""), ModeOperacio.ESBORRAR);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }

    // =================================================================================
    // 5. IMPORTAR
    // =================================================================================
    private void inicialitzarPanelImport() {
        panelImport = new JPanel(new BorderLayout());
        panelImport.setBackground(new Color(240, 245, 250)); // Fons suau
        panelImport.setBorder(new EmptyBorder(25, 25, 25, 25));

        // --- NORD: TÍTOLS ---
        JLabel lblTitolImp = new JLabel("Importar Fitxer de Respostes", SwingConstants.CENTER);
        lblTitolImp.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitolImp.setForeground(new Color(46, 204, 113)); // Verd (Acció constructiva)
        lblTitolImp.setBorder(new EmptyBorder(0, 0, 10, 0));

        lblSubtitolImport = new JLabel("Enquesta: ...", SwingConstants.CENTER);
        lblSubtitolImport.setFont(new Font("SansSerif", Font.ITALIC, 18));
        lblSubtitolImport.setForeground(new Color(52, 152, 219));

        JPanel panelCapcalera = new JPanel(new BorderLayout());
        panelCapcalera.setOpaque(false);
        panelCapcalera.add(lblTitolImp, BorderLayout.NORTH);
        panelCapcalera.add(lblSubtitolImport, BorderLayout.CENTER);
        panelImport.add(panelCapcalera, BorderLayout.NORTH);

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
        btnTriarFitxer.addActionListener(e -> obrirFileChooserImport());
        panelCentral.add(btnTriarFitxer, gbc);

        // Label per mostrar el nom del fitxer
        gbc.gridy++;
        lblFitxerImport = new JLabel("Cap fitxer seleccionat");
        lblFitxerImport.setFont(new Font("Monospaced", Font.BOLD, 14));
        lblFitxerImport.setForeground(Color.GRAY);
        panelCentral.add(lblFitxerImport, gbc);

        panelImport.add(panelCentral, BorderLayout.CENTER);

        // --- SUD: BOTONS D'ACCIÓ ---
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        panelBtns.setOpaque(false);

        // Botó Importar (Inicialment desactivat)
        btnConfirmarImport = new RoundJButton("Importar Dades", new Dimension(200, 45));
        btnConfirmarImport.setEnabled(false); // Desactivat fins que es triï fitxer
        btnConfirmarImport.addActionListener(e -> executarImport());

        panelBtns.add(btnConfirmarImport);

        panelImport.add(panelBtns, BorderLayout.SOUTH);
    }

    private void prepararPantallaImport(EnquestaDTO enquesta) {
        this.idEnquestaSeleccionada = enquesta.getId();
        this.nomEnquestaSeleccionada = enquesta.getNom();
        this.modeActual = ModeOperacio.IMPORTAR;

        lblTitol.setText("Importar Respostes");
        lblSubtitolImport.setText("Destí: " + nomEnquestaSeleccionada);

        // Reset dades pantalla
        fitxerSeleccionatImport = null;
        lblFitxerImport.setText("Cap fitxer seleccionat");
        lblFitxerImport.setForeground(Color.GRAY);
        btnConfirmarImport.setEnabled(false);

        cardLayout.show(panelContenidor, CARD_IMPORT);
    }

    private void obrirFileChooserImport() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Fitxers de text (*.txt)", "txt"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            fitxerSeleccionatImport = fc.getSelectedFile();
            lblFitxerImport.setText(fitxerSeleccionatImport.getName());
            lblFitxerImport.setForeground(new Color(46, 204, 113)); // Verd
            btnConfirmarImport.setEnabled(true);
        }
    }

    private void executarImport() {
        try {
            // Comprovació d'extensió (NOVA MODIFICACIÓ)
            if (fitxerSeleccionatImport != null && !fitxerSeleccionatImport.getName().toLowerCase().endsWith(".txt")) {
                throw new Exception("El fitxer seleccionat no és un fitxer de text (.txt).");
            }

            ctrlVista.importarRespostes(idEnquestaSeleccionada, fitxerSeleccionatImport);
            JOptionPane.showMessageDialog(this, "Importació correcta.");
            activarModeLlista();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "FORMAT: idPregunta1/_/resposta1/_/idPregunta2/_/resposta2/_/idPregunta3/_/resposta3... \nError: " + e.getMessage());
        }
    }

    // =================================================================================
    // 6. EXPORTAR
    // =================================================================================
    private void inicialitzarPanelExport() {
        panelExport = new JPanel(new BorderLayout());
        panelExport.setBackground(new Color(240, 245, 250)); // Fons suau
        panelExport.setBorder(new EmptyBorder(25, 25, 25, 25));

        // --- NORD: TÍTOLS ---
        JLabel lblTitolExp = new JLabel("Configuració de l'Exportació", SwingConstants.CENTER);
        lblTitolExp.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitolExp.setForeground(new Color(230, 126, 34)); // Taronja
        lblTitolExp.setBorder(new EmptyBorder(0, 0, 10, 0));

        lblSubtitolExport = new JLabel("Enquesta: ...", SwingConstants.CENTER);
        lblSubtitolExport.setFont(new Font("SansSerif", Font.ITALIC, 18));
        lblSubtitolExport.setForeground(new Color(52, 152, 219));

        JPanel panelCapcalera = new JPanel(new BorderLayout());
        panelCapcalera.setOpaque(false);
        panelCapcalera.add(lblTitolExp, BorderLayout.NORTH);
        panelCapcalera.add(lblSubtitolExport, BorderLayout.CENTER);
        panelExport.add(panelCapcalera, BorderLayout.NORTH);

        // --- CENTRE: FORMULARI ---
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // 1. Nom Fitxer
        JLabel lblNom = new JLabel("Nom del fitxer de sortida (sense extensió):");
        lblNom.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelCentral.add(lblNom, gbc);

        gbc.gridy++;
        txtNomFitxerExport = new JTextField(20);
        txtNomFitxerExport.setFont(new Font("SansSerif", Font.PLAIN, 14));
        // Validació per habilitar botó
        txtNomFitxerExport.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { validarFormulariExport(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { validarFormulariExport(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { validarFormulariExport(); }
        });
        panelCentral.add(txtNomFitxerExport, gbc);

        gbc.gridy++;
        panelCentral.add(Box.createVerticalStrut(20), gbc);

        // 2. Carpeta
        gbc.gridy++;
        JLabel lblDir = new JLabel("Carpeta de destí:");
        lblDir.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelCentral.add(lblDir, gbc);

        gbc.gridy++;
        JPanel panelPath = new JPanel(new BorderLayout(10, 0));
        panelPath.setOpaque(false);

        lblDirectoriExport = new JLabel("Cap carpeta seleccionada");
        lblDirectoriExport.setFont(new Font("Monospaced", Font.PLAIN, 13));
        lblDirectoriExport.setForeground(Color.GRAY);
        lblDirectoriExport.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        lblDirectoriExport.setPreferredSize(new Dimension(300, 35));

        RoundJButton btnTriar = new RoundJButton("Triar Carpeta...", new Dimension(150, 35));
        btnTriar.addActionListener(e -> obrirDirChooserExport());

        panelPath.add(lblDirectoriExport, BorderLayout.CENTER);
        panelPath.add(btnTriar, BorderLayout.EAST);

        panelCentral.add(panelPath, gbc);

        panelExport.add(panelCentral, BorderLayout.CENTER);

        // --- SUD: BOTONS ACCIÓ ---
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        panelBtns.setOpaque(false);

        btnConfirmarExport = new RoundJButton("Exportar Dades", new Dimension(200, 45));
        btnConfirmarExport.setEnabled(false);
        btnConfirmarExport.addActionListener(e -> executarExport());

        panelBtns.add(btnConfirmarExport);
        panelExport.add(panelBtns, BorderLayout.SOUTH);
    }

    private void prepararPantallaExport(EnquestaDTO enquesta) {
        this.idEnquestaSeleccionada = enquesta.getId();
        this.nomEnquestaSeleccionada = enquesta.getNom();
        this.modeActual = ModeOperacio.EXPORTAR;

        lblTitol.setText("Exportar Respostes");
        lblSubtitolExport.setText("Origen: " + nomEnquestaSeleccionada);
        txtNomFitxerExport.setText("respostes_" + nomEnquestaSeleccionada.replaceAll("\\s+", "_"));
        directoriSeleccionatExport = null;
        lblDirectoriExport.setText("Cap carpeta seleccionada");
        lblDirectoriExport.setForeground(Color.GRAY);
        btnConfirmarExport.setEnabled(false);

        cardLayout.show(panelContenidor, CARD_EXPORT);
    }

    private void obrirDirChooserExport() {
        JFileChooser fc = new JFileChooser();
        fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            directoriSeleccionatExport = fc.getSelectedFile();
            lblDirectoriExport.setText(directoriSeleccionatExport.getAbsolutePath());
            lblDirectoriExport.setForeground(new Color(44, 62, 80));
            validarFormulariExport();
        }
    }

    private void validarFormulariExport() {
        boolean hasName = !txtNomFitxerExport.getText().trim().isEmpty();
        boolean hasDir = directoriSeleccionatExport != null;
        btnConfirmarExport.setEnabled(hasName && hasDir);
    }

    private void executarExport() {
        if (directoriSeleccionatExport == null || txtNomFitxerExport.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Falten dades.");
            return;
        }
        try {
            ctrlVista.exportarRespostes(idEnquestaSeleccionada, directoriSeleccionatExport.getAbsolutePath(), txtNomFitxerExport.getText());
            JOptionPane.showMessageDialog(this, "Exportació correcta.");
            activarModeLlista();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // =================================================================================
    // HELPERS INPUT DINÀMIC
    // =================================================================================
    private void generarComponentsInput(JPanel container, PreguntaDTO p) {
        container.removeAll();
        inputAreaText = null; inputCampText = null; inputGrupRadios = null; inputLlistaChecks = null;

        String tipus = p.getTipus().toUpperCase();
        String valorActual = (p.getRespostaUsuari() != null) ? p.getRespostaUsuari() : "";

        if (tipus.equals("TEXT")) {
            inputAreaText = new JTextArea(8, 40);
            inputAreaText.setText(valorActual);
            inputAreaText.setLineWrap(true);
            container.add(new JScrollPane(inputAreaText));
        } else if (tipus.equals("NUMERIC")) {
            inputCampText = new JTextField(20);
            inputCampText.setText(valorActual);
            container.add(inputCampText);
        } else if (tipus.equals("ORDENADA") || tipus.equals("NOORDENADAUNICA")) {
            inputGrupRadios = new ButtonGroup();
            if (p.getOpcions() != null) {
                for (int i = 0; i < p.getOpcions().size(); i++) {
                    String opcio = p.getOpcions().get(i);
                    JRadioButton rb = new JRadioButton(opcio);

                    if (opcio.equals(valorActual)) rb.setSelected(true);
                    if (String.valueOf(i + 1).equals(valorActual)) rb.setSelected(true);

                    inputGrupRadios.add(rb);
                    container.add(rb);
                }
            }
        } else if (tipus.equals("NOORDENADAMULTIPLE")) {
            inputLlistaChecks = new ArrayList<>();
            List<String> respostes = Arrays.asList(valorActual.split("&"));
            if (p.getOpcions() != null) {
                for (String opcio : p.getOpcions()) {
                    JCheckBox cb = new JCheckBox(opcio);
                    if (respostes.contains(opcio)) cb.setSelected(true);
                    inputLlistaChecks.add(cb);
                    container.add(cb);
                }
            }
        }
        container.revalidate();
        container.repaint();
    }

    private String llegirInputDinamic() {
        if (inputAreaText != null) return inputAreaText.getText().trim();
        if (inputCampText != null) return inputCampText.getText().trim();
        if (inputGrupRadios != null) {
            Enumeration<AbstractButton> btns = inputGrupRadios.getElements();
            int idx = 1;
            while (btns.hasMoreElements()) {
                AbstractButton btn = btns.nextElement();
                if (btn.isSelected()) {
                    PreguntaDTO pActual = (modeActual == ModeOperacio.RESPONDRE)
                            ? preguntesSessio.get(indexPreguntaActual)
                            : preguntaEnEdicio;

                    if (pActual != null && pActual.getTipus().equalsIgnoreCase("ORDENADA")) return String.valueOf(idx);
                    return btn.getText();
                }
                idx++;
            }
        }
        if (inputLlistaChecks != null) {
            List<String> sels = new ArrayList<>();
            for (JCheckBox cb : inputLlistaChecks) {
                if (cb.isSelected()) sels.add(cb.getText());
            }
            return String.join("&", sels);
        }
        return "";
    }

    public void ferVisible() {
        activarModeLlista();
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
    }
}