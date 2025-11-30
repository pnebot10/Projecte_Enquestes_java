package presentacio.Controladors;

import Excepcions.EnquestaNoExisteix;
import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaSeleccionarEnquestaDel;


import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class CtrlVistaEsborrarEnquesta {
    private CtrlPresentacio ctrlPresentacio;
    private VistaSeleccionarEnquestaDel vistaSeleccionarEnquesta;

    public CtrlVistaEsborrarEnquesta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaSeleccionarEnquesta = new VistaSeleccionarEnquestaDel(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaSeleccionarEnquesta == null) {
            this.vistaSeleccionarEnquesta = new VistaSeleccionarEnquestaDel(this);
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
    public void enquestaSeleccionadaPulsat(String nomenq, int id) {
        try{
            ctrlPresentacio.esborrarenquesta(nomenq,id);

        }catch(EnquestaNoExisteix nen) {
            JOptionPane.showMessageDialog(null,nen.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
        }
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

