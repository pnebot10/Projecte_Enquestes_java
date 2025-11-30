package presentacio.Controladors;

import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaExportarEnquesta;

import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class CtrlVistaExportarEnquesta {
    private CtrlPresentacio ctrlPresentacio;
    private VistaExportarEnquesta vistaExportarEnquesta;

    public CtrlVistaExportarEnquesta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaExportarEnquesta = new VistaExportarEnquesta(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaExportarEnquesta == null) {
            this.vistaExportarEnquesta = new VistaExportarEnquesta(this);
        }
        this.vistaExportarEnquesta.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaExportarEnquesta != null) {
            this.vistaExportarEnquesta.ferInvisible();
        }
    }
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaEnquestes();
    }
    public void enquestaSeleccionadaPulsat(int idenq) {
        System.out.println("Enquesta seleccionada pulsat");
    }
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        try{
            return ctrlPresentacio.obtenirenquestesxrol(tipusRol.CREADOR);
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
        }
        return new ArrayList<EnquestaDTO>();
    }
    public void exportarEnquestaPulsat(int id, String nomenq, String path, String nomfitxer) {
        try {
            ctrlPresentacio.exportarEnquesta(id, nomenq, path,nomfitxer);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }
}

