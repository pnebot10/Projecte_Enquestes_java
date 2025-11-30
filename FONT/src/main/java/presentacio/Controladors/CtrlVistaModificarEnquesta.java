package presentacio.Controladors;

import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaSeleccionarEnquestaMod;

import java.util.ArrayList;
import java.util.List;

public class CtrlVistaModificarEnquesta {
    private CtrlPresentacio ctrlPresentacio;
    private VistaSeleccionarEnquestaMod vistaSeleccionarEnquesta;

    public CtrlVistaModificarEnquesta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaSeleccionarEnquesta = new VistaSeleccionarEnquestaMod(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaSeleccionarEnquesta == null) {
            this.vistaSeleccionarEnquesta = new VistaSeleccionarEnquestaMod(this);
        }
        this.vistaSeleccionarEnquesta.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaSeleccionarEnquesta != null) {
            this.vistaSeleccionarEnquesta.ferInvisible();
        }
    }
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaEnquestes();
    }
    public void enquestaSeleccionadaPulsat(int idenq, String nomenq) {
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(nomenq, idenq);
    }
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        try {
            return ctrlPresentacio.obtenirenquestesxrol(tipusRol.CREADOR);

        }
        catch (Exception ex) {
            //vistaSeleccionarEnquesta.mostrarError("ERROR: El nombre de usuario ya existe. Por favor, elige otro.");

        }
    return new ArrayList<>();
    }
}

