package presentacio.Controladors;

import Excepcions.FormatRespostaIncorrecte;
import Excepcions.PreguntaNoExisteix;
import domini.tipusRol;
import dto.EnquestaDTO;
import presentacio.vistes.VistaImportarResposta;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CtrlVistaImportarResposta {
    private CtrlPresentacio ctrlPresentacio;
    private VistaImportarResposta vista;

    public CtrlVistaImportarResposta(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vista = new VistaImportarResposta(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vista == null) {
            this.vista = new VistaImportarResposta(this);
        }
        this.vista.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vista != null) {
            this.vista.ferInvisible();
        }
    }
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaRespostes();
    }
    public void importarFitxerPulsat(int idEnq, File fitxer)throws FormatRespostaIncorrecte, NumberFormatException, PreguntaNoExisteix, IOException {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.importarResposta(fitxer);
    }
    public List<EnquestaDTO> obtenirEnquestesPerSeleccio() {
        // Lógica para mostrar la vista de gestión de encuestas
        // ctrlPresentacio.mostrarVistaEnquestes();
        try {
            return ctrlPresentacio.obtenirenquestesxrol(tipusRol.RESPONENT);

        }
        catch (Exception ex) {
            //vista.mostrarError("ERROR: El nombre de usuario ya existe. Por favor, elige otro.");

        }
        return new ArrayList<>();
    }
    public void esborrarRespostaConfirmada(int idPregunta)throws IllegalArgumentException{
        ctrlPresentacio.esborrarResposta(idPregunta);
    }
}
