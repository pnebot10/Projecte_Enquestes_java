package controladors;

import domini.*;
import persistencia.CtrlPersistencia;

public class CtrlResposta {

    private static CtrlResposta singletonObject;
    CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance(); //PREGUNTAR

    private CtrlResposta() {};

    public static CtrlResposta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlResposta();
        }
        return singletonObject;
    }

    public void esborrarResposta(String username, int idPregunta) {
        ctrlPersistencia.eliminarResposta(username, idPregunta);
    }
}