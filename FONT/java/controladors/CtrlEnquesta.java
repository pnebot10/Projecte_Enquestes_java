package controladors;

import domini.*;
import persistencia.CtrlPersistencia;

import java.util.List;

public class CtrlEnquesta {

    private static CtrlEnquesta singletonObject;
    CtrlPersistencia ctrlPersistencia = CtrlPersistencia.getInstance();

    private CtrlEnquesta() {}

    public static CtrlEnquesta getInstance() {
        if (singletonObject == null) {
            singletonObject = new CtrlEnquesta();
        }
        return singletonObject;
    }

    public void crearEnquestanova(String titol, String desc, Usuari UsuariActual) {
        Enquesta novaenq = new Enquesta(titol, desc);

        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        CtrlPersistencia.

        // Aquí aniria la lògica per desar l'enquesta a la base s'ha de guradar al ctrl de persistència?
    }

    public void esborrarEnquesta(int idEnquesta){
        ctrlPersistencia.esborrarEnquesta(idEnquesta);
    }
}
