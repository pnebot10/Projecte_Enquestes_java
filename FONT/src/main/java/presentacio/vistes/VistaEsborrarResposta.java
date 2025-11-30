package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import dto.EnquestaDTO;
import dto.PreguntaDTO; // Assumim que necessites mostrar Preguntes o RespostesDTO
import presentacio.Controladors.CtrlVistaEsborrarResposta;

public class VistaEsborrarResposta extends JFrame {

    private final CtrlVistaEsborrarResposta ctrlVista;

    // Gestor de pantalles (CardLayout)
    private CardLayout cardLayout;
    private JPanel panelContenidor; // Panell principal que conté les "cartes"

    // --- COMPONENTS PANELL 1: SELECCIÓ ENQUESTA ---
    private JPanel panelSeleccioEnquesta;
    private JPanel panelLlistaEnquestesItems;
    private final RoundJButtonRed btnTornarMenu = new RoundJButtonRed("Tornar al Menú", new Dimension(250, 40));

    // --- COMPONENTS PANELL 2: LLISTA PREGUNTES/RESPOSTES ---
    private JPanel panelDetallEnquesta;
    private JPanel panelLlistaPreguntesItems;
    private JLabel lblSubtitolDetall; // Per canviar el nom de l'enquesta dinàmicament
    private final RoundJButtonRed btnTornarAEnquestes = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    // Constants per als noms de les "Cartes"
    private static final String CARD_SELECCIO = "SELECCIO";
    private static final String CARD_DETALL = "DETALL";

    public VistaEsborrarResposta(CtrlVistaEsborrarResposta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Gestió de Respostes");
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inicialitzarComponents();

        // Configuració final de la finestra
        setPreferredSize(new Dimension(900, 650));
        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        // 1. Configurem el Layout Principal com a CardLayout
        cardLayout = new CardLayout();
        panelContenidor = new JPanel(cardLayout);

        // 2. Inicialitzem els dos panells (les dues pantalles)
        inicialitzarPanelSeleccioEnquesta();
        inicialitzarPanelDetallEnquesta();

        // 3. Afegim els panells al contenidor
        panelContenidor.add(panelSeleccioEnquesta, CARD_SELECCIO);
        panelContenidor.add(panelDetallEnquesta, CARD_DETALL);

        // 4. Afegim el contenidor al JFrame
        this.setContentPane(panelContenidor);
    }

    // =================================================================================
    // PANTALLA 1: SELECCIÓ D'ENQUESTA (Basat en el teu primer codi)
    // =================================================================================
    private void inicialitzarPanelSeleccioEnquesta() {
        panelSeleccioEnquesta = new JPanel(new BorderLayout());
        panelSeleccioEnquesta.setBackground(new Color(240, 245, 250));
        panelSeleccioEnquesta.setBorder(new EmptyBorder(25, 25, 25, 25));

        // NORD: Títol
        JLabel lblTitol = new JLabel("Selecció d'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelSeleccioEnquesta.add(lblTitol, BorderLayout.NORTH);

        // CENTRE: Llista
        panelLlistaEnquestesItems = new JPanel();
        panelLlistaEnquestesItems.setLayout(new BoxLayout(panelLlistaEnquestesItems, BoxLayout.Y_AXIS));
        panelLlistaEnquestesItems.setBackground(Color.WHITE);
        panelLlistaEnquestesItems.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaEnquestesItems);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panelSeleccioEnquesta.add(scrollPane, BorderLayout.CENTER);

        // SUD: Botó Tornar (al Menú Principal)
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);

        btnTornarMenu.addActionListener(e -> ctrlVista.tornarEnrerePulsat()); // Crida al controlador per sortir

        panelSud.add(btnTornarMenu);
        panelSeleccioEnquesta.add(panelSud, BorderLayout.SOUTH);
    }

    // =================================================================================
    // PANTALLA 2: LLISTA DE PREGUNTES/RESPOSTES (Basat en el teu segon codi)
    // =================================================================================
    private void inicialitzarPanelDetallEnquesta() {
        panelDetallEnquesta = new JPanel(new BorderLayout());
        panelDetallEnquesta.setBackground(new Color(240, 245, 250));
        panelDetallEnquesta.setBorder(new EmptyBorder(25, 25, 25, 25));

        // NORD: Títol i Subtítol
        JLabel lblTitol = new JLabel("Selecciona la Resposta a Esborrar", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(231, 76, 60)); // Vermellós
        lblTitol.setBorder(new EmptyBorder(0, 0, 10, 0));

        lblSubtitolDetall = new JLabel("Enquesta: ...", SwingConstants.CENTER);
        lblSubtitolDetall.setFont(new Font("SansSerif", Font.ITALIC, 18));
        lblSubtitolDetall.setForeground(new Color(52, 152, 219));

        JPanel panelCapcalera = new JPanel(new BorderLayout());
        panelCapcalera.setOpaque(false);
        panelCapcalera.add(lblTitol, BorderLayout.NORTH);
        panelCapcalera.add(lblSubtitolDetall, BorderLayout.CENTER);
        panelDetallEnquesta.add(panelCapcalera, BorderLayout.NORTH);

        // CENTRE: Llista de Preguntes
        panelLlistaPreguntesItems = new JPanel();
        panelLlistaPreguntesItems.setLayout(new BoxLayout(panelLlistaPreguntesItems, BoxLayout.Y_AXIS));
        panelLlistaPreguntesItems.setBackground(Color.WHITE);
        panelLlistaPreguntesItems.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaPreguntesItems);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panelDetallEnquesta.add(scrollPane, BorderLayout.CENTER);

        // SUD: Botó Tornar (A la llista d'enquestes)
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        panelSud.setBorder(new EmptyBorder(10, 0, 0, 0));

        // Listener intern: Canvia la carta a SELECCIO
        btnTornarAEnquestes.addActionListener(e -> mostrarPantallaSeleccioEnquesta());

        panelSud.add(btnTornarAEnquestes);
        panelDetallEnquesta.add(panelSud, BorderLayout.SOUTH);
    }

    // =================================================================================
    // LÒGICA DE CÀRREGA DE DADES I NAVEGACIÓ
    // =================================================================================

    /**
     * Mètode principal per mostrar la vista. Comença a la pantalla de selecció d'enquesta.
     */
    public void ferVisible() {
        carregarLlistaEnquestes(); // Actualitza dades
        cardLayout.show(panelContenidor, CARD_SELECCIO); // Mostra la primera carta
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
    }

    private void mostrarPantallaSeleccioEnquesta() {
        // Tornem a carregar per si hi ha canvis
        carregarLlistaEnquestes();
        cardLayout.show(panelContenidor, CARD_SELECCIO);
    }

    /**
     * Mètode públic que el Controlador pot cridar per mostrar les preguntes
     * un cop s'ha seleccionat una enquesta.
     * @param nomEnquesta Nom de l'enquesta.
     * @param preguntes Llista de preguntes (o respostes) a mostrar.
     */
    public void mostrarPantallaDetallPreguntes(String nomEnquesta, List<PreguntaDTO> preguntes) {
        // 1. Actualitzem el títol
        lblSubtitolDetall.setText("Enquesta: " + nomEnquesta);

        // 2. Netegem la llista anterior
        panelLlistaPreguntesItems.removeAll();

        // Variable per controlar si hem trobat almenys una pregunta amb resposta
        boolean hiHaAlmenysUnaResposta = false;

        if (preguntes != null && !preguntes.isEmpty()) {
            for (PreguntaDTO p : preguntes) {
                // CONDICIÓ: Només si té resposta (no nula i no buida)
                if (p.getRespostaUsuari() != null && !p.getRespostaUsuari().isEmpty()) {
                    crearBotoPreguntaDetall(p);
                    hiHaAlmenysUnaResposta = true;
                }
            }
        }

        // 3. Si després del bucle NO hem trobat cap resposta, mostrem el missatge
        if (!hiHaAlmenysUnaResposta) {
            JLabel lblBuit = new JLabel("No hi ha cap resposta registrada en aquesta enquesta.", SwingConstants.CENTER);
            lblBuit.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblBuit.setForeground(Color.GRAY);

            // Centrem el missatge verticalment i horitzontalment
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblBuit);

            panelLlistaPreguntesItems.add(wrapper);
        }

        // 4. Refresquem la interfície
        panelLlistaPreguntesItems.add(Box.createVerticalGlue());
        panelLlistaPreguntesItems.revalidate();
        panelLlistaPreguntesItems.repaint();

        // 5. Canviem la carta
        cardLayout.show(panelContenidor, CARD_DETALL);
    }


    // --- HELPERS PER GENERAR COMPONENTS VISUALS ---

    private void carregarLlistaEnquestes() {
        panelLlistaEnquestesItems.removeAll();
        List<EnquestaDTO> enquestes = ctrlVista.obtenirEnquestesPerSeleccio(); // Crida al controlador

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

        RoundJButton btnSeleccionar = new RoundJButton("Selecciona", new Dimension(140, 35));
        btnSeleccionar.addActionListener(e -> {
            // AQUI ÉS EL PUNT CLAU:
            // L'usuari clica "Seleccionar". En lloc d'anar a una altra finestra,
            // diem al controlador que volem veure el detall d'aquesta enquesta.
            // El controlador hauria de cridar després a 'mostrarPantallaDetallPreguntes' d'aquesta mateixa vista.
            ctrlVista.enquestaSeleccionadaPulsat(enquesta.getId(), enquesta.getNom());
        });

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setOpaque(false);
        btnWrapper.add(btnSeleccionar);
        panelItem.add(btnWrapper, BorderLayout.EAST);

        panelLlistaEnquestesItems.add(panelItem);
    }

    private void crearBotoPreguntaDetall(PreguntaDTO pregunta) {
        JPanel panelItem = new JPanel(new BorderLayout(15, 0));
        panelItem.setOpaque(false);
        panelItem.setMaximumSize(new Dimension(800, 140));
        panelItem.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(8, 0, 8, 0),
                BorderFactory.createLineBorder(new Color(231, 76, 60), 1, true)
        ));

        // --- CONSTRUCCIÓ DE L'HTML ---
        StringBuilder sb = new StringBuilder("<html>");

        // 1. Enunciat
        sb.append("<b>").append(pregunta.getQuestion()).append("</b>");

        // 2. Tipus
        sb.append("<br><small>Tipus: ").append(pregunta.getTipus()).append("</small>");

        // 3. Opcions (si en té)
        if (pregunta.getOpcions() != null && !pregunta.getOpcions().isEmpty()) {
            String opcionsString = String.join(", ", pregunta.getOpcions());
            sb.append("<br><small style='color:#555555'><i>Opcions: ").append(opcionsString).append("</i></small>");
        }

        // 4. Resposta (JA SABEM QUE EXISTEIX PERQUÈ HEM FILTRAT ABANS)
        sb.append("<br><span style='color:#2ecc71'><b>Resposta: ")
                .append(pregunta.getRespostaUsuari())
                .append("</b></span>");

        sb.append("</html>");
        // -----------------------------

        JLabel lblInfo = new JLabel(sb.toString());
        lblInfo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblInfo.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelItem.add(lblInfo, BorderLayout.CENTER);

        RoundJButtonRed btnEsborrar = new RoundJButtonRed("Esborra", new Dimension(160, 35));
        btnEsborrar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Segur que vols esborrar la resposta associada a aquesta pregunta?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    // 1. INTENTEM ESBORRAR AL CONTROLADOR
                    // Si la pregunta és obligatòria, això llençarà una excepció i saltarem al 'catch'
                    ctrlVista.esborrarRespostaConfirmada(pregunta.getIdPregunta());

                    // 2. SI ARRIBEM AQUÍ, L'ESBORRAT HA ESTAT CORRECTE:
                    // L'eliminem visualment de la llista immediatament
                    panelLlistaPreguntesItems.remove(panelItem);

                    // Comprovem si la llista ha quedat buida visualment
                    if (panelLlistaPreguntesItems.getComponentCount() <= 1) { // <= 1 perquè hi ha el VerticalGlue
                        List<PreguntaDTO> listaPregunta = new ArrayList<>();
                        mostrarPantallaDetallPreguntes(lblSubtitolDetall.getText().replace("Enquesta: ", ""), listaPregunta);
                    } else {
                        panelLlistaPreguntesItems.revalidate();
                        panelLlistaPreguntesItems.repaint();
                    }

                } catch (Exception ex) {
                    // 3. GESTIÓ DE L'EXCEPCIÓ (Pregunta Obligatòria o error de BD)
                    // Mostrem l'error i NO eliminem el panell visualment
                    JOptionPane.showMessageDialog(this,
                            ex.getMessage(),
                            "Error en esborrar",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnWrapper.setOpaque(false);
        btnWrapper.add(btnEsborrar);
        panelItem.add(btnWrapper, BorderLayout.EAST);

        panelLlistaPreguntesItems.add(panelItem);
    }
}