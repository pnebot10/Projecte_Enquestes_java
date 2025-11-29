package presentacio.Controladors;

import presentacio.Controladors.CtrlPresentacio;
import presentacio.vistes.VistaEnquestes;
import presentacio.vistes.VistaMenu;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class CtrlVistaEnquestes {

    private CtrlPresentacio ctrlPresentacio;
    private VistaEnquestes vistaEnquestes;

    public CtrlVistaEnquestes(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaEnquestes = new VistaEnquestes(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaEnquestes == null) {
            this.vistaEnquestes = new VistaEnquestes(this);
        }
        this.vistaEnquestes.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaEnquestes != null) {
            this.vistaEnquestes.ferInvisible();
        }
    }

    public void crearEnquestaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaCrearEnquesta();
    }
    public void esborrarEnquestaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaEsborrarEnquesta();
    }
    public void modificarEnquestaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaModificarEnquesta();
    }
    public void importarEnquestaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        JOptionPane.showMessageDialog(vistaEnquestes, "Acceso a Gestión de Enquestes (Pendiente de implementar)", "Navegación", JOptionPane.INFORMATION_MESSAGE);
    }
    public void exportarEnquestaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaExportarEnquesta();
    }
    public void tornarEnrerePulsat() {
        this.ocultar();

        // 2. Pedimos al controlador central que muestre la vista inicial
        this.ctrlPresentacio.mostrarVistaMenu();
    }

}
