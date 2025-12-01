package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaMostrarAnalisi;

// Assumirem que RoundJButton existeix i és accessible.

/**
 * Vista per mostrar els resultats d'un anàlisi de clustering, permetent
 * seleccionar quins atributs específics visualitzar.
 */
public class VistaMostrarAnalisi extends JFrame {

    private final CtrlVistaMostrarAnalisi ctrlVista;
    private final String enquestaNom;

    // Opcions de visualització (constants per al JComboBox)
    public static final String OPCIO_ANALISI_COMPLET = "Anàlisi Complet (Membres, Perfils, Representant, Qualitat)";
    public static final String OPCIO_MEMBRES = "Membres dels Clusters";
    public static final String OPCIO_REPRESENTANTS = "Usuaris Representatius de cada Cluster";
    public static final String OPCIO_PERFILS = "Perfils dels Clusters";
    public static final String OPCIO_QUALITAT = "Qualitat del Clustering";

    private final String[] OPCIONS_VISUALITZACIO = {
            OPCIO_ANALISI_COMPLET,
            OPCIO_MEMBRES,
            OPCIO_REPRESENTANTS,
            OPCIO_PERFILS,
            OPCIO_QUALITAT
    };

    // Components
    private JComboBox<String> cmbVisualitzacio;
    private JTextArea txtResultat;
    private final RoundJButton btnTornarEnrere = new RoundJButton("Tornar Enrere", new Dimension(200, 45));


    /**
     * Constructor.
     * @param ctrl El controlador de la vista.
     * @param enquestaNom El nom de l'enquesta l'anàlisi de la qual es mostra.
     */
    public VistaMostrarAnalisi(CtrlVistaMostrarAnalisi ctrl, String enquestaNom) {
        this.ctrlVista = ctrl;
        this.enquestaNom = enquestaNom;

        setTitle("Resultats d'Anàlisi - " + enquestaNom);
        setResizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------------------------------------------
        // NORD: Títol i Selecció
        // ---------------------------------------------
        JPanel panelNord = new JPanel(new BorderLayout(15, 10));
        panelNord.setOpaque(false);

        JLabel lblTitol = new JLabel("Resultats del Clustering per a " + enquestaNom, SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelNord.add(lblTitol, BorderLayout.NORTH);

        // Selecció de visualització
        JPanel panelSeleccio = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelSeleccio.setOpaque(false);

        panelSeleccio.add(new JLabel("Selecciona Què Mostrar:"));
        cmbVisualitzacio = new JComboBox<>(OPCIONS_VISUALITZACIO);
        cmbVisualitzacio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panelSeleccio.add(cmbVisualitzacio);

        panelNord.add(panelSeleccio, BorderLayout.CENTER);
        panelPrincipal.add(panelNord, BorderLayout.NORTH);


        // ---------------------------------------------
        // CENTRE: Àrea de Text per Resultats
        // ---------------------------------------------
        txtResultat = new JTextArea();
        txtResultat.setEditable(false);
        // Use Monospaced font for clean, column-aligned output
        txtResultat.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtResultat.setBackground(Color.WHITE);
        txtResultat.setBorder(new EmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(txtResultat);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botó Tornar Enrere
        // ---------------------------------------------
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);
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
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        // Listener per canviar el contingut en seleccionar una opció
        cmbVisualitzacio.addActionListener(e -> {
            String selected = (String) cmbVisualitzacio.getSelectedItem();
            ctrlVista.actualitzarVista(selected);
        });

        // Listener per al botó de tornada
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
    }

    /**
     * Mètode cridat pel controlador per actualitzar el text de resultats.
     * @param resultat La cadena de text formatada.
     */
    public void mostrarResultat(String resultat) {
        txtResultat.setText(resultat);
        // Desplaça al principi quan el contingut es recarrega
        txtResultat.setCaretPosition(0);
    }

    /**
     * Fa visible la vista.
     */
    public void ferVisible() {
        // Quan la vista es fa visible, assegura't que l'opció per defecte es carrega
        if (cmbVisualitzacio.getItemCount() > 0) {
            ctrlVista.actualitzarVista((String) cmbVisualitzacio.getSelectedItem());
        }
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}