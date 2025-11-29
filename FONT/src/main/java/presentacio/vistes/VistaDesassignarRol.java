package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaDesassignarRol;


/**
 * Vista simple per assignar un rol (Modificador o Respondent) a un usuari
 * per a una enquesta específica.
 */
public class VistaDesassignarRol extends JFrame {

    private  CtrlVistaDesassignarRol ctrlVista;

    // Components de la vista
    private final JTextField txtUsername = new JTextField(30);
    private final JComboBox<String> cmbRol;
    private final RoundJButton btnAplicarCanvi = new RoundJButton("Desassignar Rol", new Dimension(200, 40));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(200, 40));

    /**
     * Constructor.
     * @param ctrl El controlador d'aquesta vista.
     */
    public VistaDesassignarRol(CtrlVistaDesassignarRol ctrl) {
        this.ctrlVista = ctrl;

        // Inicialització del ComboBox amb les opcions demanades
        String[] rols = {"MODIFICADOR", "RESPONDENT"};
        this.cmbRol = new JComboBox<>(rols);

        setTitle("Desssignar Rol a l'Enquesta: " + ctrl.getEnquestaNom());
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
        // CENTRE: Formulari d'Assignació de Rol
        // ---------------------------------------------

        JPanel panelFormulari = new JPanel();
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setOpaque(false);

        // Títol
        JLabel lblTitol = new JLabel("Dessignar Rol a Usuari", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFormulari.add(lblTitol);
        panelFormulari.add(Box.createVerticalStrut(30));

        // --- Grup 1: Username ---
        JLabel lblUsername = new JLabel("Nom d'Usuari (Username):", SwingConstants.LEFT);
        lblUsername.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblUsername);
        panelFormulari.add(Box.createVerticalStrut(5));

        txtUsername.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, txtUsername.getPreferredSize().height));
        panelFormulari.add(txtUsername);
        panelFormulari.add(Box.createVerticalStrut(20));

        // --- Grup 2: Rol ---
        JLabel lblRol = new JLabel("Selecciona el Rol a desssignar:", SwingConstants.LEFT);
        lblRol.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblRol.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelFormulari.add(lblRol);
        panelFormulari.add(Box.createVerticalStrut(5));

        cmbRol.setFont(new Font("SansSerif", Font.PLAIN, 16));
        cmbRol.setBackground(Color.WHITE);
        cmbRol.setMaximumSize(new Dimension(Integer.MAX_VALUE, cmbRol.getPreferredSize().height));
        panelFormulari.add(cmbRol);
        panelFormulari.add(Box.createVerticalGlue()); // Espai per empènyer els botons avall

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
        btnAplicarCanvi.addActionListener(e -> {
            String username = txtUsername.getText();
            String rol = (String) cmbRol.getSelectedItem();
            ctrlVista.desassignarRolPulsat(username, rol);
        });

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
        dispose(); // Opcional: allibera els recursos
    }
}