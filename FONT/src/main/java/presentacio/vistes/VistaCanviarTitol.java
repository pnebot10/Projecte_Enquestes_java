package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaCanviarTitol;


/**
 * Vista simple per canviar el títol d'una enquesta.
 * Conté un camp de text, un botó per aplicar el canvi i un botó per tornar enrere.
 */
public class VistaCanviarTitol extends JFrame {

    private final CtrlVistaCanviarTitol ctrlVista;

    // Components de la vista
    private final JTextField txtNouTitol = new JTextField(40);
    private final RoundJButton btnAplicarCanvi = new RoundJButton("Aplicar Canvi", new Dimension(200, 40));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 40));
    private JLabel lblTitolActual;

    /**
     * Constructor.
     * @param ctrl El controlador d'aquesta vista.
     */
    public VistaCanviarTitol(CtrlVistaCanviarTitol ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Canviar Títol de l'Enquesta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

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
        JLabel lblTitol = new JLabel("Modificar Títol de l'Enquesta", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFormulari.add(lblTitol);
        panelFormulari.add(Box.createVerticalStrut(25));

        // Títol Actual (Informatiu)
        JLabel lblTitolActual = new JLabel("Títol actual: " + ctrlVista.getEnquestaNomActual(), SwingConstants.LEFT);
        lblTitolActual.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblTitolActual.setForeground(new Color(100, 100, 100));
        lblTitolActual.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblTitolActual);
        panelFormulari.add(Box.createVerticalStrut(15));

        // Etiqueta del camp
        JLabel lblNouTitol = new JLabel("Nou Títol:", SwingConstants.LEFT);
        lblNouTitol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblNouTitol.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblNouTitol);
        panelFormulari.add(Box.createVerticalStrut(5));

        // Camp de text
        txtNouTitol.setText(ctrlVista.getEnquestaNomActual()); // Pre-carregar el títol actual
        txtNouTitol.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtNouTitol.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtNouTitol.setMaximumSize(new Dimension(Integer.MAX_VALUE, txtNouTitol.getPreferredSize().height));
        panelFormulari.add(txtNouTitol);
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
        btnAplicarCanvi.addActionListener(e -> ctrlVista.aplicarCanviPulsat(txtNouTitol.getText()));
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
    }

    /**
     * Fa visible la vista.
     */
    public void ferVisible() {
        inicialitzarComponents();
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}
