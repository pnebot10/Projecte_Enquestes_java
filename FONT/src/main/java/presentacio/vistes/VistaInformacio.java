package presentacio.vistes;

import presentacio.Controladors.CtrlVistaInformacio; // Necesitarás crear este controlador
import javax.swing.*;
import java.awt.*;

/**
 * Vista d'informació de l'aplicació.
 * Mostra la descripció i l'equip de desenvolupament.
 */
public class VistaInformacio extends JFrame {

    private CtrlVistaInformacio ctrlVistaInformacio;
    private RoundJButtonRed btnTornar; // Botón per tornar a la pantalla inicial

    public VistaInformacio(CtrlVistaInformacio ctrl) {
        this.ctrlVistaInformacio = ctrl;

        // Configuració bàsica de la finestra
        setTitle("Informació de l'Aplicació");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        inicialitzarComponents();

        pack(); // Ajusta el tamaño al contenido
        setLocationRelativeTo(null); // Centra la finestra
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setPreferredSize(new Dimension(500, 450));

        // ---------------------------------------------
        // NORTE: Título
        // ---------------------------------------------
        JLabel lblTitol = new JLabel("Sobre Nosaltres", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitol.setForeground(new Color(52, 152, 219)); // Azul
        lblTitol.setBorder(BorderFactory.createEmptyBorder(40, 0, 30, 0));

        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRO: Text d'Informació
        // ---------------------------------------------
        String textInformacio =
                "<html><p style='text-align: center; width: 400px; padding: 20px;'><b>Benvingut/da a la nostra aplicació de creació i gestió d’enquestes!</b><br><br>" +
                        "Som un equip format pel Pol, la Jana, l’Oriol i l’Arnau. Aquesta eina et permet crear enquestes, " +
                        "compartir-les, editar-les, respondre-les i generar anàlisis avançades mitjançant tècniques de clustering.<br><br>" +
                        "Endinsa’t i descobreix com gestionar enquestes de manera fàcil, ràpida i intuïtiva!</p></html>";

        JLabel lblText = new JLabel(textInformacio, SwingConstants.CENTER);
        lblText.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel panelCentre = new JPanel(new GridBagLayout()); // Usar GridBagLayout per centrar verticalment
        panelCentre.setBackground(Color.WHITE);
        panelCentre.add(lblText);

        panelPrincipal.add(panelCentre, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUR: Botón de Tornar
        // ---------------------------------------------
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSud.setBackground(Color.WHITE);
        panelSud.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

        btnTornar = new RoundJButtonRed("TORNAR",new Dimension(250,40));
        panelSud.add(btnTornar);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        this.setContentPane(panelPrincipal);
         asignarListeners();
    }

     private void asignarListeners() {
        btnTornar.addActionListener(e -> ctrlVistaInformacio.tornarPulsat());
     }


    // Mètodes de visibilitat
    public void ferVisible() {
        setVisible(true);
    }

    public void ferInvisible() {
        setVisible(false);
        dispose(); // Opcional: allibera els recursos de la finestra quan es tanca
    }
}
