package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import presentacio.Controladors.CtrlVistaMenuResposta;


/**
 * Vista de menú per gestionar les accions relacionades amb les respostes d'una enquesta.
 * Aquesta vista és accessible des del Menú Principal i no requereix una enquesta seleccionada prèviament.
 */
public class VistaMenuResposta extends JFrame {

    private final CtrlVistaMenuResposta ctrlVista;

    // Botons d'Acció (lleugerament més grans per a un menú principal)
    private final RoundJButton btnRespondre = new RoundJButton("Respondre Enquesta", new Dimension(320, 55));
    private final RoundJButton btnEsborrar = new RoundJButton("Esborrar Resposta", new Dimension(320, 55));
    private final RoundJButton btnModificar = new RoundJButton("Modificar Resposta", new Dimension(320, 55));
    private final RoundJButton btnImportar = new RoundJButton("Importar Resposta", new Dimension(320, 55));
    private final RoundJButton btnExportar = new RoundJButton("Exportar Resposta", new Dimension(320, 55));
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(320, 55));


    /**
     * Constructor.
     * @param ctrl El controlador d'aquesta vista.
     */
    public VistaMenuResposta(CtrlVistaMenuResposta ctrl) {
        this.ctrlVista = ctrl;

        // Títol genèric
        setTitle("Gestió de Respostes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250));
        panelPrincipal.setBorder(new EmptyBorder(40, 60, 40, 60));

        // ---------------------------------------------
        // NORD: Títol
        // ---------------------------------------------

        JLabel lblTitol = new JLabel("Gestió de Respostes", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Menú de Botons
        // ---------------------------------------------

        JPanel panelBotonsMenu = new JPanel();
        panelBotonsMenu.setLayout(new BoxLayout(panelBotonsMenu, BoxLayout.Y_AXIS));
        panelBotonsMenu.setOpaque(false);
        panelBotonsMenu.setBorder(new EmptyBorder(30, 0, 30, 0));

        Font btnFont = new Font("SansSerif", Font.BOLD, 16);

        afegirBoto(panelBotonsMenu, btnRespondre, btnFont);
        afegirBoto(panelBotonsMenu, btnEsborrar, btnFont);
        afegirBoto(panelBotonsMenu, btnModificar, btnFont);
        afegirBoto(panelBotonsMenu, btnImportar, btnFont);
        afegirBoto(panelBotonsMenu, btnExportar, btnFont);

        panelBotonsMenu.add(Box.createVerticalStrut(30));
        afegirBotoRed(panelBotonsMenu, btnTornarEnrere, btnFont);

        JPanel panelCentrador = new JPanel(new GridBagLayout());
        panelCentrador.setOpaque(false);
        panelCentrador.add(panelBotonsMenu);

        panelPrincipal.add(panelCentrador, BorderLayout.CENTER);

        // ---------------------------------------------
        // Assignar Listeners
        // ---------------------------------------------
        asignarListeners();

        this.setContentPane(panelPrincipal);
    }

    /**
     * Mètode auxiliar per afegir un botó al panell amb la seva font i alineació.
     */
    private void afegirBoto(JPanel panel, RoundJButton btn, Font font) {
        btn.setFont(font);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btn);
        panel.add(Box.createVerticalStrut(15));
    }

    private void afegirBotoRed(JPanel panel, RoundJButtonRed btn, Font font) {
        btn.setFont(font);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btn);
        panel.add(Box.createVerticalStrut(15));
    }

    /**
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        btnRespondre.addActionListener(e -> ctrlVista.respondreEnquestaPulsat());
        btnEsborrar.addActionListener(e -> ctrlVista.esborrarRespostaPulsat());
        btnModificar.addActionListener(e -> ctrlVista.modificarRespostaPulsat());
        btnImportar.addActionListener(e -> ctrlVista.importarRespostaPulsat());
        btnExportar.addActionListener(e -> ctrlVista.exportarRespostaPulsat());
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
        dispose();
    }
}