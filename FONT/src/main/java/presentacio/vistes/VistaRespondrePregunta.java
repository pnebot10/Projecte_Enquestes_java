package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Enumeration;
import java.util.stream.Collectors;

import dto.PreguntaDTO;
import presentacio.Controladors.CtrlVistaRespondrePregunta;

/**
 * Vista per respondre una pregunta individual d'una enquesta.
 * Adapta dinàmicament els components d'entrada segons el tipus de pregunta.
 */
public class VistaRespondrePregunta extends JFrame {

    private final CtrlVistaRespondrePregunta ctrlVista;
    private PreguntaDTO preguntaActual;

    private JPanel panelPrincipal;
    private JPanel panelContingutPregunta;
    private JLabel lblTextPregunta;
    private JLabel lblContadorPreguntes;

    // Botons
    private final JButton btnSeguent = new JButton("Enviar Resposta");
    private final JButton btnCancelar = new JButton("Tornar Enrere");

    // Map per a la gestió de components d'entrada dinàmics
    private Map<String, JComponent> componentsResposta = new HashMap<>();
    // ButtonGroup per a PreguntaNoOrdenadaUnica i Ordenada
    private ButtonGroup grupRadioButtons;

    // Camp de text unificat per a preguntes TEXT i NUMERIC
    private JComponent inputPrincipalText;

    /**
     * Constructor.
     * @param ctrl El controlador de vista de resposta de pregunta.
     */
    public VistaRespondrePregunta(CtrlVistaRespondrePregunta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Respondre Enquesta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Inicialitza el layout base de la finestra i els components estàtics.
     */
    private void inicialitzarComponents() {
        panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setPreferredSize(new Dimension(800, 550));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // NORD: Text de la Pregunta i Comptador
        JPanel panelNord = new JPanel(new BorderLayout());
        panelNord.setOpaque(false);

        lblTextPregunta = new JLabel("Esperant pregunta...", SwingConstants.LEFT);
        lblTextPregunta.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTextPregunta.setForeground(new Color(52, 152, 219));

        lblContadorPreguntes = new JLabel("Enquesta no iniciada", SwingConstants.RIGHT);
        lblContadorPreguntes.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblContadorPreguntes.setForeground(new Color(100, 100, 100));

        panelNord.add(lblTextPregunta, BorderLayout.WEST);
        panelNord.add(lblContadorPreguntes, BorderLayout.EAST);
        panelNord.setBorder(new EmptyBorder(0, 0, 20, 0));

        panelPrincipal.add(panelNord, BorderLayout.NORTH);

        // CENTRE: Panell Dinàmic de Resposta (Scrollable)
        panelContingutPregunta = new JPanel();
        panelContingutPregunta.setLayout(new GridBagLayout());
        panelContingutPregunta.setBackground(Color.WHITE);
        panelContingutPregunta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        JScrollPane scrollPane = new JScrollPane(panelContingutPregunta);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(null);
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);


        // SUD: Botons d'Acció
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);

        btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnSeguent.setFont(new Font("SansSerif", Font.BOLD, 16));

        panelSud.add(btnCancelar);
        panelSud.add(btnSeguent);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /**
     * Assigna els listeners als components d'acció principals.
     */
    private void asignarListeners() {
        btnCancelar.addActionListener(e -> ctrlVista.tornarEnrerePulsat());

        btnSeguent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (preguntaActual != null && validarResposta()) {
                    // La resposta ja és String o null
                    String resposta = obtenirResposta();

                    // Només s'envia si hi ha una resposta vàlida (la validació ja cobreix les obligatòries)
                    if (resposta != null || !preguntaActual.isObligatoria()) {
                        ctrlVista.submitResposta(
                                preguntaActual.getIdPregunta(),
                                preguntaActual.getTipus(),
                                resposta
                        );
                    }
                }
            }
        });
    }

    /**
     * Carrega i mostra la pregunta actual del controlador.
     */
    public void carregarPregunta() {
        preguntaActual = ctrlVista.obtenirPreguntaActualDTO();

        if (preguntaActual == null) return;

        // Actualitzar Títols i Comptador
        lblTextPregunta.setText(preguntaActual.getQuestion() + (preguntaActual.isObligatoria() ? " (Obligatòria)" : ""));
        lblContadorPreguntes.setText(String.format("Pregunta %d de %d",
                ctrlVista.getNumPreguntaActual(), ctrlVista.getTotalPreguntes()));

        // Netejar i Reconstruir Panell Dinàmic
        panelContingutPregunta.removeAll();
        componentsResposta.clear();
        grupRadioButtons = null;
        inputPrincipalText = null;

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.NORTHWEST;


        switch (preguntaActual.getTipus()) {
            case "TEXT":
            case "NUMERIC":
                construirTextNumeric(gbc);
                break;
            case "NOORDENADAUNICA":
            case "ORDENADA":
                construirOpcioUnica(gbc);
                break;
            case "NOORDENADAMULTIPLE":
                construirOpcioMultiple(gbc);
                break;
            default:
                mostrarError("Tipus de pregunta no suportat: " + preguntaActual.getTipus());
                break;
        }

        // Afegim un 'glue' al final per empènyer els components cap amunt
        gbc.gridy++;
        gbc.weighty = 1.0;
        panelContingutPregunta.add(Box.createVerticalGlue(), gbc);

        panelContingutPregunta.revalidate();
        panelContingutPregunta.repaint();
        this.pack();
    }

    // =========================================================================
    // MÈTODES DE CONSTRUCCIÓ PER TIPUS DE PREGUNTA
    // =========================================================================

    /**
     * Construeix el camp per PreguntaTEXT (JTextArea) o PreguntaNUMERIC (JTextField).
     */
    private void construirTextNumeric(GridBagConstraints gbc) {
        String tipus = preguntaActual.getTipus();

        if (tipus.equals("TEXT")) {
            JTextArea areaText = new JTextArea(5, 50);
            areaText.setLineWrap(true);
            areaText.setWrapStyleWord(true);
            areaText.setFont(new Font("SansSerif", Font.PLAIN, 14));
            areaText.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
            JScrollPane scroll = new JScrollPane(areaText);
            scroll.setPreferredSize(new Dimension(600, 150));
            inputPrincipalText = areaText;

            gbc.gridy = 0;
            gbc.insets = new Insets(20, 0, 20, 0);
            gbc.fill = GridBagConstraints.BOTH;
            panelContingutPregunta.add(scroll, gbc);

        } else if (tipus.equals("NUMERIC")) {
            JTextField textField = new JTextField(15);
            textField.setFont(new Font("SansSerif", Font.PLAIN, 16));
            textField.setHorizontalAlignment(JTextField.RIGHT);
            inputPrincipalText = textField;

            gbc.gridy = 0;
            gbc.insets = new Insets(20, 0, 5, 0);
            gbc.anchor = GridBagConstraints.WEST;
            gbc.fill = GridBagConstraints.NONE;
            panelContingutPregunta.add(textField, gbc);

            gbc.gridy = 1;
            JLabel lblInfo = new JLabel("Introduïu un valor enter");
            lblInfo.setForeground(Color.GRAY);
            lblInfo.setFont(new Font("SansSerif", Font.ITALIC, 12));
            gbc.insets = new Insets(5, 0, 20, 0);
            gbc.anchor = GridBagConstraints.WEST;
            panelContingutPregunta.add(lblInfo, gbc);
        }

        gbc.fill = GridBagConstraints.HORIZONTAL; // Reset
        gbc.anchor = GridBagConstraints.NORTHWEST;
        componentsResposta.put("text_input", inputPrincipalText);
    }

    /**
     * Construeix els RadioButtons per NOORDENADAUNICA i ORDENADA.
     */
    private void construirOpcioUnica(GridBagConstraints gbc) {
        grupRadioButtons = new ButtonGroup();
        int y = 0;
        List<String> opcions = preguntaActual.getOpcions();

        // Instrucció addicional per a Pregunta Ordenada (encara que sigui selecció única)
        if (preguntaActual.getTipus().equals("ORDENADA")) {
            JLabel lblInstruccio = new JLabel("Selecciona l'element MÉS important:");
            lblInstruccio.setFont(new Font("SansSerif", Font.ITALIC, 14));
            lblInstruccio.setForeground(Color.DARK_GRAY);
            gbc.gridy = y++;
            gbc.insets = new Insets(10, 0, 15, 0);
            panelContingutPregunta.add(lblInstruccio, gbc);
        }

        for (String opcio : opcions) {
            JRadioButton radio = new JRadioButton(opcio);
            radio.setFont(new Font("SansSerif", Font.PLAIN, 14));
            radio.setOpaque(false);
            grupRadioButtons.add(radio);

            gbc.gridy = y++;
            gbc.insets = new Insets(5, 0, 5, 0);
            panelContingutPregunta.add(radio, gbc);
        }
    }

    /**
     * Construeix els CheckBoxes per PreguntaNoOrdenadaMultiple.
     */
    private void construirOpcioMultiple(GridBagConstraints gbc) {
        int y = 0;
        for (String opcio : preguntaActual.getOpcions()) {
            JCheckBox checkbox = new JCheckBox(opcio);
            checkbox.setFont(new Font("SansSerif", Font.PLAIN, 14));
            checkbox.setOpaque(false);

            gbc.gridy = y++;
            gbc.insets = new Insets(5, 0, 5, 0);
            panelContingutPregunta.add(checkbox, gbc);
            componentsResposta.put(opcio, checkbox); // Clau: el text de l'opció
        }
    }

    // =========================================================================
    // MÈTODES DE VALIDACIÓ I EXTRACCIÓ DE LA RESPOSTA
    // =========================================================================

    /**
     * Valida si l'usuari ha omplert correctament la resposta.
     * @return true si la resposta és vàlida, false altrament.
     */
    private boolean validarResposta() {
        if (preguntaActual == null) return false;

        boolean isObligatoria = preguntaActual.isObligatoria();
        String tipus = preguntaActual.getTipus();

        if (tipus.equals("TEXT") || tipus.equals("NUMERIC")) {
            String text;
            if (inputPrincipalText instanceof JTextArea) {
                text = ((JTextArea) inputPrincipalText).getText().trim();
            } else if (inputPrincipalText instanceof JTextField) {
                text = ((JTextField) inputPrincipalText).getText().trim();
            } else {
                return true;
            }

            if (isObligatoria && text.isEmpty()) {
                mostrarError("El camp no pot estar buit (pregunta obligatòria).");
                return false;
            }

            if (tipus.equals("NUMERIC") && !text.isEmpty()) {
                try {
                    int valor = Integer.parseInt(text);

                } catch (NumberFormatException e) {
                    mostrarError("Si us plau, introduïu un nombre enter vàlid.");
                    return false;
                }
            }
        } else if (tipus.equals("NOORDENADAUNICA") || tipus.equals("ORDENADA")) {
            if (isObligatoria && (grupRadioButtons == null || grupRadioButtons.getSelection() == null)) {
                mostrarError("Si us plau, seleccioneu una opció (pregunta obligatòria).");
                return false;
            }
        } else if (tipus.equals("NOORDENADAMULTIPLE")) {
            long seleccionades = componentsResposta.values().stream()
                    .filter(c -> c instanceof JCheckBox && ((JCheckBox) c).isSelected())
                    .count();
            if (isObligatoria && seleccionades == 0) {
                mostrarError("Si us plau, seleccioneu almenys una opció (pregunta obligatòria).");
                return false;
            }
        }
        return true;
    }

    /**
     * Extreu la resposta de l'usuari i la retorna en format String unificat.
     * @return String que conté la resposta serialitzada (o null si és buida/no contestada).
     */
    public String obtenirResposta() {
        if (preguntaActual == null) return null;
        String tipus = preguntaActual.getTipus();

        if (tipus.equals("TEXT") || tipus.equals("NUMERIC")) {
            String text;
            if (inputPrincipalText instanceof JTextArea) {
                text = ((JTextArea) inputPrincipalText).getText().trim();
            } else if (inputPrincipalText instanceof JTextField) {
                text = ((JTextField) inputPrincipalText).getText().trim();
            } else {
                return null;
            }
            return text.isEmpty() ? null : text;

        } else if (tipus.equals("NOORDENADAUNICA") || tipus.equals("ORDENADA")) {
            if (grupRadioButtons == null) return null;

            // Iterem sobre tots els botons del grup per trobar la selecció (més robust)
            for (Enumeration<AbstractButton> buttons = grupRadioButtons.getElements(); buttons.hasMoreElements();) {
                AbstractButton button = buttons.nextElement();
                if (button.isSelected()) {
                    if (tipus.equals("ORDENADA")) {
                        // Retorna la POSICIÓ (1-based), que es va assignar a l'ActionCommand
                        String seleccionada = button.getActionCommand();
                        int i = 1;
                        for (String s : preguntaActual.getOpcions()) {
                            if (s.equals(seleccionada)) {
                                return Integer.toString(i);
                            }
                            ++i;
                        }
                    } else {
                        // Retorna el text de l'opció per NOORDENADAUNICA
                        return button.getText();
                    }
                }
            }
            return null; // Cap opció seleccionada

        } else if (tipus.equals("NOORDENADAMULTIPLE")) {
            // Retorna la llista de texts de les CheckBoxes seleccionades, unida per comes
            List<String> selectedOptions = componentsResposta.entrySet().stream()
                    .filter(entry -> entry.getValue() instanceof JCheckBox && ((JCheckBox) entry.getValue()).isSelected())
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            // Si no hi ha opcions seleccionades, retorna null
            return selectedOptions.isEmpty() ? null : String.join("&", selectedOptions);
        }

        return null;
    }
    // =========================================================================
    // MÈTODES DE VISIBILITAT I UTILITAT
    // =========================================================================

    /**
     * Fa visible la finestra.
     */
    public void ferVisible() {
        SwingUtilities.invokeLater(() -> setVisible(true));
    }

    /**
     * Fa invisible la finestra.
     */
    public void ferInvisible() {
        SwingUtilities.invokeLater(() -> setVisible(false));
    }

    /**
     * Mostra un missatge d'error a l'usuari.
     */
    public void mostrarError(String missatge) {
        JOptionPane.showMessageDialog(this, missatge, "Error de Validació", JOptionPane.ERROR_MESSAGE);
    }
}