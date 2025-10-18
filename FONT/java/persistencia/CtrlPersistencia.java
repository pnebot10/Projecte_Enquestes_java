package persistencia;

import java.util.HashMap;
import java.util.Map;
import domini.*;

public class CtrlPersistencia {
    private static CtrlPersistencia singletonObject;
    /*
     Aixo s'haura de canviar mes endavant per la persistencia en si. (JSON)
     */

    // PK (username), Atributs que guarda usuari ({username, password}, {Rol}, {Plantilla}, {Resposta})

    Map<String, String> usuaris;

    // PK (id), Atributs que guarda enquesta ({Rol}, {Pregunta}, {id, desc, nom})
    //Map<Integer, Pair<>> enquestes;
    //Map<Integer, Plantilla> plantilles;
    Map<Pair<String, Integer>,> respostes; //Pair(username, idPregunta)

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
        usuaris = new HashMap<String, String>(); //inicialitzo a un map buit, pero s'hauria de carrergar del fitxer
    }

    public void guardarUsuari(String username, String password) {
        usuaris.put(username, password);
        //JSON
    }

    public boolean existeixUsuari(String username) {
        return usuaris.containsKey(username);
    }

    public String getPassword(String username) {
        return usuaris.get(username);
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

    public void eliminarResposta(String username, int idPregunta) {
        respostes.remove(new Pair<>(username, idPregunta));
    }

}
