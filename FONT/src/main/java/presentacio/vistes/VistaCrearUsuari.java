package presentacio.vistes;

import presentacio.Controladors.CtrlVistaCrearUsuari;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;

/**
 * Vista per a la creació d'un nou compte d'usuari (Registre).
 * Inclou camps per a nom d'usuari i contrasenya.
 */
public class VistaCrearUsuari extends JFrame {

    private CtrlVistaCrearUsuari ctrlVistaCrearUsuari;

    // Components de la interfície
    private JTextField txtNomUsuari;
    private JPasswordField txtContrasenya;
    private RoundJButton btnCrearCompte;
    private RoundJButton btnTornar; // RoundJButton

    // Constructor que recibe el controlador de vista
    public VistaCrearUsuari(CtrlVistaCrearUsuari ctrl) {
        this.ctrlVistaCrearUsuari = ctrl;

        // Configuración básica de la ventana
        setTitle("Crear Nou Compte");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        inicialitzarComponents();

        pack(); // Ajusta el tamaño al contenido
        setLocationRelativeTo(null); // Centra la ventana
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(450, 450));
        panelPrincipal.setBorder(new EmptyBorder(50, 50, 50, 50));

        // ---------------------------------------------
        // NORTE: Título
        // ---------------------------------------------
        JLabel lblTitol = new JLabel("NOU COMPTE", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219)); // Azul
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRO: Formulari
        // ---------------------------------------------
        JPanel panelFormulari = new JPanel();
        panelFormulari.setBackground(Color.WHITE);
        // Usamos BoxLayout vertical para organizar etiquetas y campos
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setBorder(new EmptyBorder(30, 0, 30, 0));

        // --- Nom d'Usuari ---
        JLabel lblNomUsuari = new JLabel("Nom d'Usuari:");
        lblNomUsuari.setFont(new Font("SansSerif", Font.BOLD, 12));
        // CAMBIO: Usamos CENTER_ALIGNMENT para que se alinee visualmente con el campo
        lblNomUsuari.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtNomUsuari = new JTextField(20);
        txtNomUsuari.setMaximumSize(new Dimension(250, 30)); // Ancho fijo para centrarlo bien

        panelFormulari.add(lblNomUsuari);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulari.add(txtNomUsuari);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- Contrasenya ---
        JLabel lblContrasenya = new JLabel("Contrasenya:");
        lblContrasenya.setFont(new Font("SansSerif", Font.BOLD, 12));
        // CAMBIO: Usamos CENTER_ALIGNMENT
        lblContrasenya.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtContrasenya = new JPasswordField(20);
        txtContrasenya.setMaximumSize(new Dimension(250, 30));

        panelFormulari.add(lblContrasenya);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulari.add(txtContrasenya);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 30)));

        // --- Botón Crear Compte ---
        btnCrearCompte = new RoundJButton("CREAR COMPTE", new Dimension(250,40));
        btnCrearCompte.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCrearCompte.setMaximumSize(new Dimension(250, 40)); // Aseguramos el mismo tamaño

        panelFormulari.add(btnCrearCompte);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 15)));

        // --- Botón Tornar Enrere (Movido al panel central) ---
        btnTornar = new RoundJButton("TORNAR ENRERE", new Dimension(250,40));
        btnTornar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnTornar.setMaximumSize(new Dimension(250, 40)); // Aseguramos el mismo tamaño
        // CAMBIO DE ESTILO: Hacemos que tenga el mismo estilo que CREAR COMPTE
        // El estilo azul se aplica por defecto al RoundJButton si no se sobreescribe
        // Opcional: si quieres un estilo diferente, lo establecerías aquí.
        // Lo dejamos por defecto para que sea azul y del mismo tamaño

        panelFormulari.add(btnTornar);

        panelPrincipal.add(panelFormulari, BorderLayout.CENTER);

        // El panel SUR original ya no es necesario, ya que movimos el botón al CENTRO.
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
    }

    private void asignarListeners() {
        // Enlazamos las acciones de los botones a los métodos del controlador.
        btnCrearCompte.addActionListener(e -> ctrlVistaCrearUsuari.crearComptePulsat(
                txtNomUsuari.getText(),
                String.valueOf(txtContrasenya.getPassword())
        ));
        btnTornar.addActionListener(e -> ctrlVistaCrearUsuari.tornarPulsat());
    }

    // Métodos de visibilidad
    public void ferVisible() {
        setVisible(true);
        limpiarCampos();
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error al Crear Usuario", JOptionPane.ERROR_MESSAGE);
    }

    public void ferInvisible() {
        setVisible(false);
        dispose();
    }
    public void limpiarCampos() {
        if (txtNomUsuari != null) {
            txtNomUsuari.setText(""); // Limpia el campo de nombre de usuario
        }
        if (txtContrasenya != null) {
            txtContrasenya.setText(""); // Limpia el campo de contraseña
        }
    }
}
