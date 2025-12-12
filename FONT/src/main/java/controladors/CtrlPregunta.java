package controladors;

import Excepcions.*;
import domini.*;
import dto.PreguntaDTO;
import persistencia.CtrlPersistencia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
     * Instància de la pregunta que s’està creant, borrant o editant actualment dins de l’enquesta.
     */
    private Pregunta preguntaActual;

    private static String basePath;

    /**
    * Constructora privada per evitar la creació externa d'instàncies.
    */
    private CtrlPregunta() {}

    /**
     * Retorna la instància única de CtrlPregunta i si no existeix la crea.
     * @param basePath el path base on està assignada la persistència.
     * @return la instància singleton del controlador de preguntes.
     */
    public static CtrlPregunta getInstance(String basePath) {
        if (singletonObject == null) {
            singletonObject = new CtrlPregunta();
        }
        CtrlPregunta.basePath = basePath;
        return singletonObject;
    }

    /**
     * Retorna la pregunta actual que s’està gestionant.
     *
     * @return l’objecte {@link Pregunta} actual.
     */
    public Pregunta getPreguntaActual(){
        return preguntaActual;
    }

    /**
     * Recupera una pregunta des de la capa de persistència.
     *
     * @param idPregunta l’identificador únic de la pregunta.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la pregunta.
     * @return l’objecte {@link Pregunta} associat als identificadors.
     * @throws IOException si es produeix algun error d’entrada/sortida.
     * @throws PreguntaNoExisteix si la pregunta no existeix
     * @throws EnquestaNoExisteix si l'enquesta no existeix
     */

    public Pregunta getPregunta(int idPregunta, int idEnquesta) throws PreguntaNoExisteix, EnquestaNoExisteix, IOException
    {
        return CtrlPersistencia.getInstance(basePath).getPregunta(idPregunta, idEnquesta);
    }


    /**
     * Comprova si una pregunta existeix en la capa de persistència.
     *
     * @param idPregunta l’identificador únic de la pregunta.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la pregunta.
     * @return true si la pregunta existeix, false altrament.
     */
    public boolean existeixPregunta(int idPregunta, int idEnquesta) {
        return CtrlPersistencia.getInstance(basePath).existeixPregunta(idPregunta, idEnquesta);
    }

    /**
     * Elimina una pregunta d’una enquesta i de la persistència.
     *
     * <p>Aquest mètode garanteix que es desassociïn correctament totes les relacions
     * entre la pregunta, l’enquesta i les respostes associades.</p>
     *
     * @param e l’enquesta a la qual pertany la pregunta.
     * @param id_question l'id de la pregunta que es vol esborrar
     * @throws IllegalArgumentException si la pregunta és {@code null}.
     * @throws PreguntaNoExisteix si la pregunta no existeix a persistència.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public void esborrarPregunta(Enquesta e, int id_question) throws IOException, EnquestaNoExisteix, PreguntaNoExisteix, IllegalArgumentException {
        preguntaActual = e.getPregunta(id_question);
        CtrlPersistencia.getInstance(basePath).esborrarPregunta(preguntaActual.getIdPregunta(), e.getId());
        //borra associacions amb enquesta
        e.eliminarPregunta(preguntaActual);
        //borra associacions amb resposta
        preguntaActual.esborrarPregunta();
    }

    /**
     * Fem que una pregunta sigui la preguntaActual
     *
     * @param idPregunta id de la pregunta que volem seleccionar
     * @param e l'enquesta a la qual pertany la pregunta
     * @throws IllegalArgumentException Si algun paràmetre és invàlid
     */
    public void seleccionarPregunta(Enquesta e, int idPregunta) throws IllegalArgumentException{
        for (Pregunta p : e.getPreguntes()) {
            if (p.getIdPregunta() == idPregunta) {
                preguntaActual = p;
                return;
            }
        }
        throw new IllegalArgumentException("No s'ha trobat cap pregunta amb ID " + idPregunta);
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
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public PreguntaNoOrdenadaMultiple crearPreguntaNoOrdenadaMultiple(String pregunta, boolean esObligatoria, Enquesta e, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaNoOrdenadaMultiple novaPregunta = new PreguntaNoOrdenadaMultiple(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        int id = CtrlPersistencia.getInstance(basePath).guardarPregunta(e.getId(), novaPregunta);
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
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public PreguntaNoOrdenadaUnica crearPreguntaNoOrdenadaUnica(String pregunta, boolean esObligatoria, Enquesta e, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaNoOrdenadaUnica novaPregunta = new PreguntaNoOrdenadaUnica(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        int id = CtrlPersistencia.getInstance(basePath).guardarPregunta(e.getId(), novaPregunta);
        novaPregunta.setIdPregunta(id);
        return novaPregunta;
    }
    /**
     * Crea una nova pregunta de tipus "Ordenada" i la guarda en el sistema de persistència.
     *
     * @param pregunta El text de la pregunta que es vol crear.
     * @param esObligatoria Indica si la pregunta és obligatòria o no a l'enquesta.
     * @param op Llistat de les opcions de resposta per a la pregunta.
     * @param e l'enquetsa a la qual pertany la pregunta que es vol crear.
     * @return La nova pregunta creada de tipus {@link PreguntaOrdenada}.
     * @throws IllegalArgumentException si els paràmetres són invàlids.
     * @throws PreguntaJaExisteix si la pregunta ja existeix en l'enquesta.
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public PreguntaOrdenada crearPreguntaOrdenada(String pregunta,  boolean esObligatoria, Enquesta e, ArrayList<String> op) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaOrdenada novaPregunta = new PreguntaOrdenada(pregunta, esObligatoria, op);
        e.afegirPregunta(novaPregunta);
        int id = CtrlPersistencia.getInstance(basePath).guardarPregunta(e.getId(), novaPregunta);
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
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public PreguntaNumeric crearPreguntaNumeric(String pregunta,  boolean esObligatoria, Enquesta e) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaNumeric novaPregunta = new PreguntaNumeric(pregunta, esObligatoria);
        e.afegirPregunta(novaPregunta);
        int id = CtrlPersistencia.getInstance(basePath).guardarPregunta(e.getId(), novaPregunta);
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
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     * @throws EnquestaNoExisteix si l'enquesta no existeix.
     */
    public PreguntaText crearPreguntaText(String pregunta,  boolean esObligatoria, Enquesta e) throws IllegalArgumentException, PreguntaJaExisteix, EnquestaNoExisteix, IOException {
        PreguntaText novaPregunta = new PreguntaText(pregunta, esObligatoria);
        e.afegirPregunta(novaPregunta);
        int id = CtrlPersistencia.getInstance(basePath).guardarPregunta(e.getId(), novaPregunta);
        novaPregunta.setIdPregunta(id);
        return novaPregunta;
    }

    /*
     * Converteix una llista d'objectes Pregunta en una llista d'objectes PreguntaDTO.
     * Analitza cada pregunta per obtenir el tipus i les opcions (si escau),
     * i construeix l'objecte PreguntaDTO associat amb la informació corresponent.
     *
     * @param preguntas Llista de preguntes (objectes de domini) que es vol convertir.
     * @return Una ArrayList amb cada pregunta convertida a format PreguntaDTO.

    public ArrayList<PreguntaDTO> PreguntaDTOConverter (ArrayList<Pregunta> preguntas) {
        ArrayList<PreguntaDTO> preguntaDTO = new ArrayList<>();
        for (Pregunta p : preguntas) {
            String tipus = p.getClass().getSimpleName().replace("Pregunta", "").toUpperCase();
            List<String> opcions = null;
            if (p instanceof PreguntaNoOrdenada) {
                opcions = ((PreguntaNoOrdenada) p).getOpcions().stream().toList();
            } else if (p instanceof PreguntaOrdenada) {
                opcions = ((PreguntaOrdenada) p).getOpcions();
            }

            PreguntaDTO pdto = new PreguntaDTO (
                    p.getIdPregunta(),
                    p.getQuestion(),
                    p.getObligatori(),
                    tipus,
                    opcions

            );
            preguntaDTO.add(pdto);
        }
        return preguntaDTO;
    }*/
}