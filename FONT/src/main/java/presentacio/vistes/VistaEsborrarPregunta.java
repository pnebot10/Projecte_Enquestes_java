package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

import dto.PreguntaDTO;
import presentacio.Controladors.CtrlVistaEsborrarPregunta;

/**
 * Vista per seleccionar i esborrar una pregunta d'una enquesta.
 * Mostra l'enunciat i el tipus de cada pregunta.
 */
public class VistaEsborrarPregunta extends JFrame {

    private final CtrlVistaEsborrarPregunta ctrlVista;

    private JPanel panelLlistaPreguntes;
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));

    /**
     * Constructor.
     * @param ctrl El controlador d'aquesta vista.
     */
    public VistaEsborrarPregunta(CtrlVistaEsborrarPregunta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Esborrar Pregunta ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250)); // Fons suau
        panelPrincipal.setPreferredSize(new Dimension(900, 650));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // ---------------------------------------------
        // NORD: Títol
        // ---------------------------------------------
        JLabel lblTitol = new JLabel("Selecciona la Pregunta a Esborrar", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(231, 76, 60)); // Color vermellós per indicar acció destructiva
        lblTitol.setBorder(new EmptyBorder(0, 0, 15, 0));

        JLabel lblSubtitol = new JLabel("Enquesta: " + ctrlVista.getEnquestaNom(), SwingConstants.CENTER);
        lblSubtitol.setFont(new Font("SansSerif", Font.ITALIC, 18));
        lblSubtitol.setForeground(new Color(52, 152, 219));

        JPanel panelTitol = new JPanel(new BorderLayout());
        panelTitol.setOpaque(false);
        panelTitol.add(lblTitol, BorderLayout.NORTH);
        panelTitol.add(lblSubtitol, BorderLayout.CENTER);

        panelPrincipal.add(panelTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Llista Desplaçable de Preguntes
        // ---------------------------------------------

        panelLlistaPreguntes = new JPanel();
        panelLlistaPreguntes.setLayout(new BoxLayout(panelLlistaPreguntes, BoxLayout.Y_AXIS)); // Vertical
        panelLlistaPreguntes.setBackground(Color.WHITE);
        panelLlistaPreguntes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaPreguntes);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botó Tornar Enrere
        // ---------------------------------------------

        JPanel panelSud = new JPanel();
        panelSud.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelSud.setOpaque(false);
        panelSud.setBorder(new EmptyBorder(10, 0, 0, 0));

        btnTornarEnrere.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelSud.add(btnTornarEnrere);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // ---------------------------------------------
        // Assignar Listeners
        // ---------------------------------------------
        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /**
     * Crida al controlador per obtenir les preguntes i crea un panell per a cadascuna.
     */
    private void carregarPreguntes() {
        panelLlistaPreguntes.removeAll();

        List<PreguntaDTO> preguntes = ctrlVista.getPreguntesDeEnquestaActual();

        if (preguntes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("Aquesta enquesta no conté preguntes.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(new Color(150, 150, 150));
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblNoTrobades);
            panelLlistaPreguntes.add(wrapper);

        } else {
            for (PreguntaDTO pregunta : preguntes) {
                crearPanellPregunta(pregunta);
            }
        }

        panelLlistaPreguntes.add(Box.createVerticalGlue());
        panelLlistaPreguntes.revalidate();
        panelLlistaPreguntes.repaint();
    }

    /**
     * Crea un component visual per a una pregunta amb la seva informació i botó d'esborrar.
     */
    private void crearPanellPregunta(PreguntaDTO pregunta) {
        JPanel panelPregunta = new JPanel(new BorderLayout(15, 0));
        panelPregunta.setOpaque(false);
        panelPregunta.setMaximumSize(new Dimension(850, 120));
        panelPregunta.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(8, 0, 8, 0),
                BorderFactory.createLineBorder(new Color(231, 76, 60), 1, true) // Vora vermella per alertar
        ));

        // 1. Descripció (al centre)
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

        // 2. Botó d'Esborrar (a la dreta)
        RoundJButtonRed btnEsborrar = new RoundJButtonRed("Seleccionar per Esborrar", new Dimension(220, 35));
        btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 14));

        // Listener per a l'esborrament
        btnEsborrar.addActionListener(e -> {
            // Confirmació abans d'esborrar (usant JOptionPane com a modal senzill)
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Estàs segur que vols esborrar la pregunta:\n\"" + pregunta.getQuestion() + "\"?",
                    "Confirmar Esborrament",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                ctrlVista.esborrarPreguntaPulsat(pregunta.getIdPregunta(), pregunta.getQuestion());
            }
        });

        JPanel panelBotoWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 30)); // Alineat al mig vertical
        panelBotoWrapper.setOpaque(false);
        panelBotoWrapper.add(btnEsborrar);

        panelPregunta.add(panelBotoWrapper, BorderLayout.EAST);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panelPregunta);

        panelLlistaPreguntes.add(wrapper);
    }

    /**
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
    }

    /**
     * Fa visible la vista i carrega les preguntes just abans.
     */
    public void ferVisible() {
        carregarPreguntes();
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}
