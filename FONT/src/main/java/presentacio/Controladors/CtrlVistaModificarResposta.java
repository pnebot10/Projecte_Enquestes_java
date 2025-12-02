package presentacio.Controladors;

import Excepcions.FormatRespostaIncorrecte;
import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaModificarResposta;

import java.util.ArrayList;
import java.util.List;

public class CtrlVistaModificarResposta {
    private CtrlPresentacio ctrlPresentacio;
    private VistaModificarResposta vistaSeleccionarEnquesta;

    public CtrlVistaModificarResposta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaSeleccionarEnquesta = new VistaModificarResposta(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaSeleccionarEnquesta == null) {
            this.vistaSeleccionarEnquesta = new VistaModificarResposta(this);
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
        ctrlPresentacio.mostrarVistaRespostes();
    }
    public void enquestaSeleccionadaPulsat(int idenq, String nomenq) {
        ctrlPresentacio.assignarEnquestaActual(idenq);
        vistaSeleccionarEnquesta.mostrarPantallaSeleccioPregunta(idenq, nomenq, ctrlPresentacio.getPreguntesDeEnquestaActual());
    }
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        try {
            return ctrlPresentacio.obtenirenquestesxrol(tipusRol.RESPONENT);

        }
        catch (Exception ex) {
            //vistaSeleccionarEnquesta.mostrarError("ERROR: El nombre de usuario ya existe. Por favor, elige otro.");

        }
        return new ArrayList<>();
    }
    public void guardarModificacioResposta(int idPreg, String novaRes)throws NumberFormatException, FormatRespostaIncorrecte{
        ctrlPresentacio.modificarResposta(idPreg, novaRes);
    }
}
