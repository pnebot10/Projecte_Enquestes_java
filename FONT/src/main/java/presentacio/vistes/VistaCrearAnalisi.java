package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ItemEvent;
import presentacio.Controladors.CtrlVistaCrearAnalisi;

// Assumirem que RoundJButton i RoundJButtonRed existeixen i són accessibles.

public class VistaCrearAnalisi extends JFrame {

    private final CtrlVistaCrearAnalisi ctrlVista;

    // Components de configuració
    private JComboBox<String> cmbMetrica;
    private JComboBox<String> cmbCriteriClusters;
    private JSpinner spNumClusters;
    private JPanel panelSpinnerWrapper; // Panell per embolicar el spinner i controlar la visibilitat

    // Botons
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 45));
    private final RoundJButton btnCrearAnalisi = new RoundJButton("Crear Anàlisi", new Dimension(200, 45));

    private final String enquestaNom;

    /**
     * Constructor.
     * @param ctrl El controlador de la vista.
     * @param enquestaNom El nom de l'enquesta que s'està configurant per analitzar.
     */
    public VistaCrearAnalisi(CtrlVistaCrearAnalisi ctrl, String enquestaNom) {
        this.ctrlVista = ctrl;
        this.enquestaNom = enquestaNom;

        setTitle("Configurar Anàlisi - " + enquestaNom);
        setResizable(false);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setPreferredSize(new Dimension(650, 450));
        panelPrincipal.setBorder(new EmptyBorder(30, 30, 30, 30));

        // ---------------------------------------------
        // NORD: Títol
        // ---------------------------------------------
        JLabel lblTitol = new JLabel("Configurar Paràmetres d'Anàlisi", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Opcions de Configuració
        // ---------------------------------------------
        JPanel panelConfig = new JPanel(new GridLayout(2, 1, 20, 20)); // 2 files per a les dues seccions
        panelConfig.setOpaque(false);
        panelConfig.setBorder(new EmptyBorder(30, 0, 30, 0));

        // --- 1. Mètrica de Distància ---
        JPanel panelMetrica = crearPanelOpcio("Mètrica de Distància:");
        cmbMetrica = new JComboBox<>(new String[] {
                "distancia euclediana",
                "distancia manhattan"
        });
        cmbMetrica.setSelectedItem("distancia euclediana"); // Opció per defecte
        panelMetrica.add(cmbMetrica);

        // --- 2. Criteri de Clústers ---
        JPanel panelCriteri = crearPanelOpcio("Criteri de Selecció de Clústers:");
        cmbCriteriClusters = new JComboBox<>(new String[] {
                "nombre optim de clusters",
                "nombre de clusters amb millor qualitat",
                "nombre de clusters específic"
        });

        // JSpinner per a la selecció específica
        spNumClusters = new JSpinner(new SpinnerNumberModel(2, 2, 100, 1)); // Mínim 2 clústers
        spNumClusters.setFont(new Font("SansSerif", Font.PLAIN, 14));

        panelSpinnerWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelSpinnerWrapper.setOpaque(false);
        panelSpinnerWrapper.add(new JLabel("Número de Clústers:"));
        spNumClusters.setPreferredSize(new Dimension(80, 25));
        panelSpinnerWrapper.add(spNumClusters);

        // Inicialment, el spinner està ocult
        panelSpinnerWrapper.setVisible(false);

        panelCriteri.add(cmbCriteriClusters);
        panelCriteri.add(panelSpinnerWrapper); // Afegim el wrapper al panell de criteri

        // Afegir les seccions al panell central
        panelConfig.add(panelMetrica);
        panelConfig.add(panelCriteri);

        panelPrincipal.add(panelConfig, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botons d'Acció
        // ---------------------------------------------
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);

        btnTornarEnrere.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnCrearAnalisi.setFont(new Font("SansSerif", Font.BOLD, 16));

        panelSud.add(btnTornarEnrere);
        panelSud.add(btnCrearAnalisi);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // ---------------------------------------------
        // Assignar Listeners
        // ---------------------------------------------
        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /**
     * Mètode auxiliar per crear un panell amb títol per a cada opció.
     */
    private JPanel crearPanelOpcio(String titol) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15),
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1)
        ));

        JLabel lblTitol = new JLabel(titol);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblTitol.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblTitol.setBorder(new EmptyBorder(0, 0, 10, 0));

        panel.add(lblTitol);
        return panel;
    }

    /**
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        // Listener per als botons
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
        btnCrearAnalisi.addActionListener(e -> processarCreacioAnalisi());

        // Listener per al ComboBox de criteris de clústers
        cmbCriteriClusters.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String selected = (String) e.getItem();
                // Mostra el spinner només si l'opció específica està seleccionada
                boolean isSpecific = selected.equals("nombre de clusters específic");
                panelSpinnerWrapper.setVisible(isSpecific);

                // Actualitzar el layout del panell de criteri per al canvi de visibilitat
                panelSpinnerWrapper.getParent().revalidate();
                panelSpinnerWrapper.getParent().repaint();
            }
        });
    }

    /**
     * Recull les dades de la vista i les passa al controlador.
     */
    private void processarCreacioAnalisi() {
        String metrica = (String) cmbMetrica.getSelectedItem();
        String criteri = (String) cmbCriteriClusters.getSelectedItem();
        Integer numClusters = null;

        if (criteri.equals("nombre de clusters específic")) {
            try {
                // Obté el valor del spinner
                numClusters = (Integer) spNumClusters.getValue();
                if (numClusters == null || numClusters < 2) {
                    throw new IllegalArgumentException("El número de clústers ha de ser 2 o superior.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Número de clústers no vàlid: " + ex.getMessage(), "Error de Dades", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        ctrlVista.crearAnalisiPulsat(metrica, criteri, numClusters);
    }

    /**
     * Fa visible la vista.
     */
    public void ferVisible() {
        // La vista no necessita recarregar dades, només mostrar-se.
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }

}