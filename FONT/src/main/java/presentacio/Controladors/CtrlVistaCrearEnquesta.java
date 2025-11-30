package presentacio.Controladors;

import presentacio.vistes.VistaCrearEnquesta;
import presentacio.vistes.VistaEnquestes;

import javax.swing.*;

public class CtrlVistaCrearEnquesta {

    private CtrlPresentacio ctrlPresentacio;
    private VistaCrearEnquesta vistaCrearEnquesta;

    public CtrlVistaCrearEnquesta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaCrearEnquesta = new VistaCrearEnquesta(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaCrearEnquesta == null) {
            this.vistaCrearEnquesta = new VistaCrearEnquesta(this);
        }
        this.vistaCrearEnquesta.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaCrearEnquesta != null) {
            this.vistaCrearEnquesta.ferInvisible();
        }
    }

    public void crearEnquestaNovaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaAssignarNomEnquesta();
    }
    public void crearEnquestaAmbPlantillaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        JOptionPane.showMessageDialog(vistaCrearEnquesta, "Acceso a Gestión de Enquestes (Pendiente de implementar)", "Navegación", JOptionPane.INFORMATION_MESSAGE);
    }
    public void tornarEnrerePulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        this.ocultar();
        ctrlPresentacio.mostrarVistaEnquestes();
    }

}

