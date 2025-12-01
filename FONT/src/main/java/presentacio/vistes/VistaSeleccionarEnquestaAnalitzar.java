package presentacio.vistes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

import dto.EnquestaDTO;

import presentacio.Controladors.CtrlVistaSeleccionarEnquestaAnalitzar; // Controlador específico para la acción de Analizar
import presentacio.Controladors.CtrlVistaSeleccionarEnquestaAnalitzar;
// Assumirem que RoundJButton i RoundJButtonRed existeixen i són accessibles.

public class VistaSeleccionarEnquestaAnalitzar extends JFrame {

    private final CtrlVistaSeleccionarEnquestaAnalitzar ctrlVista;

    private JPanel panelLlistaEnquestes;
    private final RoundJButtonRed btnTornarEnrere = new RoundJButtonRed("Tornar Enrere", new Dimension(250,40));

    /**
     * Constructor.
     * @param ctrl El controlador de presentació.
     */
    public VistaSeleccionarEnquestaAnalitzar(CtrlVistaSeleccionarEnquestaAnalitzar ctrl) {
        this.ctrlVista = ctrl;

        setTitle("Seleccionar Enquesta per Analitzar");
        setResizable(true);

        inicialitzarComponents();

        pack();
        setLocationRelativeTo(null);
    }

    private void inicialitzarComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 245, 250)); // Fons suau
        panelPrincipal.setPreferredSize(new Dimension(800, 600));
        panelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));

        // ---------------------------------------------
        // NORD: Títol
        // ---------------------------------------------
        JLabel lblTitol = new JLabel("Selecció d'Enquesta per Analitzar", SwingConstants.CENTER);
        lblTitol.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitol.setForeground(new Color(52, 152, 219));
        panelPrincipal.add(lblTitol, BorderLayout.NORTH);

        // ---------------------------------------------
        // CENTRE: Llista Desplaçable d'Enquestes
        // ---------------------------------------------

        panelLlistaEnquestes = new JPanel();
        // Utilitzem BoxLayout per apilar verticalment els botons
        panelLlistaEnquestes.setLayout(new BoxLayout(panelLlistaEnquestes, BoxLayout.Y_AXIS));
        panelLlistaEnquestes.setBackground(Color.WHITE);
        panelLlistaEnquestes.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(panelLlistaEnquestes);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Scroll més suau

        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        // ---------------------------------------------
        // SUD: Botó Tornar Enrere
        // ---------------------------------------------
        JPanel panelSud = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        panelSud.setOpaque(false);

        btnTornarEnrere.setFont(new Font("SansSerif", Font.BOLD, 16));
        btnTornarEnrere.setPreferredSize(new Dimension(200, 45));
        panelSud.add(btnTornarEnrere);

        panelPrincipal.add(panelSud, BorderLayout.SOUTH);

        // ---------------------------------------------
        // Assignar Listeners
        // ---------------------------------------------
        asignarListeners();

        this.setContentPane(panelPrincipal);

        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Crida al controlador per obtenir les enquestes i crea un botó per a cadascuna.
     * Aquest mètode s'ha de cridar cada cop que la vista es fa visible.
     */
    private void carregarEnquestes() {
        // Neteja l'antic contingut
        panelLlistaEnquestes.removeAll();

        // 1. Obté la llista d'EnquestesDTO del controlador
        // Assumim que el mètode es diu igual: obtenirEnquestesPerSeleccio()
        List<EnquestaDTO> enquestes = ctrlVista.obtenirEnquestesPerSeleccio();

        if (enquestes.isEmpty()) {
            JLabel lblNoTrobades = new JLabel("No s'han trobat enquestes per analitzar. Assegureu-vos que tenen respostes.", SwingConstants.CENTER);
            lblNoTrobades.setFont(new Font("SansSerif", Font.ITALIC, 16));
            lblNoTrobades.setForeground(new Color(150, 150, 150));

            // Centrar el missatge al panell de la llista
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(Color.WHITE);
            wrapper.add(lblNoTrobades);

            // Per utilitzar BoxLayout, afegim un wrapper amb GridBagLayout per centrar
            panelLlistaEnquestes.add(Box.createVerticalGlue());
            panelLlistaEnquestes.add(wrapper);
            panelLlistaEnquestes.add(Box.createVerticalGlue());


        } else {
            // 2. Crea un botó per a cada enquesta
            for (EnquestaDTO enquesta : enquestes) {
                crearBotoEnquesta(enquesta);
            }
            // 3. Afegir un 'glue' al final per empènyer els botons cap a dalt
            panelLlistaEnquestes.add(Box.createVerticalGlue());
        }


        // Actualitzar la UI
        panelLlistaEnquestes.revalidate();
        panelLlistaEnquestes.repaint();
    }

    /**
     * Crea un component visual per a una enquesta seleccionable.
     * @param enquesta L'EnquestaDTO a representar.
     */
    private void crearBotoEnquesta(EnquestaDTO enquesta) {
        JPanel panelEnquesta = new JPanel(new BorderLayout(15, 0));
        panelEnquesta.setOpaque(false);
        panelEnquesta.setMaximumSize(new Dimension(700, 80));
        panelEnquesta.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 0, 5, 0), // Margen superior/inferior
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1) // Separador visual
        ));

        // Descripció (a l'esquerra)
        JLabel lblDescripcio = new JLabel("<html><b>" + enquesta.getNom() + "</b><br><small>" + enquesta.getDesc() + "</small></html>");
        lblDescripcio.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblDescripcio.setPreferredSize(new Dimension(500, 60));
        lblDescripcio.setBorder(new EmptyBorder(0, 10, 0, 0));
        panelEnquesta.add(lblDescripcio, BorderLayout.WEST);

        // Botó de Selecció (a la dreta)
        String botoText = "Analitzar"; // El text de l'acció

        RoundJButton btnSeleccionar = new RoundJButton(botoText, new Dimension(120,35));
        btnSeleccionar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSeleccionar.setPreferredSize(new Dimension(90, 20));

        // Listener per a la selecció
        btnSeleccionar.addActionListener(e -> {
            // Crida al controlador amb l'ID de l'enquesta
            ctrlVista.enquestaSeleccionadaPulsat(enquesta.getId(), enquesta.getNom());
        });

        JPanel panelBotoWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotoWrapper.setOpaque(false);
        panelBotoWrapper.add(btnSeleccionar);

        panelEnquesta.add(panelBotoWrapper, BorderLayout.EAST);

        // Assegurar-se que el panell de l'enquesta s'alinea a l'esquerra i s'expandeix
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(panelEnquesta);

        panelLlistaEnquestes.add(wrapper);
    }

    /**
     * Assigna els listeners als components.
     */
    private void asignarListeners() {
        // Enllaça l'acció de tornar enrere al mètode del controlador
        btnTornarEnrere.addActionListener(e -> ctrlVista.tornarEnrerePulsat());
    }

    /**
     * Fa visible la vista i carrega les enquestes just abans.
     */
    public void ferVisible() {
        // CRIDA CLAU: CARREGAR DADES AQUÍ abans de mostrar la vista
        carregarEnquestes();
        setVisible(true);
    }

    /**
     * Oculta la vista.
     */
    public void ferInvisible() {
        setVisible(false);
    }
}