package presentacio.vistes;

import presentacio.Controladors.CtrlVistaMenu;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
/**
 * Vista principal del menú de l'aplicació.
 * <p>
 * Aquesta finestra es mostra un cop l'usuari ha iniciat sessió correctament i
 * permet accedir a les principals funcionalitats del sistema:
 * gestió d'enquestes, gestió de respostes, anàlisi d'enquestes i tancament de sessió.
 * <p>
 * Cada acció delega la lògica corresponent al controlador
 * {@link presentacio.Controladors.CtrlVistaMenu}.
 */
public class VistaMenu extends JFrame {

    // Componentes de la interfaz
    /** Botó per accedir a la vista de gestió d'enquestes. */
    private RoundJButton btnEnquestes;
    /** Botó per accedir a la vista de gestió de respostes. */
    private RoundJButton btnRespostes;
    /** Botó per accedir a la vista d'anàlisi d'enquestes. */
    private RoundJButton btnAnalisi;
    /** Botó per tancar la sessió i tornar a la gestió d'usuaris. */
    private RoundJButtonRed btnTancaSessio;

    /**
     Constructor de la vista que rep el controlador de la vista.
     */
    public VistaMenu() {

        setTitle("Menú Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null); // Centra la ventana
    }
    /**

     Inicialitza i configura tots els components de la interfície d'usuari.
     */
    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------------------------------------------
        // NORTE: Título y Botón Tanca Sessio
        // Usamos GridBagLayout para centrar el título con el botón a la derecha
        // ---------------------------------------------
        JPanel panellsuperior = new JPanel(new GridBagLayout());
        panellsuperior.setOpaque(false); // Transparente para que se vea el fondo blanco

        GridBagConstraints gbc = new GridBagConstraints();

        //centrat titol
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        spacer.setPreferredSize(new Dimension(120, 30));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0; // No toma peso
        gbc.anchor = GridBagConstraints.WEST;
        panellsuperior.add(spacer, gbc);

        // titol central
        JLabel lblTitol = new JLabel("MENÚ PRINCIPAL", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219)); // Azul

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // Le da todo el peso horizontal para que se expanda y centre su contenido
        gbc.anchor = GridBagConstraints.CENTER;
        panellsuperior.add(lblTitol, gbc);

        // tanca sessio
        btnTancaSessio = new RoundJButtonRed("Tanca Sessió", new Dimension(120, 30));
        // No necesitamos setPreferredSize ya que lo pasamos en el constructor
        btnTancaSessio.setFont(new Font("SansSerif", Font.PLAIN, 12));

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.0; // No toma peso
        gbc.anchor = GridBagConstraints.EAST;
        panellsuperior.add(btnTancaSessio, gbc);

        panelPrincipal.add(panellsuperior, BorderLayout.NORTH);

        // botons navegacio
        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));

        Dimension buttonSize = new Dimension(350, 70);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 18);

        // botons principals
        btnEnquestes = new RoundJButton("Enquestes", new Dimension(250,40));
        btnEnquestes.setFont(buttonFont);
        btnEnquestes.setMaximumSize(buttonSize);
        btnEnquestes.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnRespostes = new RoundJButton("Respostes", new Dimension(250,40));
        btnRespostes.setFont(buttonFont);
        btnRespostes.setMaximumSize(buttonSize);
        btnRespostes.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnAnalisi = new RoundJButton("Anàlisi d'enquestes", new Dimension(250,40));
        btnAnalisi.setFont(buttonFont);
        btnAnalisi.setMaximumSize(buttonSize);
        btnAnalisi.setAlignmentX(Component.CENTER_ALIGNMENT);

        // afegir botons
        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico superior
        panelMenu.add(btnEnquestes);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 30)));
        panelMenu.add(btnRespostes);
        panelMenu.add(Box.createRigidArea(new Dimension(0, 30)));
        panelMenu.add(btnAnalisi);
        panelMenu.add(Box.createVerticalGlue()); // Espacio elástico inferior

        JPanel wrapperCentro = new JPanel(new GridBagLayout());
        wrapperCentro.setBackground(Color.WHITE);
        wrapperCentro.add(panelMenu);

        panelPrincipal.add(wrapperCentro, BorderLayout.CENTER);

        // ---------------------------------------------
        // Contenido final y Listeners
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
    }
    /**

     Assigna els escoltadors (listeners) d'esdeveniments per als botons

     i els enllaça als mètodes corresponents del controlador de la vista.
     */

    private void asignarListeners() {
        btnEnquestes.addActionListener(e -> CtrlVistaMenu.getInstance().menuEnquestesPulsat());
        btnRespostes.addActionListener(e -> CtrlVistaMenu.getInstance().menuRespostesPulsat());
        btnAnalisi.addActionListener(e -> CtrlVistaMenu.getInstance().menuAnalisiPulsat());
        btnTancaSessio.addActionListener(e -> CtrlVistaMenu.getInstance().tancarSessio());
    }

    /**

     Fa visible la vista.
     */

    public void ferVisible() {
        setVisible(true);
    }
    /**

     Oculta la vista.
     */

    public void ferInvisible() {
        setVisible(false);
    }
}