package presentacio.vistes;

import presentacio.Controladors.CtrlVistaRespostes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

// Assumim que RoundJButton i RoundJButtonRed existeixen i són accessibles, igual que a la vista anterior.

public class VistaRespostes extends JFrame {

    // Components de la interfície (segons les opcions demanades)
    // Nota: No s'ha demanat "Crear", així que posem les 4 demanades + Tornar
    private final RoundJButton btnRespondre = new RoundJButton("Respondre Enquesta", new Dimension(250,40));
    private final RoundJButton btnModificar = new RoundJButton("Modificar Resposta", new Dimension(250,40));
    private final RoundJButton btnEsborrar = new RoundJButton("Esborrar Resposta", new Dimension(250,40));
    private final RoundJButton btnImportar = new RoundJButton("Importar Resposta", new Dimension(250,40));
    private final RoundJButton btnExportar = new RoundJButton("Exportar Resposta", new Dimension(250,40));

    // Botó per tornar al menú anterior (consistent amb l'estil previ)
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(250,40));

    // Controlador de la vista
    private CtrlVistaRespostes ctrlVistaRespostes;

    public VistaRespostes(CtrlVistaRespostes ctrlVistaRespostes) {
        this.ctrlVistaRespostes = ctrlVistaRespostes;
        // Configuració bàsica de la finestra
        setTitle("Gestió de Respostes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null); // Centra la finestra
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---------------------------------------------
        // NORD: Títol Centrat
        // ---------------------------------------------
        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelNorte.setOpaque(false);

        JLabel lblTitol = new JLabel("RESPOSTES", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219)); // Mateix blau que a Enquestes

        panelNorte.add(lblTitol);
        panelPrincipal.add(panelNorte, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Botons d'Acció i Botó Tornar Enrere
        // ---------------------------------------------
        JPanel panelMenu = new JPanel();
        panelMenu.setBackground(Color.WHITE);
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS)); // Disposició vertical

        // Estil i mida (coincidint amb VistaEnquestes)
        Dimension buttonSize = new Dimension(350, 60);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        // Array per simplificar la configuració dels botons d'ACCIÓ
        // L'ordre pot variar segons preferència, aquí els he agrupat lògicament
        JButton[] actionButtons = {btnRespondre, btnModificar, btnEsborrar, btnImportar, btnExportar};

        panelMenu.add(Box.createVerticalGlue()); // Espai elàstic superior

        // Afegir els botons d'acció
        int spacing = 20;
        for (JButton btn : actionButtons) {
            btn.setFont(buttonFont);
            btn.setMaximumSize(buttonSize);
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelMenu.add(btn);
            panelMenu.add(Box.createRigidArea(new Dimension(0, spacing)));
        }

        // Separació addicional abans del botó de navegació
        panelMenu.add(Box.createRigidArea(new Dimension(0, 40)));

        // Afegir el botó Tornar Enrere
        btnTornarEnrere.setFont(buttonFont);
        btnTornarEnrere.setMaximumSize(buttonSize);
        btnTornarEnrere.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelMenu.add(btnTornarEnrere);

        panelMenu.add(Box.createVerticalGlue()); // Espai elàstic inferior

        // Wrapper per centrar el panelMenu al centre de la finestra
        JPanel wrapperCentro = new JPanel(new GridBagLayout());
        wrapperCentro.setBackground(Color.WHITE);
        wrapperCentro.add(panelMenu);

        panelPrincipal.add(wrapperCentro, BorderLayout.CENTER);

        // ---------------------------------------------
        // Listeners
        // ---------------------------------------------

        this.setContentPane(panelPrincipal);
        asignarListeners();
    }

    private void asignarListeners() {
        // Enllacem les accions als mètodes del controlador de Respostes

        btnRespondre.addActionListener(e -> ctrlVistaRespostes.respondreEnquestaPulsat());
        btnModificar.addActionListener(e -> ctrlVistaRespostes.modificarRespostaPulsat());
        btnEsborrar.addActionListener(e -> ctrlVistaRespostes.esborrarRespostaPulsat());
        btnImportar.addActionListener(e -> ctrlVistaRespostes.importarRespostaPulsat());
        btnExportar.addActionListener(e -> ctrlVistaRespostes.exportarRespostaPulsat());

        btnTornarEnrere.addActionListener(e -> ctrlVistaRespostes.tornarEnrerePulsat());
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