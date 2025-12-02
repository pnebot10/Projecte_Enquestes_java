package controladors;

import Excepcions.*;
import domini.*;
import persistencia.CtrlPersistencia;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Controlador de la lògica de preguntes en el sistema d'enquestes.

 * Permet crear preguntes de diferents tipus (text, numèrica, ordenada, única, múltiple)
 * i les vincula amb l'enquesta corresponent. També controla l'eliminació correcta
 * i la gestió d'associacions amb preguntes i respostes.

 */
public class CtrlPregunta {
    /**
     * Instància única del controlador de pregunta (patró Singleton).
     */
    private static CtrlPregunta singletonObject;

    /**
     * Instància del controlador de persistència encarregat de guardar dades.
     */
    CtrlPersistencia ctrlPersistencia;

    private CtrlPregunta() {
        this.ctrlPersistencia = CtrlPersistencia.getInstance();
    };


    /** Constructora de CtrlPregunta per fer la prova unitaria.
     *
     * @param ctrlPersistencia el controlador de persistència a utilitzar.
     */
    public CtrlPregunta(CtrlPersistencia ctrlPersistencia) {
        this.ctrlPersistencia = ctrlPersistencia;
    }

    /**
     * Retorna la instància única de CtrlPregunta i si no existeix la crea.
     *
     * @return la instància singleton del controlador de preguntes.
     */
    public static CtrlPregunta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlPregunta();
        }
        return singletonObject;
    }

    /**
     * Recupera una pregunta des de la capa de persistència.
     *
     * @param idPregunta l’identificador únic de la pregunta.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la pregunta.
     * @return l’objecte {@link Pregunta} associat als identificadors.
     */

    public Pregunta getPregunta(int idPregunta, int idEnquesta) throws PreguntaNoExisteix, EnquestaNoExisteix, IOException
    {
        return ctrlPersistencia.getPregunta(idPregunta, idEnquesta);
    }


    /**
     * Comprova si una pregunta existeix en la capa de persistència.
     *
     * @param idPregunta l’identificador únic de la pregunta.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la pregunta.
     * @return true si la pregunta existeix, false altrament.
     */
    public boolean existeixPregunta(int idPregunta, int idEnquesta) {
        return ctrlPersistencia.existeixPregunta(idPregunta, idEnquesta);
    }

    /**
     * Elimina una pregunta d’una enquesta i de la persistència.
     *
     * <p>Aquest mètode garanteix que es desassociïn correctament totes les relacions
     * entre la pregunta, l’enquesta i les respostes associades.</p>
     *
     * @param p la pregunta que es vol eliminar.
     * @param e l’enquesta a la qual pertany la pregunta.
     * @throws IllegalArgumentException si la pregunta és {@code null}.
     * @throws PreguntaNoExisteix si la pregunta no existeix a persistència.
     * @throws PreguntaNoExisteix si la pregunta no existeix en l'enquesta.
     */
    public void esborrarPregunta(Pregunta p, Enquesta e) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, IllegalArgumentException {
        ctrlPersistencia.esborrarPregunta(p.getIdPregunta(), e.getId());
        //borra associacions amb enquesta
        e.eliminarPregunta(p);
        //borra associacions amb resposta
        p.esborrarPregunta();
    }

    /**
     * Crea una nova pregunta de tipus "No Ordenada Multiple" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Indica si la pregunta és obligatòria o no a l'enquesta.
     * @param e L'enquesta a la qual es vol afegir la nova pregunta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     * @return La nova pregunta creada de tipus {@link PreguntaNoOrdenadaMultiple}.
     * @throws IllegalArgumentException si els paràmetres són invàlids.
     * @throws PreguntaJaExisteix si la pregunta ja existeix en l'enquesta.
     */
    public PreguntaNoOrdenadaMultiple crearPreguntaNoOrdenadaMultiple(String pregunta, boolean esObligatoria, Enquesta e, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaNoOrdenadaMultiple novaPregunta = new PreguntaNoOrdenadaMultiple(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        int id = ctrlPersistencia.guardarPregunta(e.getId(), novaPregunta);
        novaPregunta.setIdPregunta(id);
        return novaPregunta;
    }

    /**
     * Crea una nova pregunta de tipus "No Ordenada Unica" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Indica si la pregunta és obligatòria o no a l'enquesta.
     * @param e L'enquesta a la qual es vol afegir la nova pregunta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     * @return La nova pregunta creada de tipus {@link PreguntaNoOrdenadaUnica}.
     * @throws IllegalArgumentException si els paràmetres són invàlids.
     * @throws PreguntaJaExisteix si la pregunta ja existeix en l'enquesta.
     */
    public PreguntaNoOrdenadaUnica crearPreguntaNoOrdenadaUnica(String pregunta, boolean esObligatoria, Enquesta e, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaNoOrdenadaUnica novaPregunta = new PreguntaNoOrdenadaUnica(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        int id = ctrlPersistencia.guardarPregunta(e.getId(), novaPregunta);
        novaPregunta.setIdPregunta(id);
        return novaPregunta;
    }
    /**
     * Crea una nova pregunta de tipus "Ordenada" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     * @return La nova pregunta creada de tipus {@link PreguntaOrdenada}.
     * @throws IllegalArgumentException si els paràmetres són invàlids.
     * @throws PreguntaJaExisteix si la pregunta ja existeix en l'enquesta.
     */
    public PreguntaOrdenada crearPreguntaOrdenada(String pregunta,  boolean esObligatoria, Enquesta e, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaOrdenada novaPregunta = new PreguntaOrdenada(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        int id = ctrlPersistencia.guardarPregunta(e.getId(), novaPregunta);
        novaPregunta.setIdPregunta(id);
        return novaPregunta;
    }

    /**
     * Crea una nova pregunta de tipus "Numeric" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param e L'enquesta a la qual es vol afegir la nova pregunta.
     * @return La nova pregunta creada de tipus {@link PreguntaNumeric}.
     * @throws IllegalArgumentException si els paràmetres són invàlids.
     * @throws PreguntaJaExisteix si la pregunta ja existeix en l'enquesta.
     */
    public PreguntaNumeric crearPreguntaNumeric(String pregunta,  boolean esObligatoria, Enquesta e) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaNumeric novaPregunta = new PreguntaNumeric(pregunta, esObligatoria);
        e.afegirPregunta(novaPregunta);
        int id = ctrlPersistencia.guardarPregunta(e.getId(), novaPregunta);
        novaPregunta.setIdPregunta(id);
        return novaPregunta;
    }

    /**
     * Crea una nova pregunta de tipus "Text" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param e L'enquesta a la qual es vol afegir la nova pregunta.
     * @return La nova pregunta creada de tipus {@link PreguntaText}.
     * @throws IllegalArgumentException si els paràmetres són invàlids.
     * @throws PreguntaJaExisteix si la pregunta ja existeix en l'enquesta.
     */
    public PreguntaText crearPreguntaText(String pregunta,  boolean esObligatoria, Enquesta e) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaText novaPregunta = new PreguntaText(pregunta, esObligatoria);
        e.afegirPregunta(novaPregunta);
        int id = ctrlPersistencia.guardarPregunta(e.getId(), novaPregunta);
        novaPregunta.setIdPregunta(id);
        return novaPregunta;
    }
}