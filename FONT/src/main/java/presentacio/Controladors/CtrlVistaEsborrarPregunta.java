package presentacio.Controladors;

import dto.PreguntaDTO;
import presentacio.vistes.VistaEsborrarPregunta;
import presentacio.vistes.VistaModificarEnquestaMenu;

import java.util.List;
import java.util.ArrayList;

/**
 * Controlador específic per a la vista d'esborrar una pregunta d'una enquesta.
 */
public class CtrlVistaEsborrarPregunta {

    private  CtrlPresentacio ctrlPresentacio;
    private  String enquestaNom; // Nom de l'enquesta
    private int  idenquesta;
    private VistaEsborrarPregunta vistaEsborrarPregunta;


    /**
     * Constructor.
     * @param ctrlPresentacio El controlador de presentació principal.
     */
    public CtrlVistaEsborrarPregunta(CtrlPresentacio ctrlPresentacio, String enquestaNom, int idenquesta) {
        this.ctrlPresentacio = ctrlPresentacio;
        this.enquestaNom = enquestaNom;
        this.idenquesta = idenquesta;
        this.vistaEsborrarPregunta = new VistaEsborrarPregunta(this);

    }

    public void arrancar(String nomenq, int idenquesta) {
        // Inicializa la vista si no existe y se pasa a sí mismo como controlador
        if (this.vistaEsborrarPregunta == null) {
            this.vistaEsborrarPregunta = new VistaEsborrarPregunta(this);
        }
        this.enquestaNom = nomenq;
        this.idenquesta = idenquesta;
        this.vistaEsborrarPregunta.ferVisible();
    }


    /**
     * Oculta la vista.
     */
    public void ocultar() {
        if (this.vistaEsborrarPregunta != null) {
            this.vistaEsborrarPregunta.ferInvisible();
        }
    }
    // --- Getters per a la Vista ---

    public String getEnquestaNom() {
        return enquestaNom;
    }
    /**
     * Simula la crida al domini per obtenir les preguntes de l'enquesta actual.
     * @return Una llista de PreguntaDTO.
     */
    public List<PreguntaDTO> getPreguntesDeEnquestaActual() {
        // Aquesta lògica reemplaça la crida real a:
        return ctrlPresentacio.getPreguntesDeEnquestaActual();

    }

    /**
     * S'executa quan l'usuari selecciona una pregunta per esborrar.
     * @param preguntaId L'ID de la pregunta a esborrar.
     */
    public void esborrarPreguntaPulsat(int preguntaId, String question) {
        // En una aplicació real, aquí es faria la crida al Domini:
        // ctrlPresentacio.getCtrlDomini().esborrarPregunta(enquestaId, preguntaId);

        System.out.println("--- CRIDA AL DOMINI ---");
        System.out.println("Esborrant la pregunta ID: " + preguntaId + " de l'enquesta");
        ctrlPresentacio.esborrarpregunta(question, preguntaId );

        // Després d'esborrar, tornem a la vista anterior (Modificar Enquesta Detall)
        ocultar();
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(this.enquestaNom,this.idenquesta);
    }

    // --- Lògica de Navegació ---

    public void tornarEnrerePulsat() {
        // Tornem a la vista de modificació detallada
        ctrlPresentacio.mostrarVistaModificarEnquestaMenu(this.enquestaNom,this.idenquesta);
        this.ocultar();
    }
}
