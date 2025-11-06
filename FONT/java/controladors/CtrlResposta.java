package controladors;

import domini.*;
import persistencia.CtrlPersistencia;
import java.util.*;

public class CtrlResposta {

    private static CtrlResposta singletonObject;
    CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance(); //PREGUNTAR

    //HashMap<String, Resposta<?>> respostes;


    private CtrlResposta() {};

    public static CtrlResposta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlResposta();
        }
        return singletonObject;
    }

    public void esborrarResposta(String username, int idPregunta, int idEnquesta) {
        ctrlPersistencia.eliminarResposta(username, idPregunta, idEnquesta);

    }



    public boolean existeixResposta(String username, int idPregunta, int idEnquesta) {
        return ctrlPersistencia.existeixResposta(username, idPregunta, idEnquesta);
    }

    public void modificarResposta(String username, int idPregunta, int idEnquesta, Resposta<?> novaResposta) {
        // Actualitza la resposta a la persistència
        ctrlPersistencia.modificarResposta(username, idPregunta, idEnquesta, novaResposta);

    }

    public Resposta<?> getResposta(String username, int idPregunta, int idEnquesta) {
        return ctrlPersistencia.getResposta(username, idPregunta, idEnquesta);
    }
    */
}