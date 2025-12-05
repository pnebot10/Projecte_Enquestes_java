package presentacio.Controladors;

import Excepcions.NoExisteixTipusPregunta;
import Excepcions.NoTeCapPlantilla;
import Excepcions.PreguntaIncompleta;
import Excepcions.PreguntaJaExisteix;
import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaEnquestes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import dto.PreguntaDTO;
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
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaMenu();
    }
    public void enquestaSeleccionadaPulsat(int idenq, String nomenq, String desc) {
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(nomenq, idenq,desc);
    }
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        try {
            return ctrlPresentacio.obtenirenquestesxrol(tipusRol.MODIFICADOR);

        }
        catch (Exception ex) {
            //vistaSeleccionarEnquesta.mostrarError("ERROR: El nombre de usuario ya existe. Por favor, elige otro.");

        }
    return new ArrayList<>();
    }

    public void enquestaExportarPulsat(int id, String nom) {

    }

    public void enquestaEsborrarPulsat(int id, String nom) {
        ctrlPresentacio.esborrarenquesta(nom, id);

    }

    public void crearNovaEnquestaPulsat() {
        vistaEnquestes.activarModeMenuCreacio();
    }

    public void crearDesDePlantillaPulsat() {
        try {
            ArrayList<EnquestaDTO> plantilles = ctrlPresentacio.getPlantillesUsuari();
            vistaEnquestes.activarModeSeleccionarPlantilla(plantilles);
        } catch (NoTeCapPlantilla e) {
            JOptionPane.showMessageDialog(
                    null,
                    "No tens cap plantilla disponible.",
                    "Informació",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public void importarEnquestaPulsat(File fitxer)throws NoExisteixTipusPregunta, IllegalArgumentException, PreguntaIncompleta, PreguntaJaExisteix, IOException {
        ctrlPresentacio.importarEnquesta(fitxer);
    }

    public void exportarEnquestaPulsat(int id, String nom, String directori, String fitxer) {
        ctrlPresentacio.exportarEnquesta(id, nom, directori, fitxer);
    }
    public void plantillaSeleccionadaPulsat(int idEnquesta){
        ctrlPresentacio.crearEnquestaplantilla(idEnquesta);
    }

    public void crearNovaEnquesta(String nom, String descripcio) {
        ctrlPresentacio.crearenquestanova(nom, descripcio);
    }
}

