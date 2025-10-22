package controladors;

import domini.*;
import persistencia.CtrlPersistencia;

public class CtrlPregunta {

    private static CtrlPregunta singletonObject;
    CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance(); //PREGUNTAR

    private CtrlPregunta() {};

    public static CtrlPregunta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlPregunta();
        }
        return singletonObject;
    }

    public void existPregunta(int idPregunta) {
        ctrlPersistencia.existeixPregunta(idPregunta);
    }

    public void esborrarPregunta(int idPregunta) {
        ctrlPersistencia.eliminarPregunta(idPregunta);
    }
}