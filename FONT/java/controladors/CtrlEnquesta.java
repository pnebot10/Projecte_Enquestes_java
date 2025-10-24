package controladors;

import domini.*;
import persistencia.CtrlPersistencia;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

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
        ctrlPersistencia.guardarEnquesta(novaenq.getId(),titol,desc, UsuariActual.getUsername(), rolcreador.gettRol().toString(), new Vector<Integer>());

        // Aquí aniria la lògica per desar l'enquesta a la base s'ha de guradar al ctrl de persistència?
    }

    public void crearEnquestaplant(String titol, String desc, Usuari UsuariActual, Vector<Pregunta> preguntes) {
        Enquesta novaenq = new Enquesta(titol, desc);

        //ara hem de crear un rol que tingui la nova enquesta i l'usuari
        Rol rolcreador = new Rol(tipusRol.CREADOR, UsuariActual,novaenq );
        //afegim el rol a la enquesta creada
        novaenq.addRol(rolcreador);
        // afegim el rol a l'usuari
        UsuariActual.afegirRol(rolcreador);
        Vector<Integer> idpreg = new Vector<Integer>();
        for (Pregunta pregunta : preguntes) {
            idpreg.add(pregunta.getIdPregunta());
        }
        ctrlPersistencia.guardarEnquesta(novaenq.getId(),titol,desc, UsuariActual.getUsername(), rolcreador.gettRol().toString(), idpreg);

        // Aquí aniria la lògica per desar l'enquesta a la base s'ha de guradar al ctrl de persistència?
    }

    /**
     * Elimina de la capa de persistència l'enquesta amb l'identificador especificat.
     *
     * @param idEnquesta L'identificador únic de l'enquesta que es vol eliminar.
     */
    public void esborrarEnquesta(int idEnquesta){
        ctrlPersistencia.esborrarEnquesta(idEnquesta);
    }


}
