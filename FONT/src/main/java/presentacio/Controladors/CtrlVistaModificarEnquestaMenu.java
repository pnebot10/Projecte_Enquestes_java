package presentacio.Controladors;

import presentacio.vistes.VistaModificarEnquestaMenu;

public class CtrlVistaModificarEnquestaMenu {

    private  CtrlPresentacio ctrlPresentacio;
    private  String enquestaNom;
    private int idenquesta; // Nom de l'enquesta
    private  VistaModificarEnquestaMenu vistaModificarEnquestaMenu;
    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.

     * @param enquestaNom El nom de l'enquesta a modificar (per mostrar al títol).
     */
    public CtrlVistaModificarEnquestaMenu(CtrlPresentacio ctrlPresentacio, String enquestaNom, int idenquesta) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.enquestaNom = enquestaNom;
        this.idenquesta = idenquesta;
        this.vistaModificarEnquestaMenu = new VistaModificarEnquestaMenu(this);
    }

    public void arrancar(String nomenq, int idenq) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaModificarEnquestaMenu == null) {
            this.vistaModificarEnquestaMenu = new VistaModificarEnquestaMenu(this);
        }
        this.enquestaNom = nomenq;
        this.idenquesta = idenq;
        this.vistaModificarEnquestaMenu.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaModificarEnquestaMenu != null) {
            this.vistaModificarEnquestaMenu.ferInvisible();
        }
    }
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquesta();
    }
    // --- Getters per a la Vista ---

    public String getEnquestaNom() {
        return enquestaNom;
    }
    public void esborrarPreguntaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaEsborrarPregunta(enquestaNom,idenquesta);
        ocultar();
    }
    public void crearPreguntaPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaCrearPregunta();
        ocultar();
    }
    public void canviarTitolPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaCanviarTitol(enquestaNom,idenquesta);
        ocultar();
    }
    public void canviarDescripcioPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaCanviarDescripcio(enquestaNom,idenquesta);
        ocultar();
    }
    public void assignarRolPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaAssignarRol(enquestaNom,idenquesta);
        ocultar();
    }
    public void desassignarRolPulsat() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        ctrlPresentacio.mostrarVistaDesassignarRol(enquestaNom,idenquesta);
        ocultar();
    }
}

