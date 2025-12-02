package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import dto.EnquestaDTO;
import dto.PreguntaDTO;
import presentacio.Controladors.CtrlVistaModificarResposta;

public class VistaModificarResposta extends JFrame {

    private final CtrlVistaModificarResposta ctrlVista;

    // Gestor de pantalles (CardLayout)
    private CardLayout cardLayout;
    private JPanel panelContenidor;

    // --- PANELL 1: SELECCIÓ ENQUESTA ---
    private JPanel panelSeleccioEnquesta;
    private JPanel panelLlistaEnquestesItems;
    private final RoundJButtonRed btnTornarMenu = new RoundJButtonRed("Tornar al Menú", new Dimension(250, 40));

    // --- PANELL 2: SELECCIÓ PREGUNTA ---
    private JPanel panelSeleccioPregunta;
    private JPanel panelLlistaPreguntesItems;
    private JLabel lblSubtitolEnquesta;
    private final RoundJButtonRed btnTornarAEnquestes = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    // --- PANELL 3: EDITAR RESPOSTA (DINÀMIC) ---
    private JPanel panelEdicio;
    private JLabel lblEnunciatPregunta;
    private JLabel lblTipusPregunta;
    private JPanel panelInputDinamic; // Aquí posarem els components (Text, Radios, Checkbox...)
    private RoundJButton btnGuardarResposta;
    private final RoundJButtonRed btnCancelEdicio = new RoundJButtonRed("Cancel·lar", new Dimension(150, 45));

    // ESTAT ACTUAL
    private int idEnquestaActual = -1;
    private PreguntaDTO preguntaActual = null;

    // REFERÈNCIES ALS INPUTS DINÀMICS (Per poder llegir el valor després)
    private JTextArea inputAreaText; // Per Text
    private JTextField inputCampText; // Per Numèric
    private ButtonGroup inputGrupRadios; // Per Unica/Ordenada
    private List<JCheckBox> inputLlistaChecks; // Per Multiple

    // Constants per a les Cartes
    private static final String CARD_ENQUESTA = "ENQUESTA";
    private static final String CARD_PREGUNTA = "PREGUNTA";
    private static final String CARD_EDICIO = "EDICIO";

    public VistaModificarResposta(CtrlVistaModificarResposta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Modificar Respostes");
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicialitzarComponents();

        setPreferredSize(new Dimension(950, 700));
        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        cardLayout = new CardLayout();
        panelContenidor = new JPanel(cardLayout);

        inicialitzarPanelSeleccioEnquesta();
        inicialitzarPanelSeleccioPregunta();
        inicialitzarPanelEdicio();

        panelContenidor.add(panelSeleccioEnquesta, CARD_ENQUESTA);
        panelContenidor.add(panelSeleccioPregunta, CARD_PREGUNTA);
        panelContenidor.add(panelEdicio, CARD_EDICIO);

        this.setContentPane(panelContenidor);
    }

    // =================================================================================
    // PANTALLA 1: SELECCIÓ ENQUESTA
    // =================================================================================
    private void inicialitzarPanelSeleccioEnquesta() {
        panelSeleccioEnquesta = new JPanel(new BorderLayout());
        panelSeleccioEnquesta.setBackground(new Color(240, 245, 250));
        panelSeleccioEnquesta.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel lblTitol = new JLabel("Selecciona Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelSeleccioEnquesta.add(lblTitol, BorderLayout.NORTH);

        panelLlistaEnquestesItems = new JPanel();
        panelLlistaEnquestesItems.setLayout(new BoxLayout(panelLlistaEnquestesItems, BoxLayout.Y_AXIS));
        panelLlistaEnquestesItems.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(panelLlistaEnquestesItems);
        scroll.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        panelSeleccioEnquesta.add(scroll, BorderLayout.CENTER);

        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        btnTornarMenu.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
        panelSud.add(btnTornarMenu);
        panelSeleccioEnquesta.add(panelSud, BorderLayout.SOUTH);
    }

    // =================================================================================
    // PANTALLA 2: SELECCIÓ PREGUNTA
    // =================================================================================
    private void inicialitzarPanelSeleccioPregunta() {
        panelSeleccioPregunta = new JPanel(new BorderLayout());
        panelSeleccioPregunta.setBackground(new Color(240, 245, 250));
        panelSeleccioPregunta.setBorder(new EmptyBorder(25, 25, 25, 25));

        // Capçalera
        JLabel lblTitol = new JLabel("Selecciona la Pregunta a Modificar", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(230, 126, 34)); // Taronja

        lblSubtitolEnquesta = new JLabel("Enquesta: ...", SwingConstants.CENTER);
        lblSubtitolEnquesta.setFont(new Font("SansSerif", Font.ITALIC, 18));
        lblSubtitolEnquesta.setForeground(new Color(52, 152, 219));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(lblTitol, BorderLayout.NORTH);
        header.add(lblSubtitolEnquesta, BorderLayout.CENTER);
        panelSeleccioPregunta.add(header, BorderLayout.NORTH);

        // Llista
        panelLlistaPreguntesItems = new JPanel();
        panelLlistaPreguntesItems.setLayout(new BoxLayout(panelLlistaPreguntesItems, BoxLayout.Y_AXIS));
        panelLlistaPreguntesItems.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(panelLlistaPreguntesItems);
        scroll.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        panelSeleccioPregunta.add(scroll, BorderLayout.CENTER);

        // Sud
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        btnTornarAEnquestes.addActionListener(e -> mostrarPantallaSeleccioEnquesta());
        panelSud.add(btnTornarAEnquestes);
        panelSeleccioPregunta.add(panelSud, BorderLayout.SOUTH);
    }

    // =================================================================================
    // PANTALLA 3: EDICIÓ DE RESPOSTA (DINÀMICA)
    // =================================================================================
    private void inicialitzarPanelEdicio() {
        panelEdicio = new JPanel(new BorderLayout());
        panelEdicio.setBackground(new Color(240, 245, 250));
        panelEdicio.setBorder(new EmptyBorder(25, 25, 25, 25));

        // --- NORD: INFO PREGUNTA ---
        JPanel panelInfo = new JPanel(new BorderLayout());
        panelInfo.setOpaque(false);

        lblEnunciatPregunta = new JLabel("Enunciat...", SwingConstants.CENTER);
        lblEnunciatPregunta.setFont(new Font("SansSerif", Font.BOLD, 22));

        lblTipusPregunta = new JLabel("Tipus: ...", SwingConstants.CENTER);
        lblTipusPregunta.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblTipusPregunta.setForeground(Color.GRAY);

        panelInfo.add(lblEnunciatPregunta, BorderLayout.NORTH);
        panelInfo.add(lblTipusPregunta, BorderLayout.SOUTH);
        panelEdicio.add(panelInfo, BorderLayout.NORTH);

        // --- CENTRE: INPUT DINÀMIC ---
        // Aquest panell s'omplirà segons el tipus de pregunta
        panelInputDinamic = new JPanel();
        panelInputDinamic.setLayout(new BoxLayout(panelInputDinamic, BoxLayout.Y_AXIS));
        panelInputDinamic.setBackground(Color.WHITE);
        panelInputDinamic.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(20, 50, 20, 50),
                BorderFactory.createLineBorder(Color.LIGHT_GRAY)
        ));

        // Posem un ScrollPane per si hi ha moltes opcions
        JScrollPane scrollInput = new JScrollPane(panelInputDinamic);
        scrollInput.setBorder(null);
        panelEdicio.add(scrollInput, BorderLayout.CENTER);


        // --- SUD: BOTONS GUARDAR/CANCELAR ---
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        panelSud.setOpaque(false);

        btnGuardarResposta = new RoundJButton("Guardar Canvis", new Dimension(200, 45));

        btnCancelEdicio.addActionListener(e -> cardLayout.show(panelContenidor, CARD_PREGUNTA));
        btnGuardarResposta.addActionListener(e -> accioGuardarResposta());

        panelSud.add(btnCancelEdicio);
        panelSud.add(btnGuardarResposta);
        panelEdicio.add(panelSud, BorderLayout.SOUTH);
    }

    // =================================================================================
    // NAVEGACIÓ I CÀRREGA DE DADES
    // =================================================================================

    public void ferVisible() {
        mostrarPantallaSeleccioEnquesta();
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
    }

    private void mostrarPantallaSeleccioEnquesta() {
        carregarLlistaEnquestes();
        cardLayout.show(panelContenidor, CARD_ENQUESTA);
    }

    // Cridat quan seleccionem una enquesta
    public void mostrarPantallaSeleccioPregunta(int idEnquesta, String nomEnquesta, List<PreguntaDTO> preguntes) {
        this.idEnquestaActual = idEnquesta;
        this.lblSubtitolEnquesta.setText("Enquesta: " + nomEnquesta);

        carregarLlistaPreguntes(preguntes);
        cardLayout.show(panelContenidor, CARD_PREGUNTA);
    }

    // Cridat quan seleccionem una pregunta per modificar
    private void prepararPantallaEdicio(PreguntaDTO pregunta) {
        this.preguntaActual = pregunta;

        // 1. Configurem textos
        lblEnunciatPregunta.setText("<html><div style='text-align: center; width: 600px;'>" + pregunta.getQuestion() + "</div></html>");
        lblTipusPregunta.setText("Tipus: " + pregunta.getTipus() + (pregunta.isObligatoria() ? " (Obligatòria)" : " (Opcional)"));

        // 2. Generem els inputs segons el tipus
        generarComponentsInput(pregunta);

        // 3. Mostrem pantalla
        cardLayout.show(panelContenidor, CARD_EDICIO);
    }

    // =================================================================================
    // GENERACIÓ DINÀMICA D'INPUTS (CORE LOGIC)
    // =================================================================================

    private void generarComponentsInput(PreguntaDTO p) {
        panelInputDinamic.removeAll();

        // Resetegem referències
        inputAreaText = null;
        inputCampText = null;
        inputGrupRadios = null;
        inputLlistaChecks = null;

        String tipus = p.getTipus().toUpperCase();
        String respostaAntiga = (p.getRespostaUsuari() != null) ? p.getRespostaUsuari() : "";

        // Cas 1: Text Lliure
        if (tipus.equals("TEXT")) {
            inputAreaText = new JTextArea(10, 40);
            inputAreaText.setText(respostaAntiga);
            inputAreaText.setLineWrap(true);
            inputAreaText.setWrapStyleWord(true);
            inputAreaText.setFont(new Font("SansSerif", Font.PLAIN, 14));

            panelInputDinamic.add(new JScrollPane(inputAreaText));
        }
        // Cas 2: Numèric
        else if (tipus.equals("NUMERIC")) {
            JPanel panelWrapper = new JPanel(); // Per centrar i que no s'estiri
            panelWrapper.setOpaque(false);
            panelWrapper.setLayout(new BoxLayout(panelWrapper, BoxLayout.Y_AXIS));

            inputCampText = new JTextField(20);
            inputCampText.setText(respostaAntiga);
            inputCampText.setFont(new Font("SansSerif", Font.PLAIN, 16));
            inputCampText.setMaximumSize(new Dimension(300, 40));

            JLabel lblHelp = new JLabel("(Introdueix un valor numèric)");
            lblHelp.setAlignmentX(Component.CENTER_ALIGNMENT);

            panelWrapper.add(Box.createVerticalStrut(50));
            panelWrapper.add(inputCampText);
            panelWrapper.add(Box.createVerticalStrut(10));
            panelWrapper.add(lblHelp);

            panelInputDinamic.add(panelWrapper);
        }
        // Cas 3: Selecció Única (Ordenada o NoOrdenadaUnica)
        else if (tipus.equals("ORDENADA") || tipus.equals("NOORDENADAUNICA")) {
            inputGrupRadios = new ButtonGroup();

            if (p.getOpcions() != null) {
                // Iterem amb índex per gestionar ORDENADA correctament
                for (int i = 0; i < p.getOpcions().size(); i++) {
                    String opcioText = p.getOpcions().get(i);
                    JRadioButton rb = new JRadioButton(opcioText);
                    rb.setFont(new Font("SansSerif", Font.PLAIN, 15));
                    rb.setBackground(Color.WHITE);
                    rb.setAlignmentX(Component.LEFT_ALIGNMENT);

                    // PRE-SELECCIÓ LÒGICA:
                    if (tipus.equals("ORDENADA")) {
                        // Si és ordenada, 'respostaAntiga' conté un número (índex 1..N) en format String
                        // Comprovem si coincideix amb (i + 1)
                        if (opcioText.equals(respostaAntiga)) {
                            rb.setSelected(true);
                        }
                    } else {
                        // Si no és ordenada, 'respostaAntiga' és el text de l'opció
                        if (opcioText.equals(respostaAntiga)) {
                            rb.setSelected(true);
                        }
                    }

                    inputGrupRadios.add(rb);
                    panelInputDinamic.add(rb);
                    panelInputDinamic.add(Box.createVerticalStrut(5));
                }
            }
        }
        // Cas 4: Selecció Múltiple
        else if (tipus.equals("NOORDENADAMULTIPLE")) {
            inputLlistaChecks = new ArrayList<>();
            // Nota: Aquí fem split per coma o & per compatibilitat
            List<String> respostesPrevies = Arrays.asList(respostaAntiga.split("[,&]\\s*"));

            if (p.getOpcions() != null) {
                for (String opcio : p.getOpcions()) {
                    JCheckBox cb = new JCheckBox(opcio);
                    cb.setFont(new Font("SansSerif", Font.PLAIN, 15));
                    cb.setBackground(Color.WHITE);
                    cb.setAlignmentX(Component.LEFT_ALIGNMENT);

                    // Pre-selecció
                    if (respostesPrevies.contains(opcio)) {
                        cb.setSelected(true);
                    }

                    inputLlistaChecks.add(cb);
                    panelInputDinamic.add(cb);
                    panelInputDinamic.add(Box.createVerticalStrut(5));
                }
            }
        }

        panelInputDinamic.revalidate();
        panelInputDinamic.repaint();
    }

    private void accioGuardarResposta() {
        String novaResposta = "";

        // Recuperem el valor segons el tipus actiu
        if (inputAreaText != null) {
            novaResposta = inputAreaText.getText().trim();
        }
        else if (inputCampText != null) {
            novaResposta = inputCampText.getText().trim();
        }
        else if (inputGrupRadios != null) {
            // Iterem per trobar quin botó està seleccionat i el seu índex
            java.util.Enumeration<AbstractButton> buttons = inputGrupRadios.getElements();
            int index = 1;
            while (buttons.hasMoreElements()) {
                AbstractButton btn = buttons.nextElement();
                if (btn.isSelected()) {
                    if (preguntaActual.getTipus().equalsIgnoreCase("ORDENADA")) {
                        // Si és ordenada, guardem l'ÍNDEX (1, 2, 3...)
                        novaResposta = String.valueOf(index);
                    } else {
                        // Si no, guardem el TEXT de l'opció
                        novaResposta = btn.getText();
                    }
                    break;
                }
                index++;
            }
        }
        else if (inputLlistaChecks != null) {
            // Construïm un string separat per comes
            List<String> seleccionades = new ArrayList<>();
            for (JCheckBox cb : inputLlistaChecks) {
                if (cb.isSelected()) {
                    seleccionades.add(cb.getText());
                }
            }
            // Aquí es fa servir & perquè així estava al teu codi previ
            novaResposta = String.join("&", seleccionades);
        }

        // --- VALIDACIÓ PREGUNTA OBLIGATÒRIA ---
        if (preguntaActual.isObligatoria() && novaResposta.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Aquesta pregunta és obligatòria.\nHas d'introduir una resposta per poder guardar.",
                    "Falten dades",
                    JOptionPane.WARNING_MESSAGE);
            return; // Aturem l'execució
        } else if (novaResposta.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No has respost la pregunta.\nNo es modificarà la resposta, si vols borrar-la ves a: Esborrar Resposta",
                    "Resposta en blanc",
                    JOptionPane.WARNING_MESSAGE);
            return; // Aturem l'execució
        }

        // Enviem al controlador
        try {
            ctrlVista.guardarModificacioResposta(preguntaActual.getIdPregunta(), novaResposta);

            JOptionPane.showMessageDialog(this, "Resposta modificada correctament!", "Èxit", JOptionPane.INFORMATION_MESSAGE);

            // Tornem a la llista de preguntes (recarregant-la per veure el canvi)
            ctrlVista.enquestaSeleccionadaPulsat(idEnquestaActual, lblSubtitolEnquesta.getText().replace("Enquesta: ", ""));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // =================================================================================
    // HELPERS VISUALS (REUTILITZATS)
    // =================================================================================

    private void carregarLlistaEnquestes() {
        panelLlistaEnquestesItems.removeAll();
        List<EnquestaDTO> enquestes = ctrlVista.obtenirEnquestesPerSeleccio();

        for (EnquestaDTO e : enquestes) {
            JPanel p = crearItemEnquesta(e);
            panelLlistaEnquestesItems.add(p);
        }
        panelLlistaEnquestesItems.add(Box.createVerticalGlue());
        panelLlistaEnquestesItems.revalidate();
        panelLlistaEnquestesItems.repaint();
    }

    private void carregarLlistaPreguntes(List<PreguntaDTO> preguntes) {
        panelLlistaPreguntesItems.removeAll();

        if (preguntes == null || preguntes.isEmpty()) {
            panelLlistaPreguntesItems.add(new JLabel("No hi ha preguntes."));
        } else {
            for (PreguntaDTO p : preguntes) {
                JPanel pnl = crearItemPregunta(p);
                panelLlistaPreguntesItems.add(pnl);
            }
        }
        panelLlistaPreguntesItems.add(Box.createVerticalGlue());
        panelLlistaPreguntesItems.revalidate();
        panelLlistaPreguntesItems.repaint();
    }

    private JPanel crearItemEnquesta(EnquestaDTO enquesta) {
        JPanel panelItem = new JPanel(new BorderLayout(15, 0));
        panelItem.setOpaque(false);
        panelItem.setMaximumSize(new Dimension(800, 70));
        panelItem.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0), BorderFactory.createLineBorder(new Color(200, 200, 200), 1)));

        JLabel lblInfo = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblInfo.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelItem.add(lblInfo, BorderLayout.CENTER);

        RoundJButton btnSeleccionar = new RoundJButton("Modificar Respostes", new Dimension(170, 35));
        btnSeleccionar.addActionListener(e -> ctrlVista.enquestaSeleccionadaPulsat(enquesta.getId(), enquesta.getNom()));

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setOpaque(false);
        btnWrapper.add(btnSeleccionar);
        panelItem.add(btnWrapper, BorderLayout.EAST);
        return panelItem;
    }

    private JPanel crearItemPregunta(PreguntaDTO p) {
        JPanel panelItem = new JPanel(new BorderLayout(15, 0));
        panelItem.setOpaque(false);
        panelItem.setMaximumSize(new Dimension(800, 120));
        panelItem.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0), BorderFactory.createLineBorder(new Color(230, 126, 34), 1)));

        StringBuilder sb = new StringBuilder("<html><b>").append(p.getQuestion()).append("</b>");
        sb.append("<br><small>Tipus: ").append(p.getTipus()).append("</small>");

        // MOSTRAR RESPOSTA ACTUAL (VERD)
        if (p.getRespostaUsuari() != null && !p.getRespostaUsuari().isEmpty()) {

            // Però com que DTO només porta string, mostrem el que hi ha.
            sb.append("<br><span style='color:#2ecc71'><b>Resposta Actual: ")
                    .append(p.getRespostaUsuari()).append("</b></span>");
        } else {
            sb.append("<br><span style='color:gray'><i>(Sense resposta)</i></span>");
        }
        sb.append("</html>");

        JLabel lblInfo = new JLabel(sb.toString());
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblInfo.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelItem.add(lblInfo, BorderLayout.CENTER);

        RoundJButton btnModificar = new RoundJButton("Modificar", new Dimension(120, 35));
        btnModificar.addActionListener(e -> prepararPantallaEdicio(p));

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setOpaque(false);
        btnWrapper.add(btnModificar);
        panelItem.add(btnWrapper, BorderLayout.EAST);
        return panelItem;
    }
}