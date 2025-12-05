package presentacio.Controladors;

import Excepcions.*;
import domini.tipusRol;
import dto.EnquestaDTO;
import dto.PreguntaDTO;
import dto.RespostaDTO;
import presentacio.vistes.VistaRespostes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CtrlVistaRespostes {
    private CtrlPresentacio ctrlPresentacio;
    private VistaRespostes vistaRespostes;

    public CtrlVistaRespostes(CtrlPresentacio ctrlPresentacio) {
        this.ctrlPresentacio = ctrlPresentacio;
        // La vista recibe 'this' (el controlador) para gestionar sus acciones
        this.vistaRespostes = new VistaRespostes(this);
    }


    /**
     * Hace visible la vista.
     */
    public void arrancar() {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaRespostes == null) {
            this.vistaRespostes = new VistaRespostes(this);
        }
        this.vistaRespostes.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaRespostes != null) {
            this.vistaRespostes.ferInvisible();
        }
    }
    public void tornarEnrerePulsat() {
        this.ocultar();
        ctrlPresentacio.mostrarVistaMenu();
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
    public List<PreguntaDTO> obtenirPreguntesEnquesta(int idEnq) {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        return ctrlPresentacio.getPreguntesDeEnquestaActual();
    }
    public void guardarModificacioResposta(int idEnq, int idPreg, String novaRes)throws NumberFormatException, FormatRespostaIncorrecte {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.modificarResposta(idPreg, novaRes);
    }
    public void esborrarResposta(int idEnq, int idPregunta)throws IllegalArgumentException{
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.esborrarResposta(idPregunta);
    }
    public void guardarRespostesEnquesta(int idEnq, List<PreguntaDTO> preguntaDTOS)throws IllegalStateException, ErrorEnFitxers, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, NumberFormatException, FormatRespostaIncorrecte, UsuariJaHaRespostPregunta{
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        PreguntaDTO preguntaDTO;
        for(int i = 0; i < preguntaDTOS.size(); i++){
            preguntaDTO = preguntaDTOS.get(i);
            if(!preguntaDTO.getRespostaUsuari().isBlank() || preguntaDTO.isObligatoria()){
                ctrlPresentacio.registrarResposta(preguntaDTO.getIdPregunta(), preguntaDTO.getTipus(), preguntaDTO.getRespostaUsuari());
            }

        }
    }
    public void importarRespostes(int idEnq, File fitxer)throws FormatRespostaIncorrecte, NumberFormatException, PreguntaNoExisteix, IOException {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.importarResposta(fitxer);
    }
    public void exportarRespostes(int idEnq, String ruta, String nomF)throws IOException {
        ctrlPresentacio.assignarEnquestaActual(idEnq);
        ctrlPresentacio.exportarResposta(ruta, nomF);
    }
}

