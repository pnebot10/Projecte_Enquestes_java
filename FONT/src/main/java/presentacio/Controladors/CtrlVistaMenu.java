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
    /** Instancia singleton del controlador de la vista del menú. */
    private static CtrlVistaMenu ctrlVistaMenu;
    /** Referencia a la vista del menú. */
    private VistaMenu vistaMenu;

    /**
     * Constructora.
     */
    private CtrlVistaMenu() {}

    /**
     Retorna la instancia singleton del controlador, creant-la si no existeix.
     @return La instància singleton de CtrlVistaMenu.
     */
    public static CtrlVistaMenu getInstance() {
        if (ctrlVistaMenu == null) {
            ctrlVistaMenu = new CtrlVistaMenu();
        }
        return ctrlVistaMenu;
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaMenu == null) {
            this.vistaMenu = new VistaMenu();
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
        CtrlPresentacio.getInstance().mostrarVistaModificarEnquesta();
    }

    /**

     Gestiona l'acció de prémer el botó 'Respostes'.

     Mostra la vista de gestió de respostes.
     */
    public void menuRespostesPulsat() {
        // Lógica para mostrar la vista de gestión de respuestas
        CtrlPresentacio.getInstance().mostrarVistaRespostes();
    }

    /**

     Gestiona l'acció de prémer el botó 'Anàlisi'.

     Mostra la vista d'anàlisi d'enquestes.
     */

    public void menuAnalisiPulsat() {
        // Lógica para mostrar la vista de análisis de encuestas
        CtrlPresentacio.getInstance().mostrarVistaGestioAnalisis();
    }

    /**

     Gestiona l'acció de tancar la sessió de l'usuari actual.

     Oculta la vista, notifica al controlador de presentació per tancar la sessió

     i mostra la vista d'inici de pantalla.
     */
    public void tancarSessio() {
        ocultar();
        CtrlPresentacio.getInstance().tancasessio();
        CtrlPresentacio.getInstance().mostrarVistaPantInicial();
        JOptionPane.showMessageDialog(vistaMenu, "Sessió tancada correctament.", "Tancament de sessió", JOptionPane.INFORMATION_MESSAGE);
    }
}