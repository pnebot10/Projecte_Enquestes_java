package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaCanviarDescripcio;


/**
 * Vista simple per canviar la descripció d'una enquesta.
 * Conté una àrea de text per a la descripció, un botó per aplicar el canvi i un botó per tornar enrere.
 */
public class VistaCanviarDescripcio extends JFrame {

    private final CtrlVistaCanviarDescripcio ctrlVista;

    // Components de la vista
    private final JTextArea txtNovaDescripcio = new JTextArea(10, 40); // 10 files per a descripció
    private final RoundJButton btnAplicarCanvi = new RoundJButton("Aplicar Canvi", new Dimension(200, 40));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 40));

    /**
     * Constructor.
     * @param ctrl El controlador d'aquesta vista.
     */
    public VistaCanviarDescripcio(CtrlVistaCanviarDescripcio ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Canviar Descripció de l'Enquesta: " + ctrl.getEnquestaNom());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(40, 50, 40, 50));

        // ---------------------------------------------
        // CENTRE: Formulari de Canvi
        // ---------------------------------------------

        JPanel panelFormulari = new JPanel();
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setOpaque(false);

        // Títol
        JLabel lblTitol = new JLabel("Modificar Descripció de l'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFormulari.add(lblTitol);
        panelFormulari.add(Box.createVerticalStrut(25));

        // Etiqueta del camp
        JLabel lblNouDescripcio = new JLabel("Nova Descripció:", SwingConstants.LEFT);
        lblNouDescripcio.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblNouDescripcio.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblNouDescripcio);
        panelFormulari.add(Box.createVerticalStrut(5));

        // Àrea de text (amb ScrollPane)
        txtNovaDescripcio.setText(ctrlVista.getDescripcioActual()); // Pre-carregar la descripció actual
        txtNovaDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtNovaDescripcio.setLineWrap(true);
        txtNovaDescripcio.setWrapStyleWord(true);
        txtNovaDescripcio.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding intern

        JScrollPane scrollPane = new JScrollPane(txtNovaDescripcio);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, scrollPane.getPreferredSize().height));

        panelFormulari.add(scrollPane);
        panelFormulari.add(Box.createVerticalStrut(30));

        panelPrincipal.add(panelFormulari, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botons d'Acció
        // ---------------------------------------------

        JPanel panelBotons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelBotons.setOpaque(false);

        // Estil dels botons
        Font btnFont = new Font("SansSerif", Font.BOLD, 16);
        btnAplicarCanvi.setFont(btnFont);
        btnTornarEnrere.setFont(btnFont);

        panelBotons.add(btnTornarEnrere);
        panelBotons.add(btnAplicarCanvi);

        panelPrincipal.add(panelBotons, BorderLayout.SOUTH);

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
        btnAplicarCanvi.addActionListener(e -> ctrlVista.aplicarCanviPulsat(txtNovaDescripcio.getText()));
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
