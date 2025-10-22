package controladors;

import domini.*;
import persistencia.*;

public class CtrlUsuari {

    private static CtrlUsuari singletonObject;
    private static CtrlPersistencia ctrlPersistencia;


    public static CtrlUsuari getInstance(){
        if (singletonObject == null) {
            singletonObject = new CtrlUsuari();
            ctrlPersistencia = CtrlPersistencia.getInstance();
        }
        return singletonObject;
    }

    private CtrlUsuari(){};

    public void crearUsuari(String username, String password){
        Usuari nouUsuari = new Usuari(username, password);
        // Aquí aniria la lògica per desar l'usuari a la base s'ha de guradar al ctrl de persistència?
    }

    public boolean existeixUsuari(String username){
        return ctrlPersistencia.existeixUsuari(username);
    }

    public String getPassword(String username){
        return ctrlPersistencia.getPassword(username);
    }
}
