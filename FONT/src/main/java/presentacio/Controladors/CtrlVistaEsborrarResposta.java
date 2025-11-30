package presentacio.Controladors;

import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaEsborrarResposta;

import java.util.ArrayList;
import java.util.List;

public class CtrlVistaEsborrarResposta {
    private CtrlPresentacio ctrlPresentacio;
    private VistaEsborrarResposta vistaSeleccionarEnquesta;

    public CtrlVistaEsborrarResposta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaSeleccionarEnquesta = new VistaEsborrarResposta(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaSeleccionarEnquesta == null) {
            this.vistaSeleccionarEnquesta = new VistaEsborrarResposta(this);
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
        vistaSeleccionarEnquesta.mostrarPantallaDetallPreguntes(nomenq, ctrlPresentacio.getPreguntesDeEnquestaActual());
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
    public void esborrarRespostaConfirmada(int idPregunta)throws IllegalArgumentException{
        ctrlPresentacio.esborrarResposta(idPregunta);
    }
}
