package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

import dto.EnquestaDTO;
import presentacio.Controladors.CtrlVistaExportarEnquesta;

public class VistaExportarEnquesta extends JFrame {

    private final CtrlVistaExportarEnquesta ctrlVista;

    private JPanel panelLlistaEnquestes;
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(250, 40));

    private String enquestaIdSeleccionada = null;

    /**
     * Constructor.
     * @param ctrl El controlador d'exportació.
     */
    public VistaExportarEnquesta(CtrlVistaExportarEnquesta ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Exportar Enquesta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250)); // Fons suau
        panelPrincipal.setPreferredSize(new Dimension(1000, 650)); // Més ample per la nova disposició
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // ---------------------------------------------
        // NORD: Títol
        // ---------------------------------------------
        JLabel lblTitol = new JLabel("Selecciona Enquesta i Defineix la Ubicació d'Exportació", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Llista Desplaçable d'Enquestes
        // ---------------------------------------------

        panelLlistaEnquestes = new JPanel();
        panelLlistaEnquestes.setLayout(new BoxLayout(panelLlistaEnquestes, BoxLayout.Y_AXIS)); // Vertical
        panelLlistaEnquestes.setBackground(Color.WHITE);
        panelLlistaEnquestes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaEnquestes);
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
        btnTornarEnrere.setPreferredSize(new Dimension(200, 45));
        panelSud.add(btnTornarEnrere);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // ---------------------------------------------
        // Assignar Listeners
        // ---------------------------------------------
        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /**
     * Crida al controlador per obtenir les enquestes i crea un botó per a cadascuna.
     */
    private void carregarEnquestes() {
        panelLlistaEnquestes.removeAll();

        List<EnquestaDTO> enquestes = ctrlVista.obtenirEnquestesPerSeleccio();

        if (enquestes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("No s'han trobat enquestes per exportar", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(new Color(150, 150, 150));
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblNoTrobades);
            panelLlistaEnquestes.add(wrapper);

        } else {
            for (EnquestaDTO enquesta : enquestes) {
                crearBotoEnquesta(enquesta);
            }
        }

        panelLlistaEnquestes.add(Box.createVerticalGlue());
        panelLlistaEnquestes.revalidate();
        panelLlistaEnquestes.repaint();
    }

    /**
     * Crea un component visual per a una enquesta seleccionable amb dos camps de text (Path i Nom Fitxer).
     */
    private void crearBotoEnquesta(EnquestaDTO enquesta) {
        JPanel panelEnquesta = new JPanel(new BorderLayout(15, 0));
        panelEnquesta.setOpaque(false);
        panelEnquesta.setMaximumSize(new Dimension(950, 100)); // Més ample
        panelEnquesta.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(8, 0, 8, 0),
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1)
        ));

        // 1. Descripció (a l'esquerra)
        JLabel lblDescripcio = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcio.setPreferredSize(new Dimension(250, 60));
        lblDescripcio.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelEnquesta.add(lblDescripcio, BorderLayout.WEST);

        // 2. Camps de Text per a Path i Nom Fitxer (al centre)
        JPanel panelInputs = new JPanel();
        panelInputs.setLayout(new GridLayout(2, 2, 10, 5)); // 2 files, 2 columnes
        panelInputs.setOpaque(false);
        panelInputs.setBorder(new EmptyBorder(10, 0, 10, 0));

        // Path (Directori)
        JTextField txtPath = new JTextField(System.getProperty("user.home") + "/Desktop");
        txtPath.setFont(new Font("SansSerif", Font.PLAIN, 12));
        txtPath.setForeground(Color.GRAY);
        txtPath.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));

        // Nom del Fitxer
        String suggestedFileName = enquesta.getNom().replaceAll("[^a-zA-Z0-9_\\s-]", "").replaceAll("\\s+", "_");
        JTextField txtFileName = new JTextField(suggestedFileName);
        txtFileName.setFont(new Font("SansSerif", Font.PLAIN, 12));
        txtFileName.setForeground(Color.GRAY);
        txtFileName.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));

        panelInputs.add(new JLabel("  Ruta del Directori (Path):"));
        panelInputs.add(new JLabel("  Nom del Fitxer:"));
        panelInputs.add(txtPath);
        panelInputs.add(txtFileName);

        panelEnquesta.add(panelInputs, BorderLayout.CENTER);

        // 3. Botó d'Exportació (a la dreta)
        RoundJButton btnExportar = new RoundJButton("Exportar", new Dimension(110, 35));
        btnExportar.setFont(new Font("SansSerif", Font.BOLD, 14));

        // Listener per a l'exportació
        btnExportar.addActionListener(e -> {
            // Obtenim els dos valors separats i cridem al controlador
            String directori = txtPath.getText();
            String fitxer = txtFileName.getText();
            ctrlVista.exportarEnquestaPulsat(enquesta.getId(), enquesta.getNom(), directori, fitxer);
        });

        JPanel panelBotoWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 30)); // Alineat al mig vertical
        panelBotoWrapper.setOpaque(false);
        panelBotoWrapper.add(btnExportar);

        panelEnquesta.add(panelBotoWrapper, BorderLayout.EAST);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panelEnquesta);

        panelLlistaEnquestes.add(wrapper);
    }

    /**
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
    }

    /**
     * Fa visible la vista i carrega les enquestes just abans.
     */
    public void ferVisible() {
        carregarEnquestes();
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}
