package presentacio.Controladors;

import presentacio.Controladors.CtrlPresentacio;
import presentacio.vistes.VistaMenu;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

/**
 * Controlador de la VistaMenu.
 * Gestiona los eventos de los botones del menú principal (Enquestes, Respostes, Anàlisi, Tanca Sessió)
 * y delega las acciones en el CtrlPresentacio.
 */
public class CtrlVistaMenu  {

    private CtrlPresentacio ctrlPresentacio;
    private VistaMenu vistaMenu;

    /**
     * Constructor. Inicializa la vista y guarda la referencia al controlador de presentación.
     * @param ctrlPresentacio El controlador central de presentación.
     */
    public CtrlVistaMenu(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaMenu = new VistaMenu(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaMenu == null) {
            this.vistaMenu = new VistaMenu(this);
        }
        this.vistaMenu.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaMenu != null) {
            this.vistaMenu.ferInvisible();
        }
    }

    /**

     Gestiona l'acció de prémer el botó 'Enquestes'.

     Oculta la vista actual i mostra la vista de gestió d'enquestes.
     */
    public void menuEnquestesPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquesta();
    }

    /**

     Gestiona l'acció de prémer el botó 'Respostes'.

     Mostra la vista de gestió de respostes.
     */
    public void menuRespostesPulsat() {
        // Lógica para mostrar la vista de gestión de respuestas
        ctrlPresentacio.mostrarVistaRespostes();
    }

    /**

     Gestiona l'acció de prémer el botó 'Anàlisi'.

     Mostra la vista d'anàlisi d'enquestes.
     */

    public void menuAnalisiPulsat() {
        // Lógica para mostrar la vista de análisis de encuestas
        ctrlPresentacio.mostrarVistaGestioAnalisis();
    }

    /**

     Gestiona l'acció de tancar la sessió de l'usuari actual.

     Oculta la vista, notifica al controlador de presentació per tancar la sessió

     i mostra la vista d'inici de pantalla.
     */
    public void tancarSessio() {
        ocultar();
        ctrlPresentacio.tancasessio();
        ctrlPresentacio.mostrarVistaPantInicial();
        JOptionPane.showMessageDialog(vistaMenu, "Sessió tancada correctament.", "Tancament de sessió", JOptionPane.INFORMATION_MESSAGE);
    }
}