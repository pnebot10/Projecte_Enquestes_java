package presentacio.Controladors;

import presentacio.Controladors.CtrlPresentacio;
import presentacio.vistes.VistaIniciarSessio;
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
    // --- Métodos llamados directamente por la VistaMenu ---

    public void menuEnquestesPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        JOptionPane.showMessageDialog(vistaMenu, "Acceso a Gestión de Enquestes (Pendiente de implementar)", "Navegación", JOptionPane.INFORMATION_MESSAGE);
    }

    public void menuRespostesPulsat() {
        // Lógica para mostrar la vista de gestión de respuestas
        // ctrlPresentacio.mostrarVistaRespostes();
        JOptionPane.showMessageDialog(vistaMenu, "Acceso a Gestión de Respostes (Pendiente de implementar)", "Navegación", JOptionPane.INFORMATION_MESSAGE);
    }

    public void menuAnalisiPulsat() {
        // Lógica para mostrar la vista de análisis de encuestas
        // ctrlPresentacio.mostrarVistaAnalisi();
        JOptionPane.showMessageDialog(vistaMenu, "Acceso a Anàlisi d'enquestes (Pendiente de implementar)", "Navegación", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tancarSessio() {
        // 1. Lógica de dominio para cerrar sesión (si es necesario)
        // ctrlPresentacio.tancarSessio();

        // 2. Ocultar la vista actual y mostrar la vista de inicio/login
        ocultar();
        ctrlPresentacio.tancasessio();
        ctrlPresentacio.mostrarVistaPantInicial();

        JOptionPane.showMessageDialog(vistaMenu, "Sesión cerrada correctamente.", "Cierre de Sesión", JOptionPane.INFORMATION_MESSAGE);
    }
}