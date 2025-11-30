package presentacio.vistes; // CORRECCIÓN: Asumimos que VistaPantallaInicial está en el paquete 'vistes'

import presentacio.Controladors.CtrlVistaPantInicial;

import javax.swing.*;
import java.awt.*;

/**
 * Vista de la pantalla inicial con botones de Crear Cuenta, Iniciar Sesión,
 * Salir e Información, siguiendo la estética blanca/azul.
 */
public class VistaPantallaInicial extends JFrame {

    // Variable renombrada para mayor claridad, aunque se mantendrá ctrlVistaInicio
    // por consistencia con tu código anterior.
    private CtrlVistaPantInicial ctrlvistapantinicial;

    // Componentes de la interfaz
        private RoundJButton btnCrearCuenta;
    private RoundJButton btnIniciarSesion;
    private RoundJButton btnSalir;
    private JButton btnInformacion;

    // Constructor que recibe el controlador de vista
    public VistaPantallaInicial(CtrlVistaPantInicial ctrl) {
        this.ctrlvistapantinicial = ctrl;

        // Configuración básica de la ventana
        setTitle("Enquestes Fàcils");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        inicializarComponentes();

        pack(); // Ajusta el tamaño al contenido
        setLocationRelativeTo(null); // Centra la ventana
    }

    private void inicializarComponentes() {
        // Usamos BorderLayout para el panel principal para controlar las secciones (Norte/Centro/Sur)
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        // Dimensiones totales deseadas
        panelPrincipal.setPreferredSize(new Dimension(500, 650));

        // ---------------------------------------------
        // NORTE: Título y Subtítulo
        // ---------------------------------------------
        JPanel panelNorte = new JPanel();
        panelNorte.setBackground(Color.WHITE);
        panelNorte.setLayout(new BoxLayout(panelNorte, BoxLayout.Y_AXIS));
        panelNorte.setBorder(BorderFactory.createEmptyBorder(100, 0, 80, 0));

        JLabel lblTitulo = new JLabel("ENQUESTES FÀCILS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("Crear, Compartir i Respondre", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblSubtitulo.setForeground(Color.GRAY);
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelNorte.add(lblTitulo);
        panelNorte.add(Box.createRigidArea(new Dimension(0, 5)));
        panelNorte.add(lblSubtitulo);

        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRO: Botones de Acción Principales
        // ---------------------------------------------
        JPanel panelCentro = new JPanel();
        panelCentro.setBackground(Color.WHITE);
        panelCentro.setLayout(new BoxLayout(panelCentro, BoxLayout.Y_AXIS));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        // Inicialización de botones con la clase personalizada
         btnCrearCuenta = new RoundJButton("CREAR COMPTE", new Dimension(250,40));
         btnIniciarSesion = new RoundJButton("INICIAR SESSIÓ", new Dimension(250,40));
         btnSalir = new RoundJButton("SORTIR DE L'APLICACIÓ", new Dimension(250,40));

        // Centrar y añadir los botones
        // Cambio: Usamos el tipo RoundJButton para la matriz para ser más específicos.
        RoundJButton[] botones = {btnCrearCuenta, btnIniciarSesion, btnSalir};
        for (RoundJButton btn : botones) {
                 btn.setAlignmentX(Component.CENTER_ALIGNMENT);
                panelCentro.add(btn);
            panelCentro.add(Box.createRigidArea(new Dimension(0, 20)));
         }

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUR: Botón de Información
        // ---------------------------------------------
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSur.setBackground(Color.WHITE);
        panelSur.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        btnInformacion = new JButton("ⓘ INFORMACIÓ");
        btnInformacion.setForeground(new Color(52, 152, 219)); // Texto en azul
        btnInformacion.setBackground(Color.WHITE); // Fondo blanco
        btnInformacion.setBorderPainted(false); // Quitar borde
        btnInformacion.setFocusPainted(false); // Quitar foco
        btnInformacion.setFont(new Font("SansSerif", Font.ITALIC, 12));

        panelSur.add(btnInformacion);

        panelPrincipal.add(panelSur, BorderLayout.SOUTH);

        this.setContentPane(panelPrincipal);

        // Asignar los listeners al final
        asignarListeners(); // Descomentamos la llamada
    }

    // Conecta las acciones de los botones con los métodos del controlador
    private void asignarListeners() { // Descomentamos la función
        btnCrearCuenta.addActionListener(e -> ctrlvistapantinicial.crearComptePulsat());
        btnIniciarSesion.addActionListener(e -> ctrlvistapantinicial.iniciarSessioPulsat());
        btnSalir.addActionListener(e -> ctrlvistapantinicial.sortirPulsat());
        btnInformacion.addActionListener(e -> ctrlvistapantinicial.mostrarInformacioPulsat());
    }

    // Métodos de visibilidad
    public void hacerVisible() {
        setVisible(true);
    }

    public void hacerInvisible() {
        setVisible(false);
    }
}
