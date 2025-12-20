package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaGestioUsuari;

/**
 * VistaGestioUsuari és la finestra principal de gestió d'usuari.
 * <p>
 * Conté quatre pantalles diferents gestionades amb un {@link CardLayout}:
 * <ul>
 *     <li>Pantalla inicial (INICIAL): menú amb accés a login, creació d'usuari, informació i sortir.</li>
 *     <li>Pantalla de login (LOGIN): permet iniciar sessió amb nom d'usuari i contrasenya.</li>
 *     <li>Pantalla de creació d'usuari (CREAR): permet crear un nou compte d'usuari, assignat nom d'usuari i contrasenya.</li>
 *     <li>Pantalla d'informació (INFORMACIO): mostra informació sobre l'aplicació i l'equip.</li>
 * </ul>
 * La navegació entre pantalles es fa mitjançant el controlador
 * {@link CtrlVistaGestioUsuari}.
 */
public class VistaGestioUsuari extends JFrame {
    /** Layout per gestionar les diferents pantalles */
    private CardLayout cardLayout = new CardLayout();
    /** Panell contenidor de totes les pantalles*/
    private JPanel panellCards = new JPanel(cardLayout);

    // atributs fer login
    /** Camp de text per al nom d'usuari a la pantalla de login. */
    private JTextField txtNomUsuariLogin;
    /** Camp de contrasenya a la pantalla de login. */
    private JPasswordField txtContrasenyaLogin;
    /** Boto per confirmar l'inici de sessio. */
    private RoundJButton btnLogin;
    /** Boto per tornar a la pantalla inicial des de login. */
    private RoundJButtonRed btnTornarLogin;

    // atributs crear nou usuari
    /** Camp de text per al nom d'usuari a la pantalla de creacio. */
    private JTextField txtNomUsuariCrear;
    /** Camp de contrasenya a la pantalla de creacio. */
    private JPasswordField txtContrasenyaCrear;
    /** Boto per crear un nou compte d'usuari. */
    private RoundJButton btnCrearCompte;
    /** Boto per tornar a la pantalla inicial des de creacio d'usuari. */
    private RoundJButtonRed btnTornarCrear;

    // PANELS
    /** Panell de la pantalla inicial. */
    private JPanel panellInicial;
    /** Panell de la pantalla de login. */
    private JPanel panellLogin;
    /** Panell de la pantalla de creacio d'usuari. */
    private JPanel panellCrear;
    /** Panell de la pantalla d'informacio. */
    private JPanel panellInformacio;

    /** Identificador de la card de la pantalla inicial. */
    public static final String CARD_INICIAL = "INICIAL";
    /** Identificador de la card de la pantalla de login. */
    public static final String CARD_LOGIN = "LOGIN";
    /** Identificador de la card de la pantalla de creacio d'usuari. */
    public static final String CARD_CREAR = "CREAR";
    /** Identificador de la card de la pantalla d'informacio. */
    public static final String CARD_INFORMACIO = "INFORMACIO";

    /** Botó d'acces a la pantalla d'informacio des de la pantalla inicial. */
    private JButton btnInformacio;

    /**
     * Crea una nova instància de la vista de gestió d'usuari.
     */
    public VistaGestioUsuari() {
        inicialitzar();
    }

    /**
     * Inicialitza la finestra principal i totes les pantalles:
     * pantalla inicial, login, creació d'usuari i informació.
     * Configura també el contenidor amb {@link CardLayout}.
     */
    private void inicialitzar() {
        setTitle("Gestió d'Usuari");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        crearPantallaInicial();
        crearPantallaLogin();
        crearPantallaCrearUsuari();
        crearPantallaInformacio();

        panellCards.add(panellInicial, CARD_INICIAL);
        panellCards.add(panellLogin, CARD_LOGIN);
        panellCards.add(panellCrear, CARD_CREAR);
        panellCards.add(panellInformacio, CARD_INFORMACIO);
        setContentPane(panellCards);
    }

    /**
     * Crea i configura la pantalla inicial de la vista.
     */
    private void crearPantallaInicial() {
        panellInicial = new JPanel(new BorderLayout());
        panellInicial.setBackground(Color.WHITE);
        panellInicial.setPreferredSize(new Dimension(500, 650));

        //titol i subtitol de la vista
        JPanel panelaux = new JPanel();
        panelaux.setBackground(Color.WHITE);
        panelaux.setLayout(new BoxLayout(panelaux, BoxLayout.Y_AXIS));
        panelaux.setBorder(BorderFactory.createEmptyBorder(100, 0, 80, 0));

        JLabel lblTitulo = new JLabel("EnQ - Analitzador d'enquestes", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        lblTitulo.setForeground(Color.BLACK);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("Crear, Compartir i Respondre", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblSubtitulo.setForeground(Color.GRAY);
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelaux.add(lblTitulo);
        panelaux.add(Box.createRigidArea(new Dimension(0, 5)));
        panelaux.add(lblSubtitulo);

        panellInicial.add(panelaux, BorderLayout.NORTH);

        //creacio dels botons principals de la vista
        JPanel panelCentro = new JPanel();
        panelCentro.setBackground(Color.WHITE);
        panelCentro.setLayout(new BoxLayout(panelCentro, BoxLayout.Y_AXIS));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        // Crear botons
        RoundJButton btnCrear = new RoundJButton("CREAR COMPTE", new Dimension(250,40));
        btnCrear.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCrear.addActionListener(e -> CtrlVistaGestioUsuari.getInstance().botoAnarACrearUsuari());

        RoundJButton btnLogin = new RoundJButton("INICIAR SESSIÓ", new Dimension(250,40));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.addActionListener(e -> CtrlVistaGestioUsuari.getInstance().botoAnarALogin());

        RoundJButton btnSortir = new RoundJButton("SORTIR DE L'APLICACIÓ", new Dimension(250,40));
        btnSortir.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSortir.addActionListener(e -> CtrlVistaGestioUsuari.getInstance().tancarAplicacio());

        // Afegim els botons amb espais
        RoundJButton[] botons = {btnCrear, btnLogin, btnSortir};
        for (RoundJButton btn : botons) {
            panelCentro.add(btn);
            panelCentro.add(Box.createRigidArea(new Dimension(0, 20)));
        }

        panellInicial.add(panelCentro, BorderLayout.CENTER);

        //boto d'informacio
        JPanel panelinfo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelinfo.setBackground(Color.WHITE);
        panelinfo.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        btnInformacio = new JButton("ⓘ INFORMACIÓ");
        btnInformacio.setForeground(new Color(52, 152, 219));
        btnInformacio.setBackground(Color.WHITE);
        btnInformacio.setBorderPainted(false);
        btnInformacio.setFocusPainted(false);
        btnInformacio.setFont(new Font("SansSerif", Font.ITALIC, 12));
        btnInformacio.addActionListener(e -> mostrarInformacio());

        panelinfo.add(btnInformacio);
        panellInicial.add(panelinfo, BorderLayout.SOUTH);
        panellCards.add(panellInicial, CARD_INICIAL);
    }

    /**
     * Crea la pantalla de login i hi associa els listeners dels botons.
     * Aquesta pantalla permet a un usuari existent iniciar sessio.
     */
    private void crearPantallaLogin() {
        inicialitzarPantallaLogIn("INICIAR SESSIÓ");
        btnLogin.addActionListener(e ->
                CtrlVistaGestioUsuari.getInstance().iniciarSessioPulsat(
                        txtNomUsuariLogin.getText().toLowerCase(),
                        new String(txtContrasenyaLogin.getPassword())
                )
        );
        btnTornarLogin.addActionListener(e -> CtrlVistaGestioUsuari.getInstance().botoTornarAPantallaInicial());


        txtNomUsuariLogin.addActionListener(e -> btnLogin.doClick());
        txtContrasenyaLogin.addActionListener(e -> btnLogin.doClick());
    }

    /**
     * Crea la pantalla de creacio de nous usuari i hi associa els listeners dels botons.
     * Aquesta pantalla permet donar d'alta un nou usuari al sistema.
     */
    private void crearPantallaCrearUsuari() {
        inicialitzarPantallaCrearUs("CREAR NOU USUARI");
        btnCrearCompte.addActionListener(e ->
                CtrlVistaGestioUsuari.getInstance().crearUsuariPulsat(
                        txtNomUsuariCrear.getText().toLowerCase(),
                        new String(txtContrasenyaCrear.getPassword())
                )
        );
        btnTornarCrear.addActionListener(e -> CtrlVistaGestioUsuari.getInstance().botoTornarAPantallaInicial());
        txtNomUsuariCrear.addActionListener(e -> btnCrearCompte.doClick());
        txtContrasenyaCrear.addActionListener(e -> btnCrearCompte.doClick());
    }

    /**
     * Crea i configura la pantalla d'informació i inclou un botó per tornar a la pantalla inicial.
     */
    private void crearPantallaInformacio() {
        panellInformacio = new JPanel(new BorderLayout());
        panellInformacio.setBackground(Color.WHITE);
        panellInformacio.setPreferredSize(new Dimension(500, 450));

        //TITOL INFORMACIO
        JLabel lblTitol = new JLabel("Sobre Nosaltres", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219));
        lblTitol.setBorder(BorderFactory.createEmptyBorder(40, 0, 30, 0));

        panellInformacio.add(lblTitol, BorderLayout.NORTH);

        //TEXT INFORMACIO
        String textInformacio =
                "<html><p style='text-align: center; width: 400px; padding: 20px;'>"
                        + "<b>Benvingut/da a la nostra aplicació de creació i gestió d’enquestes!</b><br><br>"
                        + "Som un equip format pel Pol, la Jana, l’Oriol i l’Arnau. Aquesta eina et permet crear enquestes, "
                        + "compartir-les, editar-les, respondre-les i generar anàlisis avançades mitjançant tècniques de clustering.<br><br>"
                        + "Endinsa’t i descobreix com gestionar enquestes de manera fàcil, ràpida i intuïtiva!"
                        + "</p></html>";

        JLabel lblText = new JLabel(textInformacio, SwingConstants.CENTER);
        lblText.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel panelCentre = new JPanel(new GridBagLayout());
        panelCentre.setBackground(Color.WHITE);
        panelCentre.add(lblText);

        panellInformacio.add(panelCentre, BorderLayout.CENTER);

        //BOTO TORNAR
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setBackground(Color.WHITE);
        panelSud.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

        RoundJButtonRed btnTornar = new RoundJButtonRed("TORNAR", new Dimension(250, 40));
        btnTornar.addActionListener(e -> mostrarPantallaInicial());
        panelSud.add(btnTornar);
        panellInformacio.add(panelSud, BorderLayout.SOUTH);
    }

    /**
     * Inicialitza l'estructura de la pantalla de login amb el titol indicat
     * i prepara el formulari amb els camps de nom d'usuari i contrasenya,
     * aixi com els botons d'entrar i de tornar enrere.
     *
     * @param titol Títol a mostrar a la part superior de la pantalla de login.
     */
    public void inicialitzarPantallaLogIn(String titol) {
        panellLogin = new JPanel();
        panellLogin.setLayout(new BorderLayout());
        panellLogin.setBackground(Color.WHITE);
        panellLogin.setBorder(new EmptyBorder(50, 50, 50, 50));

        //titol
        JLabel lblTitol = new JLabel(titol, SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219)); // Blau estilitzat
        panellLogin.add(lblTitol, BorderLayout.NORTH);

        //centrar el formulari
        JPanel panelFormulari = new JPanel();
        panelFormulari.setBackground(Color.WHITE);
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setBorder(new EmptyBorder(30, 0, 30, 0));

        //nom d'usuari
        JLabel lblNomUsuari = new JLabel("Nom d'Usuari:");
        lblNomUsuari.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblNomUsuari.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtNomUsuariLogin = new JTextField(20);
        txtNomUsuariLogin.setMaximumSize(new Dimension(250, 30));

        panelFormulari.add(lblNomUsuari);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulari.add(txtNomUsuariLogin);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 20)));

        //contrasenya de l'usuari
        JLabel lblContrasenya = new JLabel("Contrasenya:");
        lblContrasenya.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblContrasenya.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtContrasenyaLogin = new JPasswordField(20);
        txtContrasenyaLogin.setMaximumSize(new Dimension(250, 30));

        panelFormulari.add(lblContrasenya);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulari.add(txtContrasenyaLogin);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 30)));

        //boto per iniciar sessio
        btnLogin = new RoundJButton("ENTRAR", new Dimension(250, 40));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(250, 40));

        panelFormulari.add(btnLogin);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 15)));

        //boto per tornar a la pàgina inicial
        btnTornarLogin = new RoundJButtonRed("TORNAR ENRERE", new Dimension(250, 40));
        btnTornarLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnTornarLogin.setMaximumSize(new Dimension(250, 40));

        panelFormulari.add(btnTornarLogin);
        panellLogin.add(panelFormulari, BorderLayout.CENTER);
    }

    /**
     * Inicialitza l'estructura de la pantalla de creació d'usuari amb el titol indicat
     * i prepara el formulari amb els camps per al nom d'usuari i la contrasenya,
     * aixi com els botons de crear compte i tornar enrere.
     *
     * @param titol Titol que es mostra a la part superior de la pantalla de creacio d'usuari.
     */
    public void inicialitzarPantallaCrearUs(String titol) {
        panellCrear = new JPanel();
        panellCrear.setLayout(new BorderLayout());
        panellCrear.setBackground(Color.WHITE);
        panellCrear.setBorder(new EmptyBorder(50, 50, 50, 50));

        //titol
        JLabel lblTitol = new JLabel(titol, SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219)); // Blau estilitzat
        panellCrear.add(lblTitol, BorderLayout.NORTH);

        //configuracio formulari
        JPanel panelFormulari = new JPanel();
        panelFormulari.setBackground(Color.WHITE);
        panelFormulari.setLayout(new BoxLayout(panelFormulari, BoxLayout.Y_AXIS));
        panelFormulari.setBorder(new EmptyBorder(30, 0, 30, 0));

        //nom usuari
        JLabel lblNomUsuari = new JLabel("Nom d'Usuari:");
        lblNomUsuari.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblNomUsuari.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtNomUsuariCrear = new JTextField(20);
        txtNomUsuariCrear.setMaximumSize(new Dimension(250, 30));

        panelFormulari.add(lblNomUsuari);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulari.add(txtNomUsuariCrear);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 20)));

        //contrasenya de l'usuari
        JLabel lblContrasenya = new JLabel("Contrasenya:");
        lblContrasenya.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblContrasenya.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtContrasenyaCrear = new JPasswordField(20);
        txtContrasenyaCrear.setMaximumSize(new Dimension(250, 30));

        panelFormulari.add(lblContrasenya);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 5)));
        panelFormulari.add(txtContrasenyaCrear);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 30)));

        //boto per crear el compte
        btnCrearCompte = new RoundJButton("CREAR COMPTE", new Dimension(250, 40));
        btnCrearCompte.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCrearCompte.setMaximumSize(new Dimension(250, 40));
        panelFormulari.add(btnCrearCompte);
        panelFormulari.add(Box.createRigidArea(new Dimension(0, 15)));

        //boto per tornar a la pagina inicial
        btnTornarCrear = new RoundJButtonRed("TORNAR ENRERE", new Dimension(250, 40));
        btnTornarCrear.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnTornarCrear.setMaximumSize(new Dimension(250, 40));

        panelFormulari.add(btnTornarCrear);

        // Afegim el panell central al panell general
        panellCrear.add(panelFormulari, BorderLayout.CENTER);
    }

    //gestio del canvi de pantalles
    /**
     * Mostra la pantalla inicial dins del {@link CardLayout}.
     */
    public void mostrarPantallaInicial() { cardLayout.show(panellCards, CARD_INICIAL); }

    /**
     * Mostra la pantalla de login dins del {@link CardLayout}.
     */
    public void mostrarPantallaLogin() {
        txtNomUsuariLogin.setText("");
        txtContrasenyaLogin.setText("");
        cardLayout.show(panellCards, CARD_LOGIN);
    }

    /**
     * Mostra la pantalla de creació d'usuari dins del {@link CardLayout}.
     */
    public void mostrarPantallaCrearUsuari() {
        txtNomUsuariCrear.setText("");
        txtContrasenyaCrear.setText("");
        cardLayout.show(panellCards, CARD_CREAR); }

    /**
     * Mostra la pantalla d'informació dins del {@link CardLayout}.
     */
    public void mostrarInformacio(){cardLayout.show(panellCards, CARD_INFORMACIO); }

    /**
     * Fa visible la finestra principal de gestió d'usuari.
     */
    public void ferVisible() { setVisible(true); }

    /**
     * Oculta la finestra principal de gestió d'usuari.
     */
    public void ferInvisible() { setVisible(false); }
}
