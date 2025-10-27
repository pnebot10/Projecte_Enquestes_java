package controladors;

import domini.*;
import persistencia.CtrlPersistencia;
import java.util.*;

public class CtrlResposta {

    private static CtrlResposta singletonObject;
    CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance(); //PREGUNTAR

    HashMap<String, Resposta<?>> respostes;


    private CtrlResposta() {
        respostes = new HashMap<String, Resposta<?>>();
    };

    public static CtrlResposta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlResposta();
        }
        return singletonObject;
    }

    public void esborrarResposta(String username, int idPregunta, int idEnquesta) {
        ctrlPersistencia.eliminarResposta(username, idPregunta, idEnquesta);
        String key = username + "//" + idPregunta;
        respostes.remove(key);
    }

    public Resposta<?> getResposta(String username, int idPregunta) {
        String key = username + "//" + idPregunta;
        return respostes.get(key);
    }

    public boolean existeixResposta(String username, int idPregunta) {
        String key = username + "//" + idPregunta;
        return respostes.containsKey(key);
    }

    public void modificarResposta(String username, int idPregunta, int idEnquesta, Resposta<?> novaResposta) {
        // Actualitza la resposta a la persistència
        ctrlPersistencia.modificarResposta(username, idPregunta, idEnquesta, novaResposta);

        // Actualitza la resposta al map local
        String key = username + "//" + idPregunta;
        respostes.replace(key, novaResposta);
    }
}