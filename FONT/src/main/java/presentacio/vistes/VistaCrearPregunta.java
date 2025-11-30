package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import presentacio.Controladors.CtrlVistaCrearPregunta;

// Assumirem que RoundJButton i RoundJButtonRed existeixen i són accessibles.

public class VistaCrearPregunta extends JFrame {

    private CtrlVistaCrearPregunta ctrlVista;

    // Components estàtics
    private final String[] TIPUS_PREGUNTES = {
            "PreguntaNumerica",
            "PreguntaText",
            "PreguntaOrdenada",
            "PreguntaNoOrdenadaUnica",
            "PreguntaNoOrdenadaMultiple"
    };

    private final JComboBox<String> cmbTipusPregunta = new JComboBox<>(TIPUS_PREGUNTES);
    private final JTextArea txtAreaPregunta = new JTextArea(3, 40);
    private final JCheckBox chkObligatoria = new JCheckBox("Pregunta Obligatòria"); // CheckBox
    private final RoundJButton btnCrearPregunta = new RoundJButton("Crear Pregunta", new Dimension(250,40));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(250, 40));
    private final JLabel lblMissatgeEstat = new JLabel(" "); // Utilitzat per errors i missatges de creació

    // Components dinàmics (CardLayout)
    private JPanel panelCards;
    private CardLayout cardLayout;

    // Panells per CardLayout
    private JPanel panelSimple; // Per Numerica i Text
    private JPanel panelOpcions; // Per Ordenada, NoOrdenadaUnica, NoOrdenadaMultiple

    // Components de generació d'opcions
    private JPanel panelLlistaOpcions; // Contenidor de les opcions individuals
    private final RoundJButton btnAfegirOpcio = new RoundJButton("Afegir Opció", new Dimension(250,40));

    // Constants per CardLayout
    private static final String CARD_SIMPLE = "Simple";
    private static final String CARD_OPCIONS = "Opcions";

    /**
     * Constructor que rep el controlador de vista.
     * @param ctrl El controlador que gestionarà les accions dels botons.
     */
    public VistaCrearPregunta(CtrlVistaCrearPregunta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Crear Pregunta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(850, 650));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------------------------------------------
        // NORD: Títol, Selecció de Tipus i Obligatorietat
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new GridBagLayout());
        panelNorte.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel lblTitol = new JLabel("CREAR PREGUNTA", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));

        // Col·loquem el títol al centre
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3; gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        panelNorte.add(lblTitol, gbc);

        // Separador visual
        gbc.gridy = 1; gbc.insets = new Insets(10, 5, 10, 5);
        panelNorte.add(Box.createVerticalStrut(20), gbc);

        // --- Fila de Selecció (Tipus + Obligatòria) ---

        // 1. Selector de tipus de pregunta
        JLabel lblTipus = new JLabel("Tipus de Pregunta:", SwingConstants.RIGHT);
        lblTipus.setFont(new Font("SansSerif", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1; gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.EAST;
        panelNorte.add(lblTipus, gbc);

        cmbTipusPregunta.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cmbTipusPregunta.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.5;
        gbc.anchor = GridBagConstraints.WEST;
        panelNorte.add(cmbTipusPregunta, gbc);

        // 2. CheckBox Obligatòria (Afegit al costat)
        chkObligatoria.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chkObligatoria.setOpaque(false);
        gbc.gridx = 2; gbc.gridy = 2; gbc.weightx = 0.5;
        gbc.anchor = GridBagConstraints.WEST;
        panelNorte.add(chkObligatoria, gbc);

        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Text de la Pregunta i Panells Dinàmics
        // ---------------------------------------------
        JPanel panelCentre = new JPanel();
        panelCentre.setLayout(new BoxLayout(panelCentre, BoxLayout.Y_AXIS));
        panelCentre.setBackground(Color.WHITE);
        panelCentre.setBorder(new EmptyBorder(10, 50, 10, 50));

        // --- 1. Camp de Text de la Pregunta ---
        JPanel panelTextPregunta = new JPanel(new BorderLayout(0, 5));
        panelTextPregunta.setOpaque(false);
        JLabel lblTextPregunta = new JLabel("Text de la Pregunta:");
        lblTextPregunta.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelTextPregunta.add(lblTextPregunta, BorderLayout.NORTH);

        JScrollPane scrollTextPregunta = new JScrollPane(txtAreaPregunta);
        txtAreaPregunta.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        scrollTextPregunta.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        panelTextPregunta.add(scrollTextPregunta, BorderLayout.CENTER);

        panelCentre.add(panelTextPregunta);
        panelCentre.add(Box.createRigidArea(new Dimension(0, 30)));

        // --- 2. Panells Dinàmics (CardLayout) ---
        cardLayout = new CardLayout();
        panelCards = new JPanel(cardLayout);
        panelCards.setOpaque(false);

        // Crear i afegir panells
        panelSimple = crearPanelSimple();
        panelOpcions = crearPanelOpcions();

        panelCards.add(panelSimple, CARD_SIMPLE);
        panelCards.add(panelOpcions, CARD_OPCIONS);

        panelCentre.add(panelCards);

        panelPrincipal.add(panelCentre, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Missatge d'Estat i Botons d'Acció
        // ---------------------------------------------
        JPanel panelSud = new JPanel(new BorderLayout());
        panelSud.setOpaque(false);

        // Missatge d'Estat (Error o Confirmació)
        lblMissatgeEstat.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblMissatgeEstat.setHorizontalAlignment(SwingConstants.CENTER);
        panelSud.add(lblMissatgeEstat, BorderLayout.NORTH);

        // Panell de Botons (al centre del panell sud)
        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelBotons.setOpaque(false);

        Dimension buttonSize = new Dimension(220, 45);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        // Botó Crear Pregunta
        btnCrearPregunta.setFont(buttonFont);
        btnCrearPregunta.setPreferredSize(buttonSize);
        panelBotons.add(btnCrearPregunta);

        // Botó Tornar Enrere
        btnTornarEnrere.setFont(buttonFont);
        btnTornarEnrere.setPreferredSize(buttonSize);
        panelBotons.add(btnTornarEnrere);

        panelSud.add(panelBotons, BorderLayout.CENTER);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // ---------------------------------------------
        // Listeners
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
        // Mostrar el panell inicial (Simple)
        actualitzarCardLayout();
    }

    /**
     * Mostra un missatge d'error temporal a la part inferior de la vista sense utilitzar JOptionPane.
     */
    private void mostrarError(String missatge) {
        lblMissatgeEstat.setForeground(Color.RED);
        lblMissatgeEstat.setText(missatge);
        Timer timer = new Timer(5000, e -> lblMissatgeEstat.setText(" "));
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Mostra un missatge de confirmació temporal (Pregunta Creada).
     */
    private void mostrarMissatgeCreacio(String missatge) {
        lblMissatgeEstat.setForeground(new Color(39, 174, 96)); // Verd de confirmació
        lblMissatgeEstat.setText(missatge);
        Timer timer = new Timer(5000, e -> lblMissatgeEstat.setText(" "));
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Neteja tots els camps de la vista després de crear la pregunta.
     */
    private void netejarCamps() {
        txtAreaPregunta.setText("");
        chkObligatoria.setSelected(false);

        // Neteja les opcions del generador d'opcions
        panelLlistaOpcions.removeAll();
        afegirOpcioUI("Opció 1");
        afegirOpcioUI("Opció 2");

        // Revalida i repinta per aplicar els canvis
        panelLlistaOpcions.revalidate();
        panelLlistaOpcions.repaint();
    }

    /**
     * Crea el panell per a preguntes simples (Numerica, Text).
     */
    private JPanel crearPanelSimple() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JLabel lblPlaceholder = new JLabel("No es requereixen opcions addicionals per a aquest tipus de pregunta.", SwingConstants.CENTER);
        lblPlaceholder.setFont(new Font("SansSerif", Font.ITALIC, 12));
        lblPlaceholder.setForeground(new Color(150, 150, 150));
        panel.add(lblPlaceholder, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panell per a preguntes amb opcions (Ordenada, NoOrdenada...).
     */
    private JPanel crearPanelOpcions() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(52, 152, 219)),
                "Generador d'Opcions",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 14),
                new Color(52, 152, 219)
        ));

        // Panell que contindrà la llista d'opcions (vertical)
        panelLlistaOpcions = new JPanel();
        panelLlistaOpcions.setLayout(new BoxLayout(panelLlistaOpcions, BoxLayout.Y_AXIS));
        panelLlistaOpcions.setBackground(new Color(245, 245, 245));

        JScrollPane scrollOpcions = new JScrollPane(panelLlistaOpcions);
        scrollOpcions.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollOpcions.setBorder(BorderFactory.createEmptyBorder());

        panel.add(scrollOpcions, BorderLayout.CENTER);

        // Panell inferior per al botó d'afegir opció
        JPanel panelAfegir = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelAfegir.setOpaque(false);
        btnAfegirOpcio.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnAfegirOpcio.setPreferredSize(new Dimension(150, 30));
        panelAfegir.add(btnAfegirOpcio);

        panel.add(panelAfegir, BorderLayout.SOUTH);
        afegirOpcioUI("Opció 1");
        afegirOpcioUI("Opció 2");

        // Les opcions inicials s'afegiran a `netejarCamps()` o al final de `inicialitzarComponents()`

        return panel;
    }

    /**
     * Afegeix una nova opció editable a la llista amb un botó per esborrar.
     */
    private void afegirOpcioUI(String textInicial) {
        // Contenidor per a la fila (text + botó esborrar)
        JPanel filaOpcio = new JPanel(new BorderLayout(5, 0));
        filaOpcio.setOpaque(false);
        filaOpcio.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        filaOpcio.setBorder(new EmptyBorder(5, 5, 5, 5));

        JTextField txtOpcio = new JTextField(textInicial);
        txtOpcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtOpcio.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        // Botó per esborrar aquesta opció
        JButton btnEsborrar = new RoundJButtonRed("-", new Dimension(30, 30));
        btnEsborrar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnEsborrar.setPreferredSize(new Dimension(30, 30));
        btnEsborrar.setMargin(new Insets(0, 0, 0, 0));

        // Listener per esborrar l'opció
        btnEsborrar.addActionListener(e -> {
            panelLlistaOpcions.remove(filaOpcio);
            panelLlistaOpcions.revalidate();
            panelLlistaOpcions.repaint();
        });

        filaOpcio.add(txtOpcio, BorderLayout.CENTER);
        filaOpcio.add(btnEsborrar, BorderLayout.EAST);

        panelLlistaOpcions.add(filaOpcio);
        // Actualitzar la UI
        panelLlistaOpcions.revalidate();
        panelLlistaOpcions.repaint();
    }

    /**
     * Determina quina card mostrar segons la selecció del JComboBox.
     */
    private void actualitzarCardLayout() {
        String tipusSeleccionat = (String) cmbTipusPregunta.getSelectedItem();

        // Preguntes que NO necessiten opcions
        if ("PreguntaNumerica".equals(tipusSeleccionat) || "PreguntaText".equals(tipusSeleccionat)) {
            cardLayout.show(panelCards, CARD_SIMPLE);
        }
        // Preguntes que SÍ necessiten opcions
        else {
            cardLayout.show(panelCards, CARD_OPCIONS);
        }
    }

    /**
     * Recull les opcions de text del panell dinàmic.
     */
    private ArrayList<String> obtenirOpcions() {
        ArrayList<String> opcions = new ArrayList<>();

        for (Component comp : panelLlistaOpcions.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel filaOpcio = (JPanel) comp;
                for (Component subComp : filaOpcio.getComponents()) {
                    if (subComp instanceof JTextField) {
                        String text = ((JTextField) subComp).getText().trim();
                        // Només afegim opcions no buides
                        if (!text.isEmpty()) {
                            opcions.add(text);
                        }
                        break;
                    }
                }
            }
        }
        return opcions;
    }


    /**
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        // Listener per al canvi de selecció de tipus de pregunta
        cmbTipusPregunta.addActionListener(e -> actualitzarCardLayout());

        // Listener per afegir una nova opció
        btnAfegirOpcio.addActionListener(e -> afegirOpcioUI("Nova Opció"));

        // Listener per crear la pregunta
        btnCrearPregunta.addActionListener(e -> {
            String tipus = (String) cmbTipusPregunta.getSelectedItem();
            String textPregunta = txtAreaPregunta.getText().trim();
            boolean esObligatoria = chkObligatoria.isSelected(); // Llegim l'estat del CheckBox
            ArrayList <String> opcions = new ArrayList<>();

            // 1. Validació del text de la pregunta
            if (textPregunta.isEmpty()) {
                mostrarError("El text de la pregunta no pot ser buit.");
                return;
            }

            // 2. Validació d'opcions per a tipus amb opcions
            if (!("PreguntaNumerica".equals(tipus) || "PreguntaText".equals(tipus))) {
                opcions = obtenirOpcions();
                if (opcions.size() < 2) {
                    mostrarError("Les preguntes de selecció requereixen un mínim de dues opcions.");
                    return;
                }
            }

            // Crida al controlador amb les dades
            ctrlVista.crearPreguntaPulsat(tipus, textPregunta, opcions, esObligatoria);

            // 3. Accions post-creació (netejat i missatge)
            netejarCamps();
            mostrarMissatgeCreacio("✓ Pregunta creada amb èxit!");
        });

        // Listener per tornar enrere
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
    }


    /**
     * Fa visible la vista.
     */
    public void ferVisible() {
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}
