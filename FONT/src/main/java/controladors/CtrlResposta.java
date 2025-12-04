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
     * Instància del controlador de persistència encarregat de guardar dades.
     */
    private static CtrlPersistencia ctrlPersistencia;


    /**
     * Constructor per defecte privat per evitar la creació externa d'instàncies.
     */
    private CtrlResposta() {}

    /**
     * Retorna la instància única de  CtrlResposta i si no hi ha la crea.
     *
     * @return la instància singleton del controlador de respostes.
     */
    public static CtrlResposta getInstance(String basePath) {
        if (singletonObject == null) {
            singletonObject = new CtrlResposta();
        }
        ctrlPersistencia = CtrlPersistencia.getInstance(basePath);
        return singletonObject;
    }

    /**
     * Mètode per a injecció de dependències en tests.
     * @param persistencia la instancia de persistencia
     */
    public void setCtrlPersistenciaPerTest(CtrlPersistencia persistencia) {
        this.ctrlPersistencia = persistencia;
    }


    /**
     * Elimina una resposta de la capa de persistència.
     *
     * @param username el nom d’usuari propietari de la resposta.
     * @param idPregunta l’identificador de la pregunta associada.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la resposta.
     */
    public void esborrarResposta(String username, int idPregunta, int idEnquesta) throws UsuariNoExisteix, EnquestaNoExisteix, UsuariNoHaRespost, PreguntaNoExisteix, IOException {
        ctrlPersistencia.eliminarResposta(username, idPregunta, idEnquesta);

    }


    /**
     * Comprova si existeix una resposta associada a un usuari, una pregunta i una enquesta.
     *
     * @param username el nom d’usuari que es vol comprovar.
     * @param idPregunta l’identificador de la pregunta.
     * @param idEnquesta l’identificador de l’enquesta.
     * @return true si la resposta existeix, false altrament.
     */
    public boolean existeixResposta(String username, int idPregunta, int idEnquesta) {
        return ctrlPersistencia.existeixResposta(username, idPregunta, idEnquesta);
    }
    /**
     * Recupera una resposta específica des de la capa de persistència.
     *
     * @param username el nom d’usuari propietari de la resposta.
     * @param idPregunta l’identificador de la pregunta associada.
     * @param idEnquesta l’identificador de l’enquesta a la qual pertany la resposta.
     * @return un objecte {@link Resposta} corresponent als identificadors indicats.
     */
    public Resposta<?> getResposta(String username, int idPregunta, int idEnquesta) throws IOException, UsuariNoExisteix, EnquestaNoExisteix, PreguntaNoExisteix, UsuariNoHaRespost {
        return ctrlPersistencia.getResposta(username, idPregunta, idEnquesta);
    }

}