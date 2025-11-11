package controladors;

import Excepcions.*;
import domini.*;
import persistencia.CtrlPersistencia;

import java.util.ArrayList;
import java.util.Set;

public class CtrlPregunta {

    private static CtrlPregunta singletonObject;
    CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance(); //PREGUNTAR

    private CtrlPregunta() {};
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

    public Pregunta getPregunta(int idPregunta, int idEnquesta) //throws PreguntaNoExisteix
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
     */
    public void esborrarPregunta(Pregunta p, Enquesta e) throws IllegalArgumentException,PreguntaNoExisteix{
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
     */
    public void crearPreguntaNoOrdenadaMultiple(String pregunta,  boolean esObligatoria, Enquesta e, Set<String> op) throws IllegalArgumentException, PreguntaJaExisteix {
        Pregunta novaPregunta = new PreguntaNoOrdenadaMultiple(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        ctrlPersistencia.guardarPregunta(novaPregunta.getIdPregunta(), e.getId(), novaPregunta);
    }

    /**
     * Crea una nova pregunta de tipus "No Ordenada Unica" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Indica si la pregunta és obligatòria o no a l'enquesta.
     * @param e L'enquesta a la qual es vol afegir la nova pregunta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     */
    public void crearPreguntaNoOrdenadaUnica(String pregunta,  boolean esObligatoria, Enquesta e, Set<String> op) throws IllegalArgumentException, PreguntaJaExisteix{
        Pregunta novaPregunta = new PreguntaNoOrdenadaUnica(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        ctrlPersistencia.guardarPregunta(novaPregunta.getIdPregunta(), e.getId(), novaPregunta);
    }
    /**
     * Crea una nova pregunta de tipus "Ordenada" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     */
    public void crearPreguntaOrdenada(String pregunta,  boolean esObligatoria, Enquesta e, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix{
        Pregunta novaPregunta = new PreguntaOrdenada(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        ctrlPersistencia.guardarPregunta(novaPregunta.getIdPregunta(), e.getId(), novaPregunta);
    }

    /**
     * Crea una nova pregunta de tipus "Numeric" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param e L'enquesta a la qual es vol afegir la nova pregunta.
     */
    public void crearPreguntaNumeric(String pregunta,  boolean esObligatoria, Enquesta e) throws IllegalArgumentException, PreguntaJaExisteix{
        Pregunta novaPregunta = new PreguntaNumeric(pregunta, esObligatoria);
        e.afegirPregunta(novaPregunta);
        ctrlPersistencia.guardarPregunta(novaPregunta.getIdPregunta(), e.getId(), novaPregunta);
    }

    /**
     * Crea una nova pregunta de tipus "Text" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Booleà que indica si la pregunta és obligatòria o no a l'enquesta.
     * @param e L'enquesta a la qual es vol afegir la nova pregunta.
     */
    public void crearPreguntaText(String pregunta,  boolean esObligatoria, Enquesta e)throws IllegalArgumentException, PreguntaJaExisteix{
        Pregunta novaPregunta = new PreguntaText(pregunta, esObligatoria);
        e.afegirPregunta(novaPregunta);
        ctrlPersistencia.guardarPregunta(novaPregunta.getIdPregunta(), e.getId(), novaPregunta);
    }
}