package persistencia;

import java.util.Map;

public class CtrlPersistencia {
    private static CtrlPersistencia singletonObject;

    /*
     Aixo s'haura de canviar mes endavant per la persistencia en si. (JSON)
     */


    // PK (username), Atributs que guarda usuari ({username, password}, {Rol}, {Plantilla}, {Resposta})
    //Map<String, Usuari> usuaris;

    // PK (id), Atributs que guarda enquesta ({Rol}, {Pregunta}, {id, desc, nom})
    //Map<Integer, Pair<>> enquestes;
    //Map<Integer, Plantilla> plantilles;


    private CtrlPersistencia() {
        inicialitzar();
    }
    public static CtrlPersistencia getInstance() { //CtrlPersistencia es singleton
        if (singletonObject == null) {
            singletonObject = new CtrlPersistencia();
        }
        return singletonObject;
    }

    public void inicialitzar() {
        // Inicialitza altres atributs si cal
    }

    public algo getAllEnquestes() {
        return enquestes;
    }

    public algo getEnquesta(int idEnquesta) {
        //JSON
        return enquestes.get(idEnquesta);
    }

    public bool existeixEnquesta(int idEnquesta) {
        return enquestes.containsKey(idEnquesta);
    }

    public void eliminaEnquesta(int idEnquesta) {
        enquestes.remove(idEnquesta);
    }

}
