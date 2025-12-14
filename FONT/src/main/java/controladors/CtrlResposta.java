package controladors;

import Excepcions.EnquestaNoExisteix;
import Excepcions.PreguntaNoExisteix;
import Excepcions.UsuariNoExisteix;
import Excepcions.UsuariNoHaRespost;
import domini.*;
import persistencia.CtrlPersistencia;

import java.io.IOException;

/**
 * Controlador de la lògica de respostes en el sistema d'enquestes.
 */
public class CtrlResposta {
    /**
     * Instància única del controlador resposta (patró Singleton).
     */
    private static CtrlResposta singletonObject;
    /**
     * Path base per a la persistència de dades.
     */
    private static String basePath;


    /**
     * Constructor per defecte privat per evitar la creació externa d'instàncies.
     */
    private CtrlResposta() {}

    /**
     * Retorna la instància única de CtrlResposta i si no hi ha la crea.
     * @param basePath el path base on està assignada la persistència.
     * @return la instància singleton del controlador de respostes.
     */
    public static CtrlResposta getInstance(String basePath) {
        if (singletonObject == null) {
            singletonObject = new CtrlResposta();
        }
        CtrlResposta.basePath = basePath;
        return singletonObject;
    }

    /**
     * Elimina una resposta de la capa de persistència.
     *
     * @param username el nom d’usuari propietari de la resposta.
     * @param idPregunta l’identificador de la pregunta associada.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la resposta.
     * @throws UsuariNoExisteix si l'usuari no existeix
     * @throws EnquestaNoExisteix si l'enquesta no existeix
     * @throws UsuariNoHaRespost si l'usuari no ha respost l'enquesta de la pregunta
     * @throws PreguntaNoExisteix si la pregunta no existeix
     * @throws IOException si hi ha hagut algun error amb entrada/sortida.
     */
    public void esborrarResposta(String username, int idPregunta, int idEnquesta) throws UsuariNoExisteix, EnquestaNoExisteix, UsuariNoHaRespost, PreguntaNoExisteix, IOException {
        CtrlPersistencia.getInstance(basePath).eliminarResposta(username, idPregunta, idEnquesta);

    }


    /**
     * Comprova si existeix una resposta associada a un usuari, una pregunta i una enquesta.
     *
     * @param username el nom d’usuari que es vol comprovar.
     * @param idPregunta l’identificador de la pregunta.
     * @param idEnquesta l’identificador de l’enquesta.
     * @return true si la resposta existeix, fals altrament.
     */
    public boolean existeixResposta(String username, int idPregunta, int idEnquesta) {
        return CtrlPersistencia.getInstance(basePath).existeixResposta(username, idPregunta, idEnquesta);
    }
    /**
     * Recupera una resposta específica des de la capa de persistència.
     *
     * @param username el nom d’usuari propietari de la resposta.
     * @param idPregunta l’identificador de la pregunta associada.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la resposta.
     * @return un objecte {@link Resposta} corresponent als identificadors indicats.
     * @throws IOException si hi ha hagut algun error en entrada/sortida
     * @throws UsuariNoExisteix si l'usuari indicat no existeix
     * @throws EnquestaNoExisteix si l'enquesta indicada no existeix
     * @throws PreguntaNoExisteix si la pregunta indicada no existeix
     * @throws UsuariNoHaRespost si l'usuari no ha respost a la pregunta d'aquella enquesta.
     */
    public Resposta<?> getResposta(String username, int idPregunta, int idEnquesta) throws IOException, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, UsuariNoHaRespost {
        return CtrlPersistencia.getInstance(basePath).getResposta(username, idPregunta, idEnquesta);
    }

}