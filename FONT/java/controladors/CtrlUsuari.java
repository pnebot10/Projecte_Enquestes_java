package controladors;

import domini.*;

public class CtrlUsuari {

    private static CtrlUsuari singletonObject;

    public static CtrlUsuari getInstance(){
        if (singletonObject == null) {
            singletonObject = new CtrlUsuari();
        }
        return singletonObject;
    }

    private CtrlUsuari(){};

    public void crearUsuari(String username, String password){
        Usuari nouUsuari = new Usuari(username, password);
        // Aquí aniria la lògica per desar l'usuari a la base s'ha de guradar al ctrl de persistència?
    }

    public void getUsuariActual(String username, String password){
        // Aquí aniria la lògica per obtenir l'usuari.

    }
}
