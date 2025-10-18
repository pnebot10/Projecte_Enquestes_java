package controladors;

import domini.*;
import persistencia.CtrlPersistencia;

public class CtrlUsuari {

    private static CtrlUsuari singletonObject;
    CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance(); //PREGUNTAR

    public static CtrlUsuari getInstance(){
        if (singletonObject == null) {
            singletonObject = new CtrlUsuari();
        }
        return singletonObject;
    }

    private CtrlUsuari(){};

    public void crearUsuari(String username, String password){
        ctrlPersistencia.guardarUsuari(username, password);
        // Aquí aniria la lògica per desar l'usuari a la base s'ha de guradar al ctrl de persistència?
    }

    public boolean existeixUsuari(String username){
        return ctrlPersistencia.existeixUsuari(username);
    }

    public String getPassword(String username){
        return ctrlPersistencia.getPassword(username);
    }
}
